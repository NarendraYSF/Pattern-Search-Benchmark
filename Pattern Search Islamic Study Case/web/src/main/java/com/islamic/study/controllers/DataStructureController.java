package com.islamic.study.controllers;

import com.islamic.study.services.DataStructureService;
import com.islamic.study.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API Controller untuk demonstrasi Data Structures
 * 
 * Endpoints untuk:
 * - Array operations
 * - LinkedList operations
 * - Stack operations (History)
 * - Queue operations (Reading plan)
 * - HashMap operations
 * - HashSet operations
 * - Tree operations
 * - Graph operations
 * - Matrix operations
 * - Heap operations
 * - Trie operations
 */
@RestController
@RequestMapping("/api/datastructures")
@CrossOrigin(origins = "*")
public class DataStructureController {

    @Autowired
    private DataStructureService dsService;

    /**
     * GET /api/datastructures/demo/array
     * Demo Array operations
     */
    @GetMapping("/demo/array")
    public ResponseEntity<Map<String, Object>> demoArray() {
        return ResponseEntity.ok(dsService.demoArray());
    }

    /**
     * GET /api/datastructures/demo/linkedlist
     * Demo LinkedList operations
     */
    @GetMapping("/demo/linkedlist")
    public ResponseEntity<Map<String, Object>> demoLinkedList() {
        return ResponseEntity.ok(dsService.demoLinkedList());
    }

    /**
     * GET /api/datastructures/demo/stack
     * Demo Stack (History) operations
     */
    @GetMapping("/demo/stack")
    public ResponseEntity<Map<String, Object>> demoStack() {
        return ResponseEntity.ok(dsService.demoStack());
    }

    /**
     * GET /api/datastructures/demo/queue
     * Demo Queue (Reading Plan) operations
     */
    @GetMapping("/demo/queue")
    public ResponseEntity<Map<String, Object>> demoQueue() {
        return ResponseEntity.ok(dsService.demoQueue());
    }

    /**
     * GET /api/datastructures/demo/priorityqueue
     * Demo Priority Queue operations
     */
    @GetMapping("/demo/priorityqueue")
    public ResponseEntity<Map<String, Object>> demoPriorityQueue() {
        return ResponseEntity.ok(dsService.demoPriorityQueue());
    }

    /**
     * GET /api/datastructures/demo/hashmap
     * Demo HashMap operations
     */
    @GetMapping("/demo/hashmap")
    public ResponseEntity<Map<String, Object>> demoHashMap() {
        return ResponseEntity.ok(dsService.demoHashMap());
    }

    /**
     * GET /api/datastructures/demo/hashset
     * Demo HashSet operations
     */
    @GetMapping("/demo/hashset")
    public ResponseEntity<Map<String, Object>> demoHashSet() {
        return ResponseEntity.ok(dsService.demoHashSet());
    }

    /**
     * GET /api/datastructures/demo/tree
     * Demo Tree (Theme Tree) operations
     */
    @GetMapping("/demo/tree")
    public ResponseEntity<Map<String, Object>> demoTree() {
        return ResponseEntity.ok(dsService.demoTree());
    }

    /**
     * GET /api/datastructures/demo/graph
     * Demo Graph (Surah relationships) operations
     */
    @GetMapping("/demo/graph")
    public ResponseEntity<Map<String, Object>> demoGraph() {
        return ResponseEntity.ok(dsService.demoGraph());
    }

    /**
     * GET /api/datastructures/demo/matrix
     * Demo Matrix operations
     */
    @GetMapping("/demo/matrix")
    public ResponseEntity<Map<String, Object>> demoMatrix() {
        return ResponseEntity.ok(dsService.demoMatrix());
    }

    /**
     * GET /api/datastructures/demo/heap
     * Demo Heap operations
     */
    @GetMapping("/demo/heap")
    public ResponseEntity<Map<String, Object>> demoHeap() {
        return ResponseEntity.ok(dsService.demoHeap());
    }

    /**
     * GET /api/datastructures/demo/trie
     * Demo Trie (Autocomplete) operations
     */
    @GetMapping("/demo/trie")
    public ResponseEntity<Map<String, Object>> demoTrie() {
        return ResponseEntity.ok(dsService.demoTrie());
    }

    /**
     * GET /api/datastructures/demo/bst
     * Demo Binary Search Tree operations
     */
    @GetMapping("/demo/bst")
    public ResponseEntity<Map<String, Object>> demoBST() {
        return ResponseEntity.ok(dsService.demoBST());
    }

    /**
     * GET /api/datastructures/summary
     * Get summary of all data structures
     */
    @GetMapping("/summary")
    public ResponseEntity<DataStructureSummaryDTO> getSummary() {
        return ResponseEntity.ok(dsService.getDataStructureSummary());
    }

    /**
     * POST /api/datastructures/autocomplete
     * Trie autocomplete
     */
    @PostMapping("/autocomplete")
    public ResponseEntity<List<String>> autocomplete(@RequestBody Map<String, String> request) {
        String prefix = request.get("prefix");
        int limit = Integer.parseInt(request.getOrDefault("limit", "10"));
        return ResponseEntity.ok(dsService.autocomplete(prefix, limit));
    }
}
