package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import java.util.*;

/**
 * Demonstrasi struktur data GRAPH dalam konteks Al-Quran
 * Digunakan untuk merepresentasikan relasi antar ayat/surah
 * - Nodes: Ayat atau Surah
 * - Edges: Relasi tema, keyword, atau referensi
 */
public class GraphStructure {

    private Map<String, GraphNode> nodes;
    private int edgeCount;

    /**
     * Graph Node class
     */
    public static class GraphNode {
        String id;           // Ayat reference (e.g., "1:1")
        Ayat data;
        List<Edge> edges;    // Adjacent nodes

        public GraphNode(String id, Ayat data) {
            this.id = id;
            this.data = data;
            this.edges = new ArrayList<>();
        }
    }

    /**
     * Edge class (untuk weighted graph)
     */
    public static class Edge {
        GraphNode target;
        int weight;          // Similarity score or connection strength
        String relation;     // Type of relation (theme, keyword, etc.)

        public Edge(GraphNode target, int weight, String relation) {
            this.target = target;
            this.weight = weight;
            this.relation = relation;
        }
    }

    public GraphStructure() {
        this.nodes = new HashMap<>();
        this.edgeCount = 0;
    }

    /**
     * Menambah node (ayat) ke graph
     * Time Complexity: O(1)
     */
    public void addNode(Ayat ayat) {
        String id = ayat.getReference();
        if (!nodes.containsKey(id)) {
            nodes.put(id, new GraphNode(id, ayat));
        }
    }

    /**
     * Menambah edge (relasi) antar ayat
     * Time Complexity: O(1)
     */
    public void addEdge(String from, String to, int weight, String relation) {
        GraphNode fromNode = nodes.get(from);
        GraphNode toNode = nodes.get(to);

        if (fromNode != null && toNode != null) {
            fromNode.edges.add(new Edge(toNode, weight, relation));
            edgeCount++;
        }
    }

    /**
     * Build graph otomatis berdasarkan tema yang sama
     */
    public void buildThematicGraph(List<Ayat> ayats) {
        // Add all nodes
        for (Ayat ayat : ayats) {
            addNode(ayat);
        }

        // Connect ayats with same themes
        for (int i = 0; i < ayats.size(); i++) {
            for (int j = i + 1; j < ayats.size(); j++) {
                int similarity = calculateThematicSimilarity(ayats.get(i), ayats.get(j));
                if (similarity > 0) {
                    addEdge(ayats.get(i).getReference(), 
                           ayats.get(j).getReference(), 
                           similarity, "theme");
                }
            }
        }
    }

    /**
     * Calculate thematic similarity between two ayats
     */
    private int calculateThematicSimilarity(Ayat a1, Ayat a2) {
        int similarity = 0;
        
        // Count common themes
        for (String theme : a1.getThemes()) {
            if (a2.getThemes().contains(theme)) {
                similarity += 3;
            }
        }
        
        // Count common keywords
        for (String keyword : a1.getKeywords()) {
            if (a2.getKeywords().contains(keyword)) {
                similarity += 1;
            }
        }
        
        return similarity;
    }

    /**
     * BFS (Breadth-First Search) traversal
     * Time Complexity: O(V + E)
     */
    public List<Ayat> bfs(String startId) {
        List<Ayat> result = new ArrayList<>();
        if (!nodes.containsKey(startId)) {
            return result;
        }

        Set<String> visited = new HashSet<>();
        Queue<GraphNode> queue = new LinkedList<>();
        
        GraphNode startNode = nodes.get(startId);
        queue.offer(startNode);
        visited.add(startId);

        while (!queue.isEmpty()) {
            GraphNode current = queue.poll();
            result.add(current.data);

            for (Edge edge : current.edges) {
                if (!visited.contains(edge.target.id)) {
                    visited.add(edge.target.id);
                    queue.offer(edge.target);
                }
            }
        }

        return result;
    }

    /**
     * DFS (Depth-First Search) traversal
     * Time Complexity: O(V + E)
     */
    public List<Ayat> dfs(String startId) {
        List<Ayat> result = new ArrayList<>();
        if (!nodes.containsKey(startId)) {
            return result;
        }

        Set<String> visited = new HashSet<>();
        dfsRec(nodes.get(startId), visited, result);
        return result;
    }

    private void dfsRec(GraphNode node, Set<String> visited, List<Ayat> result) {
        visited.add(node.id);
        result.add(node.data);

        for (Edge edge : node.edges) {
            if (!visited.contains(edge.target.id)) {
                dfsRec(edge.target, visited, result);
            }
        }
    }

    /**
     * Find related ayats (connected nodes)
     */
    public List<Ayat> findRelated(String ayatReference) {
        List<Ayat> related = new ArrayList<>();
        GraphNode node = nodes.get(ayatReference);
        
        if (node != null) {
            for (Edge edge : node.edges) {
                related.add(edge.target.data);
            }
        }
        
        return related;
    }

    /**
     * Find shortest path between two ayats
     * Using BFS
     */
    public List<Ayat> findShortestPath(String from, String to) {
        if (!nodes.containsKey(from) || !nodes.containsKey(to)) {
            return new ArrayList<>();
        }

        Map<String, String> parent = new HashMap<>();
        Set<String> visited = new HashSet<>();
        Queue<GraphNode> queue = new LinkedList<>();

        GraphNode start = nodes.get(from);
        queue.offer(start);
        visited.add(from);
        parent.put(from, null);

        while (!queue.isEmpty()) {
            GraphNode current = queue.poll();
            
            if (current.id.equals(to)) {
                return reconstructPath(parent, from, to);
            }

            for (Edge edge : current.edges) {
                if (!visited.contains(edge.target.id)) {
                    visited.add(edge.target.id);
                    parent.put(edge.target.id, current.id);
                    queue.offer(edge.target);
                }
            }
        }

        return new ArrayList<>(); // No path found
    }

    private List<Ayat> reconstructPath(Map<String, String> parent, String from, String to) {
        List<Ayat> path = new ArrayList<>();
        String current = to;

        while (current != null) {
            path.add(0, nodes.get(current).data);
            current = parent.get(current);
        }

        return path;
    }

    /**
     * Get most connected ayats (highest degree)
     */
    public List<Map.Entry<String, Integer>> getMostConnectedAyats(int topN) {
        Map<String, Integer> degree = new HashMap<>();
        
        for (GraphNode node : nodes.values()) {
            degree.put(node.id, node.edges.size());
        }

        return degree.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(topN)
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    /**
     * Detect cycles in graph
     */
    public boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();

        for (String nodeId : nodes.keySet()) {
            if (hasCycleRec(nodes.get(nodeId), visited, recursionStack)) {
                return true;
            }
        }

        return false;
    }

    private boolean hasCycleRec(GraphNode node, Set<String> visited, Set<String> recursionStack) {
        if (recursionStack.contains(node.id)) {
            return true;
        }
        if (visited.contains(node.id)) {
            return false;
        }

        visited.add(node.id);
        recursionStack.add(node.id);

        for (Edge edge : node.edges) {
            if (hasCycleRec(edge.target, visited, recursionStack)) {
                return true;
            }
        }

        recursionStack.remove(node.id);
        return false;
    }

    // Utility methods
    public int getNodeCount() {
        return nodes.size();
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public boolean isEmpty() {
        return nodes.isEmpty();
    }

    public void clear() {
        nodes.clear();
        edgeCount = 0;
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "Graph Structure Analysis:\n" +
            "- Type: Directed Weighted Graph\n" +
            "- Vertices (Nodes): %d\n" +
            "- Edges (Connections): %d\n" +
            "- Avg Degree: %.2f\n" +
            "- Has Cycle: %s\n" +
            "- BFS: O(V + E)\n" +
            "- DFS: O(V + E)\n" +
            "- Shortest Path: O(V + E)\n" +
            "- Use Case: Related ayats, Theme connections, Path finding",
            getNodeCount(), getEdgeCount(),
            edgeCount * 2.0 / getNodeCount(),
            hasCycle() ? "Yes" : "No"
        );
    }
}
