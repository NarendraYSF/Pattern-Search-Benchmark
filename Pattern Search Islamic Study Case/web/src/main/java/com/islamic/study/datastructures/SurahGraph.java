package com.islamic.study.datastructures;

import com.islamic.study.models.Surah;
import java.util.*;

/**
 * Implementasi Graph untuk relationship antar Surah
 * Use case: Related surahs, thematic connections, citation network
 * 
 * Graph structure:
 * - Vertices: Surahs
 * - Edges: Relationships (thematic similarity, citations, sequential)
 */
public class SurahGraph {
    
    public enum EdgeType {
        THEMATIC,      // Related by theme
        CHRONOLOGICAL, // Related by revelation order
        CITATION,      // One mentions the other
        SEQUENTIAL     // Sequential in Quran
    }

    public class Edge {
        Surah from;
        Surah to;
        EdgeType type;
        double weight; // Strength of relationship (0.0 - 1.0)

        public Edge(Surah from, Surah to, EdgeType type, double weight) {
            this.from = from;
            this.to = to;
            this.type = type;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return String.format("%s -> %s (%s, weight: %.2f)",
                    from.getNameEnglish(), to.getNameEnglish(), type, weight);
        }
    }

    private Map<Integer, Surah> vertices;  // SurahNumber -> Surah
    private Map<Integer, List<Edge>> adjacencyList; // SurahNumber -> Edges

    public SurahGraph() {
        this.vertices = new HashMap<>();
        this.adjacencyList = new HashMap<>();
    }

    /**
     * Add surah sebagai vertex
     */
    public void addVertex(Surah surah) {
        vertices.put(surah.getNumber(), surah);
        adjacencyList.putIfAbsent(surah.getNumber(), new ArrayList<>());
    }

    /**
     * Add edge (relationship) antara dua surah
     */
    public void addEdge(Surah from, Surah to, EdgeType type, double weight) {
        if (!vertices.containsKey(from.getNumber())) {
            addVertex(from);
        }
        if (!vertices.containsKey(to.getNumber())) {
            addVertex(to);
        }

        Edge edge = new Edge(from, to, type, weight);
        adjacencyList.get(from.getNumber()).add(edge);
    }

    /**
     * Get related surahs untuk suatu surah
     */
    public List<Surah> getRelatedSurahs(int surahNumber) {
        List<Surah> related = new ArrayList<>();
        List<Edge> edges = adjacencyList.get(surahNumber);
        
        if (edges != null) {
            for (Edge edge : edges) {
                related.add(edge.to);
            }
        }
        return related;
    }

    /**
     * Get related surahs by specific type
     */
    public List<Surah> getRelatedSurahsByType(int surahNumber, EdgeType type) {
        List<Surah> related = new ArrayList<>();
        List<Edge> edges = adjacencyList.get(surahNumber);
        
        if (edges != null) {
            for (Edge edge : edges) {
                if (edge.type == type) {
                    related.add(edge.to);
                }
            }
        }
        return related;
    }

    /**
     * BFS untuk mencari path dari satu surah ke surah lain
     */
    public List<Surah> findPath(int fromSurah, int toSurah) {
        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> parent = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(fromSurah);
        visited.add(fromSurah);
        parent.put(fromSurah, null);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == toSurah) {
                // Reconstruct path
                return reconstructPath(parent, fromSurah, toSurah);
            }

            List<Edge> edges = adjacencyList.get(current);
            if (edges != null) {
                for (Edge edge : edges) {
                    int neighbor = edge.to.getNumber();
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        parent.put(neighbor, current);
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return new ArrayList<>(); // No path found
    }

    private List<Surah> reconstructPath(Map<Integer, Integer> parent, 
                                        int from, int to) {
        List<Surah> path = new ArrayList<>();
        Integer current = to;

        while (current != null) {
            path.add(0, vertices.get(current));
            current = parent.get(current);
        }

        return path;
    }

    /**
     * Get degree (jumlah connections) untuk suatu surah
     */
    public int getDegree(int surahNumber) {
        List<Edge> edges = adjacencyList.get(surahNumber);
        return edges != null ? edges.size() : 0;
    }

    /**
     * Find most connected surahs (highest degree)
     */
    public List<Surah> getMostConnectedSurahs(int limit) {
        return vertices.values().stream()
                .sorted((s1, s2) -> Integer.compare(
                        getDegree(s2.getNumber()),
                        getDegree(s1.getNumber())))
                .limit(limit)
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Detect cycles dalam graph (untuk validation)
     */
    public boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> recursionStack = new HashSet<>();

        for (Integer vertex : vertices.keySet()) {
            if (hasCycleHelper(vertex, visited, recursionStack)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCycleHelper(int vertex, Set<Integer> visited, 
                                   Set<Integer> recursionStack) {
        if (recursionStack.contains(vertex)) {
            return true;
        }

        if (visited.contains(vertex)) {
            return false;
        }

        visited.add(vertex);
        recursionStack.add(vertex);

        List<Edge> edges = adjacencyList.get(vertex);
        if (edges != null) {
            for (Edge edge : edges) {
                if (hasCycleHelper(edge.to.getNumber(), visited, recursionStack)) {
                    return true;
                }
            }
        }

        recursionStack.remove(vertex);
        return false;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        int count = 0;
        for (List<Edge> edges : adjacencyList.values()) {
            count += edges.size();
        }
        return count;
    }
}
