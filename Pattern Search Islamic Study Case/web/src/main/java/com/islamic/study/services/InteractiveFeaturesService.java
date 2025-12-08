package com.islamic.study.services;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import com.islamic.study.datastructures.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * Service that uses Data Structures for FUNCTIONAL features
 * This is NOT a demo - these are actual working features
 */
@Service
public class InteractiveFeaturesService {

    @Autowired
    private QuranDataService quranDataService;

    // Data structures for functional features
    private AyatHashMap hashMap;
    private TrieSearch trie;
    private SurahGraph graph;
    private HistoryStack historyStack;
    private ReadingQueue readingQueue;
    private BinarySearchTree bst;
    private JuzHeap heap;
    private QuranMatrix matrix;

    @PostConstruct
    public void init() {
        List<Surah> surahs = quranDataService.getAllSurahs();
        
        // Initialize data structures
        hashMap = new AyatHashMap();
        trie = new TrieSearch();
        graph = new SurahGraph();
        historyStack = new HistoryStack(100);
        readingQueue = new ReadingQueue("User Reading Plan");
        bst = new BinarySearchTree();
        heap = new JuzHeap();
        matrix = new QuranMatrix(114, 300);

        // Load data
        loadDataStructures(surahs);
        
        System.out.println("✅ Interactive Features initialized with data structures!");
    }

    private void loadDataStructures(List<Surah> surahs) {
        for (Surah surah : surahs) {
            // Add to graph
            graph.addVertex(surah);
            
            for (Ayat ayat : surah.getAyats()) {
                // HashMap: fast lookup
                hashMap.put(ayat);
                
                // Trie: autocomplete
                trie.buildFromAyat(ayat);
                
                // BST: sorted access
                bst.insert(ayat);
                
                // Heap: priority queue
                heap.insert(ayat);
            }
        }

        // Matrix: 2D access
        matrix.loadFromSurahs(surahs);

        // Graph: build relationships
        buildSurahRelationships(surahs);
    }

    private void buildSurahRelationships(List<Surah> surahs) {
        for (int i = 0; i < surahs.size(); i++) {
            Surah current = surahs.get(i);
            
            // Sequential relationship
            if (i > 0) {
                graph.addEdge(current, surahs.get(i - 1), SurahGraph.EdgeType.SEQUENTIAL, 1.0);
            }
            if (i < surahs.size() - 1) {
                graph.addEdge(current, surahs.get(i + 1), SurahGraph.EdgeType.SEQUENTIAL, 1.0);
            }
            
            // Thematic relationships
            for (int j = 0; j < surahs.size(); j++) {
                if (i != j) {
                    Surah other = surahs.get(j);
                    if (current.getPrimaryTheme() != null && 
                        current.getPrimaryTheme().equals(other.getPrimaryTheme())) {
                        graph.addEdge(current, other, SurahGraph.EdgeType.THEMATIC, 0.8);
                    }
                }
            }
        }
    }

    // ===== TRIE FEATURES =====
    
    /**
     * Autocomplete using Trie - O(p + n) where p=prefix length, n=results
     */
    public List<String> getAutocompleteSuggestions(String prefix, int limit) {
        return trie.autocomplete(prefix, limit);
    }

    // ===== HASHMAP FEATURES =====
    
    /**
     * Fast lookup by reference using HashMap - O(1)
     */
    public Ayat fastLookupByReference(String reference) {
        return hashMap.get(reference);
    }

    // ===== GRAPH FEATURES =====
    
    /**
     * Find related surahs using Graph - O(V + E)
     */
    public List<Surah> findRelatedSurahs(int surahNumber) {
        Surah surah = quranDataService.getSurahByNumber(surahNumber);
        if (surah == null) {
            return new ArrayList<>();
        }
        
        // Get all related surahs (all edge types)
        List<Surah> allRelated = graph.getRelatedSurahs(surahNumber);
        
        // Get thematically related surahs
        List<Surah> thematic = graph.getRelatedSurahsByType(surahNumber, SurahGraph.EdgeType.THEMATIC);
        
        // Combine and deduplicate
        Set<Surah> related = new HashSet<>();
        related.addAll(allRelated);
        related.addAll(thematic);
        related.remove(surah); // Remove self
        
        return new ArrayList<>(related);
    }

    // ===== STACK FEATURES =====
    
    /**
     * Add to reading history using Stack - O(1)
     */
    public void addToHistory(Ayat ayat) {
        historyStack.push(ayat);
    }

    /**
     * Get reading history using Stack - O(n)
     */
    public List<Ayat> getReadingHistory(int limit) {
        Ayat[] historyArray = historyStack.getHistory();
        List<Ayat> historyList = new ArrayList<>();
        
        // Get last N items (most recent first)
        int count = Math.min(limit, historyArray.length);
        for (int i = historyArray.length - 1; i >= historyArray.length - count; i--) {
            historyList.add(historyArray[i]);
        }
        
        return historyList;
    }

    /**
     * Undo last read using Stack - O(1)
     */
    public Ayat undoLastRead() {
        if (historyStack.canUndo()) {
            return historyStack.pop();
        }
        return null;
    }

    /**
     * Check if can undo
     */
    public boolean canUndo() {
        return historyStack.canUndo();
    }

    // ===== QUEUE FEATURES =====
    
    /**
     * Add to reading queue using Queue - O(1)
     */
    public void addToReadingQueue(Ayat ayat) {
        readingQueue.enqueue(ayat);
    }

    /**
     * Get next to read using Queue - O(1)
     */
    public Ayat getNextToRead() {
        if (!readingQueue.isEmpty()) {
            return readingQueue.dequeue();
        }
        return null;
    }

    /**
     * Get reading plan (without removing)
     */
    public List<Ayat> getReadingPlan() {
        Ayat[] planArray = readingQueue.toArray();
        return Arrays.asList(planArray);
    }

    /**
     * Get remaining count in queue
     */
    public int getRemainingInQueue() {
        return readingQueue.getRemainingCount();
    }

    /**
     * Get estimated reading time
     */
    public double getEstimatedReadingTime() {
        return readingQueue.getTotalReadingTime();
    }

    // ===== BST FEATURES =====
    
    /**
     * Get sorted ayats using BST in-order traversal - O(n)
     */
    public List<Ayat> getSortedAyats(int limit) {
        List<Ayat> sorted = bst.inOrderTraversal();
        return sorted.subList(0, Math.min(limit, sorted.size()));
    }

    // ===== HEAP FEATURES =====
    
    /**
     * Get next priority read using Min-Heap - O(1) peek
     */
    public Ayat getNextPriorityRead() {
        if (!heap.isEmpty()) {
            return heap.peek();
        }
        return null;
    }

    // ===== MATRIX FEATURES =====
    
    /**
     * Get ayat from matrix using 2D access - O(1)
     */
    public Ayat getFromMatrix(int surahNumber, int ayatNumber) {
        return matrix.getAyat(surahNumber - 1, ayatNumber - 1);
    }
}

