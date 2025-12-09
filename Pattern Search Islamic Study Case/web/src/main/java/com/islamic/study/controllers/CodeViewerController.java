package com.islamic.study.controllers;

import com.islamic.study.models.CodeSnippet;
import com.islamic.study.utils.CodeSnippetsRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API Controller for Code Viewer
 * Provides code snippets in multiple languages
 */
@RestController
@RequestMapping("/api/code")
@CrossOrigin(origins = "*")
public class CodeViewerController {

    /**
     * GET /api/code/{name}
     * Get code snippet by name
     */
    @GetMapping("/{name}")
    public ResponseEntity<CodeSnippet> getCodeSnippet(@PathVariable String name) {
        CodeSnippet snippet = CodeSnippetsRepository.getSnippet(name);
        
        if (snippet == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(snippet);
    }

    /**
     * GET /api/code/all
     * Get all code snippets
     */
    @GetMapping("/all")
    public ResponseEntity<Map<String, CodeSnippet>> getAllSnippets() {
        return ResponseEntity.ok(CodeSnippetsRepository.getAllSnippets());
    }

    /**
     * GET /api/code/type/{type}
     * Get snippets by type (algorithm or datastructure)
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<CodeSnippet>> getSnippetsByType(@PathVariable String type) {
        List<CodeSnippet> snippets = CodeSnippetsRepository.getSnippetsByType(type);
        return ResponseEntity.ok(snippets);
    }

    /**
     * GET /api/code/algorithms
     * Get list of available algorithms
     */
    @GetMapping("/algorithms")
    public ResponseEntity<Map<String, Object>> getAvailableAlgorithms() {
        List<String> algorithms = CodeSnippetsRepository.getAvailableAlgorithms();
        
        Map<String, Object> response = new HashMap<>();
        response.put("algorithms", algorithms);
        response.put("count", algorithms.size());
        response.put("languages", Arrays.asList("pseudocode", "java", "python", "cpp"));
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/code/datastructures
     * Get list of available data structures
     */
    @GetMapping("/datastructures")
    public ResponseEntity<Map<String, Object>> getAvailableDataStructures() {
        List<String> dataStructures = CodeSnippetsRepository.getAvailableDataStructures();
        
        Map<String, Object> response = new HashMap<>();
        response.put("dataStructures", dataStructures);
        response.put("count", dataStructures.size());
        response.put("languages", Arrays.asList("pseudocode", "java", "python", "cpp"));
        
        return ResponseEntity.ok(response);
    }
}


