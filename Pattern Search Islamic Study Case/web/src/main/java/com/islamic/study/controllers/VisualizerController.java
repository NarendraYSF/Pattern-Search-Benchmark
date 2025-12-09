package com.islamic.study.controllers;

import com.islamic.study.models.VisualizationResult;
import com.islamic.study.services.AlgorithmVisualizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API Controller for Algorithm Visualization
 */
@RestController
@RequestMapping("/api/visualizer")
@CrossOrigin(origins = "*")
public class VisualizerController {

    @Autowired
    private AlgorithmVisualizerService visualizerService;

    /**
     * POST /api/visualizer/run
     * Run and visualize a single algorithm
     */
    @PostMapping("/run")
    public ResponseEntity<VisualizationResult> visualizeAlgorithm(@RequestBody Map<String, String> request) {
        String algorithm = request.getOrDefault("algorithm", "naive");
        String text = request.getOrDefault("text", "");
        String pattern = request.getOrDefault("pattern", "");
        
        if (text.isEmpty() || pattern.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        VisualizationResult result = visualizerService.visualize(algorithm, text, pattern);
        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/visualizer/compare
     * Compare multiple algorithms side-by-side
     */
    @PostMapping("/compare")
    public ResponseEntity<Map<String, Object>> compareAlgorithms(@RequestBody Map<String, Object> request) {
        String text = (String) request.getOrDefault("text", "");
        String pattern = (String) request.getOrDefault("pattern", "");
        
        @SuppressWarnings("unchecked")
        List<String> algorithms = (List<String>) request.getOrDefault("algorithms", 
            Arrays.asList("naive", "kmp", "boyer-moore"));
        
        if (text.isEmpty() || pattern.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Map<String, VisualizationResult> results = 
            visualizerService.compareAlgorithms(text, pattern, algorithms);
        
        Map<String, Object> response = new HashMap<>();
        response.put("text", text);
        response.put("pattern", pattern);
        response.put("algorithms", results);
        response.put("statistics", visualizerService.getComparisonStats(results));
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/visualizer/algorithms
     * Get list of available algorithms
     */
    @GetMapping("/algorithms")
    public ResponseEntity<Map<String, Object>> getAvailableAlgorithms() {
        List<Map<String, String>> algorithms = new ArrayList<>();
        
        algorithms.add(Map.of(
            "id", "naive",
            "name", "Naive (Brute Force)",
            "complexity", "O(n*m)",
            "description", "Simple brute force, checks every position"
        ));
        
        algorithms.add(Map.of(
            "id", "kmp",
            "name", "KMP (Knuth-Morris-Pratt)",
            "complexity", "O(n+m)",
            "description", "Uses LPS array to avoid redundant comparisons"
        ));
        
        algorithms.add(Map.of(
            "id", "boyer-moore",
            "name", "Boyer-Moore",
            "complexity", "O(n/m) best case",
            "description", "Compares from right to left, uses bad character rule"
        ));
        
        return ResponseEntity.ok(Map.of(
            "algorithms", algorithms,
            "count", algorithms.size()
        ));
    }

    /**
     * GET /api/visualizer/examples
     * Get example text/pattern pairs for testing
     */
    @GetMapping("/examples")
    public ResponseEntity<List<Map<String, String>>> getExamples() {
        List<Map<String, String>> examples = new ArrayList<>();
        
        examples.add(Map.of(
            "name", "Simple Example",
            "text", "ABABCABABA",
            "pattern", "ABA",
            "description", "Basic pattern matching"
        ));
        
        examples.add(Map.of(
            "name", "Bismillah",
            "text", "Bismillahirrahmanirrahim",
            "pattern", "rah",
            "description", "Islamic phrase"
        ));
        
        examples.add(Map.of(
            "name", "Repeated Pattern",
            "text", "AAAAAAAAAA",
            "pattern", "AAA",
            "description", "Tests worst-case scenarios"
        ));
        
        examples.add(Map.of(
            "name", "Long Text",
            "text", "Alhamdulillahi Rabbil Alamin Arrahmanir Rahim",
            "pattern", "rah",
            "description", "Multiple matches"
        ));
        
        return ResponseEntity.ok(examples);
    }
}


