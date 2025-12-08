package com.islamic.study.services;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import com.islamic.study.datastructures.*;
import com.islamic.study.dto.DataStructureSummaryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * Service untuk demonstrasi berbagai Data Structures
 */
@Service
public class DataStructureService {

    @Autowired
    private QuranDataService quranDataService;

    private AyatArray ayatArray;
    private AyatLinkedList ayatLinkedList;
    private ReadingQueue readingQueue;
    private HistoryStack historyStack;
    private AyatHashMap ayatHashMap;
    private ThemeHashSet themeHashSet;
    private ThemeTree themeTree;
    private SurahGraph surahGraph;
    private QuranMatrix quranMatrix;
    private JuzHeap juzHeap;
    private TrieSearch trieSearch;
    private BinarySearchTree bst;

    @PostConstruct
    public void init() {
        List<Surah> surahs = quranDataService.getAllSurahs();
        
        // Initialize all data structures
        ayatArray = new AyatArray(100);
        ayatLinkedList = new AyatLinkedList();
        readingQueue = new ReadingQueue("Daily Reading");
        historyStack = new HistoryStack(50);
        ayatHashMap = new AyatHashMap();
        themeHashSet = new ThemeHashSet();
        themeTree = new ThemeTree("Islamic Themes");
        surahGraph = new SurahGraph();
        quranMatrix = new QuranMatrix(114, 300);
        juzHeap = new JuzHeap();
        trieSearch = new TrieSearch();
        bst = new BinarySearchTree();

        // Load data into structures
        loadDataIntoStructures(surahs);
        
        System.out.println("✅ Data Structures initialized successfully!");
    }

    private void loadDataIntoStructures(List<Surah> surahs) {
        for (Surah surah : surahs) {
            surahGraph.addVertex(surah);
            
            for (Ayat ayat : surah.getAyats()) {
                ayatArray.add(ayat);
                ayatLinkedList.addLast(ayat);
                ayatHashMap.put(ayat);
                themeHashSet.extractFromAyat(ayat);
                juzHeap.insert(ayat);
                trieSearch.buildFromAyat(ayat);
                bst.insert(ayat);
            }
        }

        quranMatrix.loadFromSurahs(surahs);
        buildThemeTree();
        buildSurahGraph(surahs);
    }

    private void buildThemeTree() {
        // Build hierarchical theme structure
        ThemeTree.ThemeNode faithNode = themeTree.new ThemeNode("Faith");
        ThemeTree.ThemeNode tawhidNode = themeTree.new ThemeNode("Tawhid");
        ThemeTree.ThemeNode worshipNode = themeTree.new ThemeNode("Worship");
        
        themeTree.getRoot().addChild(faithNode);
        faithNode.addChild(tawhidNode);
        faithNode.addChild(worshipNode);
    }

    private void buildSurahGraph(List<Surah> surahs) {
        // Build relationships
        for (int i = 0; i < surahs.size() - 1; i++) {
            Surah current = surahs.get(i);
            Surah next = surahs.get(i + 1);
            
            // Sequential relationship
            surahGraph.addEdge(current, next, SurahGraph.EdgeType.SEQUENTIAL, 1.0);
            
            // Thematic relationship (if same primary theme)
            if (current.getPrimaryTheme() != null && 
                current.getPrimaryTheme().equals(next.getPrimaryTheme())) {
                surahGraph.addEdge(current, next, SurahGraph.EdgeType.THEMATIC, 0.8);
            }
        }
    }

    // Demo methods
    public Map<String, Object> demoArray() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Array");
        result.put("description", "Dynamic array untuk fast random access");
        result.put("size", ayatArray.size());
        result.put("complexity", Map.of(
            "access", "O(1)",
            "search", "O(n)",
            "insert", "O(1) amortized",
            "delete", "O(n)"
        ));
        result.put("useCase", "Fast random access ke ayat tertentu");
        
        // Example operations
        if (ayatArray.size() > 0) {
            result.put("example", Map.of(
                "first", ayatArray.get(0).getReference(),
                "binarySearchDemo", ayatArray.binarySearch(1)
            ));
        }
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoLinkedList() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Linked List");
        result.put("description", "Doubly linked list untuk sequential access");
        result.put("size", ayatLinkedList.size());
        result.put("complexity", Map.of(
            "access", "O(n)",
            "insertFirst", "O(1)",
            "insertLast", "O(1)",
            "deleteFirst", "O(1)"
        ));
        result.put("useCase", "Sequential reading, efficient insertion/deletion");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoStack() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Stack (History)");
        result.put("description", "LIFO untuk undo/redo functionality");
        result.put("size", historyStack.size());
        result.put("canUndo", historyStack.canUndo());
        result.put("canRedo", historyStack.canRedo());
        result.put("complexity", Map.of(
            "push", "O(1)",
            "pop", "O(1)",
            "peek", "O(1)"
        ));
        result.put("useCase", "Navigation history, undo/redo");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoQueue() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Queue (Reading Plan)");
        result.put("description", "FIFO untuk sequential reading plan");
        result.put("planName", readingQueue.getPlanName());
        result.put("remaining", readingQueue.getRemainingCount());
        result.put("estimatedTime", String.format("%.1f minutes", 
                   readingQueue.getTotalReadingTime() / 60.0));
        result.put("complexity", Map.of(
            "enqueue", "O(1)",
            "dequeue", "O(1)",
            "peek", "O(1)"
        ));
        result.put("useCase", "Daily reading plan, hafalan queue");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoPriorityQueue() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Priority Queue");
        result.put("description", "Queue dengan prioritas (shortest ayat first)");
        result.put("complexity", Map.of(
            "enqueue", "O(log n)",
            "dequeue", "O(log n)",
            "peek", "O(1)"
        ));
        result.put("useCase", "Smart reading plan berdasarkan difficulty");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoHashMap() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "HashMap");
        result.put("description", "Key-value pairs untuk O(1) lookup");
        result.put("size", ayatHashMap.size());
        result.put("complexity", Map.of(
            "insert", "O(1) average",
            "search", "O(1) average",
            "delete", "O(1) average"
        ));
        result.put("useCase", "Fast ayat lookup by reference (e.g., 1:1)");
        
        // Example
        Ayat example = ayatHashMap.get("1:1");
        if (example != null) {
            result.put("example", Map.of(
                "reference", "1:1",
                "found", example.getTransliteration()
            ));
        }
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoHashSet() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "HashSet");
        result.put("description", "Set untuk unique themes & keywords");
        result.put("themeCount", themeHashSet.getThemeCount());
        result.put("keywordCount", themeHashSet.getKeywordCount());
        result.put("complexity", Map.of(
            "add", "O(1) average",
            "contains", "O(1) average",
            "remove", "O(1) average"
        ));
        result.put("useCase", "Unique collection, fast membership testing");
        result.put("uniqueThemes", themeHashSet.getAllThemes());
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoTree() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Tree (Theme Hierarchy)");
        result.put("description", "Hierarchical organization of themes");
        result.put("height", themeTree.getHeight());
        result.put("complexity", Map.of(
            "search", "O(n) DFS/BFS",
            "insert", "O(1) if parent known"
        ));
        result.put("useCase", "Hierarchical theme organization, parent-child relationships");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoGraph() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Graph (Surah Relationships)");
        result.put("description", "Network of related surahs");
        result.put("vertices", surahGraph.getVertexCount());
        result.put("edges", surahGraph.getEdgeCount());
        result.put("hasCycle", surahGraph.hasCycle());
        result.put("complexity", Map.of(
            "addVertex", "O(1)",
            "addEdge", "O(1)",
            "BFS", "O(V + E)",
            "DFS", "O(V + E)"
        ));
        result.put("useCase", "Discover related surahs, citation network, thematic connections");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoMatrix() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Matrix (114 x 286)");
        result.put("description", "2D array: rows=surahs, cols=ayats");
        result.put("rows", quranMatrix.getRows());
        result.put("cols", quranMatrix.getMaxCols());
        result.put("totalAyats", quranMatrix.countTotalAyats());
        result.put("complexity", Map.of(
            "access", "O(1)",
            "search", "O(n*m)",
            "transpose", "O(n*m)"
        ));
        result.put("useCase", "Quick access, pattern analysis, reorganization");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoHeap() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Min-Heap (by Juz)");
        result.put("description", "Always get ayat from earliest Juz");
        result.put("size", juzHeap.size());
        result.put("complexity", Map.of(
            "insert", "O(log n)",
            "extractMin", "O(log n)",
            "peek", "O(1)"
        ));
        result.put("useCase", "Sequential reading plan, heap sort");
        
        if (!juzHeap.isEmpty()) {
            Ayat next = juzHeap.peek();
            result.put("nextToRead", Map.of(
                "reference", next.getReference(),
                "juz", next.getJuzNumber()
            ));
        }
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoTrie() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Trie (Prefix Tree)");
        result.put("description", "Autocomplete dan prefix search");
        result.put("wordCount", trieSearch.getWordCount());
        result.put("complexity", Map.of(
            "insert", "O(m) m=word length",
            "search", "O(m)",
            "prefixSearch", "O(p + n) p=prefix, n=results"
        ));
        result.put("useCase", "Autocomplete suggestions, prefix matching");
        
        // Example autocomplete
        List<String> suggestions = trieSearch.autocomplete("al", 5);
        result.put("autocompleteExample", Map.of(
            "prefix", "al",
            "suggestions", suggestions
        ));
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public Map<String, Object> demoBST() {
        long startTime = System.nanoTime();
        
        Map<String, Object> result = new HashMap<>();
        result.put("name", "Binary Search Tree");
        result.put("description", "Sorted tree untuk range queries");
        result.put("size", bst.size());
        result.put("height", bst.getHeight());
        result.put("complexity", Map.of(
            "insert", "O(log n) average",
            "search", "O(log n) average",
            "inOrder", "O(n) - sorted output"
        ));
        result.put("useCase", "Sorted storage, range queries, in-order traversal");
        
        long endTime = System.nanoTime();
        result.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        
        return result;
    }

    public DataStructureSummaryDTO getDataStructureSummary() {
        DataStructureSummaryDTO summary = new DataStructureSummaryDTO();

        summary.addStructure("array", new DataStructureSummaryDTO.DataStructureInfo(
            "Array", 
            "Dynamic array untuk fast random access",
            "Access: O(1), Search: O(n)",
            "Fast random access ke ayat",
            ayatArray.size()
        ));

        summary.addStructure("linkedlist", new DataStructureSummaryDTO.DataStructureInfo(
            "Linked List",
            "Doubly linked list untuk sequential access",
            "Insert/Delete: O(1), Access: O(n)",
            "Sequential reading, efficient insertion",
            ayatLinkedList.size()
        ));

        summary.addStructure("stack", new DataStructureSummaryDTO.DataStructureInfo(
            "Stack",
            "LIFO untuk history tracking",
            "Push/Pop/Peek: O(1)",
            "Undo/Redo, navigation history",
            historyStack.size()
        ));

        summary.addStructure("queue", new DataStructureSummaryDTO.DataStructureInfo(
            "Queue",
            "FIFO untuk reading plan",
            "Enqueue/Dequeue: O(1)",
            "Daily reading plan, sequential processing",
            readingQueue.getRemainingCount()
        ));

        summary.addStructure("hashmap", new DataStructureSummaryDTO.DataStructureInfo(
            "HashMap",
            "Key-value untuk fast lookup",
            "Insert/Search/Delete: O(1) avg",
            "Fast ayat lookup by reference",
            ayatHashMap.size()
        ));

        summary.addStructure("hashset", new DataStructureSummaryDTO.DataStructureInfo(
            "HashSet",
            "Set untuk unique items",
            "Add/Contains: O(1) avg",
            "Unique themes & keywords collection",
            themeHashSet.getThemeCount() + themeHashSet.getKeywordCount()
        ));

        summary.addStructure("tree", new DataStructureSummaryDTO.DataStructureInfo(
            "Tree",
            "Hierarchical theme organization",
            "Search: O(n), Insert: O(1)",
            "Theme hierarchy, parent-child relationships",
            themeTree.getHeight()
        ));

        summary.addStructure("graph", new DataStructureSummaryDTO.DataStructureInfo(
            "Graph",
            "Surah relationship network",
            "Add: O(1), BFS/DFS: O(V+E)",
            "Related surahs, thematic connections",
            surahGraph.getVertexCount()
        ));

        summary.addStructure("matrix", new DataStructureSummaryDTO.DataStructureInfo(
            "Matrix",
            "2D array (114 surahs x 286 ayats)",
            "Access: O(1), Transpose: O(n*m)",
            "Quick access, pattern analysis",
            quranMatrix.countTotalAyats()
        ));

        summary.addStructure("heap", new DataStructureSummaryDTO.DataStructureInfo(
            "Min-Heap",
            "Priority queue by Juz number",
            "Insert/Extract: O(log n), Peek: O(1)",
            "Sequential reading from earliest Juz",
            juzHeap.size()
        ));

        summary.addStructure("trie", new DataStructureSummaryDTO.DataStructureInfo(
            "Trie",
            "Prefix tree untuk autocomplete",
            "Insert/Search: O(m) m=length",
            "Autocomplete, prefix matching",
            trieSearch.getWordCount()
        ));

        summary.addStructure("bst", new DataStructureSummaryDTO.DataStructureInfo(
            "Binary Search Tree",
            "Sorted tree untuk range queries",
            "Insert/Search: O(log n) avg",
            "Sorted storage, range queries",
            bst.size()
        ));

        return summary;
    }

    public List<String> autocomplete(String prefix, int limit) {
        return trieSearch.autocomplete(prefix, limit);
    }
}
