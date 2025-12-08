package com.islamic.study.controllers;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import com.islamic.study.services.InteractiveFeaturesService;
import com.islamic.study.dto.AyatDTO;
import com.islamic.study.dto.SurahDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller for Interactive Features using Data Structures
 * These are FUNCTIONAL features, not just demos
 */
@RestController
@RequestMapping("/api/features")
@CrossOrigin(origins = "*")
public class InteractiveFeaturesController {

    @Autowired
    private InteractiveFeaturesService featuresService;

    /**
     * TRIE: Autocomplete search suggestions
     * POST /api/features/autocomplete
     */
    @PostMapping("/autocomplete")
    public ResponseEntity<Map<String, Object>> autocomplete(@RequestBody Map<String, String> request) {
        String prefix = request.getOrDefault("prefix", "");
        int limit = Integer.parseInt(request.getOrDefault("limit", "10"));
        
        long startTime = System.nanoTime();
        List<String> suggestions = featuresService.getAutocompleteSuggestions(prefix, limit);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        response.put("prefix", prefix);
        response.put("suggestions", suggestions);
        response.put("count", suggestions.size());
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "Trie");
        
        return ResponseEntity.ok(response);
    }

    /**
     * HASHMAP: Fast lookup by reference (e.g., "1:1")
     * GET /api/features/lookup/{reference}
     */
    @GetMapping("/lookup/{reference}")
    public ResponseEntity<Map<String, Object>> fastLookup(@PathVariable String reference) {
        long startTime = System.nanoTime();
        Ayat ayat = featuresService.fastLookupByReference(reference);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        if (ayat != null) {
            response.put("found", true);
            response.put("ayat", convertToAyatDTO(ayat));
        } else {
            response.put("found", false);
            response.put("message", "Ayat not found");
        }
        response.put("reference", reference);
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "HashMap");
        response.put("complexity", "O(1)");
        
        return ResponseEntity.ok(response);
    }

    /**
     * GRAPH: Find related surahs
     * GET /api/features/related-surahs/{surahNumber}
     */
    @GetMapping("/related-surahs/{surahNumber}")
    public ResponseEntity<Map<String, Object>> getRelatedSurahs(@PathVariable int surahNumber) {
        long startTime = System.nanoTime();
        List<Surah> relatedSurahs = featuresService.findRelatedSurahs(surahNumber);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        response.put("surahNumber", surahNumber);
        response.put("relatedSurahs", relatedSurahs.stream()
            .map(this::convertToSurahDTO)
            .collect(Collectors.toList()));
        response.put("count", relatedSurahs.size());
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "Graph");
        
        return ResponseEntity.ok(response);
    }

    /**
     * STACK: Add to reading history
     * POST /api/features/history/push
     */
    @PostMapping("/history/push")
    public ResponseEntity<Map<String, Object>> addToHistory(@RequestBody Map<String, String> request) {
        String reference = request.get("reference");
        Ayat ayat = featuresService.fastLookupByReference(reference);
        
        if (ayat != null) {
            featuresService.addToHistory(ayat);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Added to history",
                "reference", reference,
                "dataStructure", "Stack (LIFO)"
            ));
        }
        
        return ResponseEntity.badRequest().body(Map.of(
            "success", false,
            "message", "Ayat not found"
        ));
    }

    /**
     * STACK: Get reading history
     * GET /api/features/history
     */
    @GetMapping("/history")
    public ResponseEntity<Map<String, Object>> getHistory(
            @RequestParam(defaultValue = "10") int limit) {
        
        List<Ayat> history = featuresService.getReadingHistory(limit);
        
        Map<String, Object> response = new HashMap<>();
        response.put("history", history.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList()));
        response.put("count", history.size());
        response.put("canUndo", featuresService.canUndo());
        response.put("dataStructure", "Stack (LIFO)");
        
        return ResponseEntity.ok(response);
    }

    /**
     * STACK: Undo last read
     * POST /api/features/history/undo
     */
    @PostMapping("/history/undo")
    public ResponseEntity<Map<String, Object>> undoHistory() {
        Ayat removed = featuresService.undoLastRead();
        
        if (removed != null) {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Undo successful",
                "removed", convertToAyatDTO(removed),
                "dataStructure", "Stack"
            ));
        }
        
        return ResponseEntity.ok(Map.of(
            "success", false,
            "message", "Nothing to undo"
        ));
    }

    /**
     * QUEUE: Add to reading plan
     * POST /api/features/reading-plan/add
     */
    @PostMapping("/reading-plan/add")
    public ResponseEntity<Map<String, Object>> addToReadingPlan(@RequestBody Map<String, String> request) {
        String reference = request.get("reference");
        Ayat ayat = featuresService.fastLookupByReference(reference);
        
        if (ayat != null) {
            featuresService.addToReadingQueue(ayat);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Added to reading plan",
                "reference", reference,
                "dataStructure", "Queue (FIFO)"
            ));
        }
        
        return ResponseEntity.badRequest().body(Map.of(
            "success", false,
            "message", "Ayat not found"
        ));
    }

    /**
     * QUEUE: Get reading plan
     * GET /api/features/reading-plan
     */
    @GetMapping("/reading-plan")
    public ResponseEntity<Map<String, Object>> getReadingPlan() {
        List<Ayat> plan = featuresService.getReadingPlan();
        int remaining = featuresService.getRemainingInQueue();
        double estimatedTime = featuresService.getEstimatedReadingTime();
        
        Map<String, Object> response = new HashMap<>();
        response.put("plan", plan.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList()));
        response.put("count", plan.size());
        response.put("remaining", remaining);
        response.put("estimatedTimeMinutes", String.format("%.1f", estimatedTime / 60.0));
        response.put("dataStructure", "Queue (FIFO)");
        
        return ResponseEntity.ok(response);
    }

    /**
     * QUEUE: Read next ayat (dequeue)
     * POST /api/features/reading-plan/next
     */
    @PostMapping("/reading-plan/next")
    public ResponseEntity<Map<String, Object>> readNext() {
        Ayat next = featuresService.getNextToRead();
        
        if (next != null) {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "ayat", convertToAyatDTO(next),
                "remaining", featuresService.getRemainingInQueue(),
                "dataStructure", "Queue"
            ));
        }
        
        return ResponseEntity.ok(Map.of(
            "success", false,
            "message", "Reading plan is empty"
        ));
    }

    /**
     * BST: Get ayats in sorted order by reference
     * GET /api/features/sorted-ayats
     */
    @GetMapping("/sorted-ayats")
    public ResponseEntity<Map<String, Object>> getSortedAyats(
            @RequestParam(defaultValue = "20") int limit) {
        
        long startTime = System.nanoTime();
        List<Ayat> sortedAyats = featuresService.getSortedAyats(limit);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        response.put("ayats", sortedAyats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList()));
        response.put("count", sortedAyats.size());
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "Binary Search Tree");
        response.put("traversal", "In-Order (sorted)");
        
        return ResponseEntity.ok(response);
    }

    /**
     * HEAP: Get next ayat to read (by Juz priority)
     * GET /api/features/priority-read
     */
    @GetMapping("/priority-read")
    public ResponseEntity<Map<String, Object>> getPriorityRead() {
        long startTime = System.nanoTime();
        Ayat next = featuresService.getNextPriorityRead();
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        if (next != null) {
            response.put("found", true);
            response.put("ayat", convertToAyatDTO(next));
            response.put("priority", "Juz " + next.getJuzNumber() + " (earliest)");
        } else {
            response.put("found", false);
            response.put("message", "No ayats in heap");
        }
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "Min-Heap");
        
        return ResponseEntity.ok(response);
    }

    /**
     * MATRIX: Get ayat at specific position
     * GET /api/features/matrix/{surahNumber}/{ayatNumber}
     */
    @GetMapping("/matrix/{surahNumber}/{ayatNumber}")
    public ResponseEntity<Map<String, Object>> getFromMatrix(
            @PathVariable int surahNumber, 
            @PathVariable int ayatNumber) {
        
        long startTime = System.nanoTime();
        Ayat ayat = featuresService.getFromMatrix(surahNumber, ayatNumber);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        if (ayat != null) {
            response.put("found", true);
            response.put("ayat", convertToAyatDTO(ayat));
        } else {
            response.put("found", false);
            response.put("message", "Position empty in matrix");
        }
        response.put("position", "[" + surahNumber + "][" + ayatNumber + "]");
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "Matrix (2D Array)");
        response.put("complexity", "O(1)");
        
        return ResponseEntity.ok(response);
    }

    // Helper converter methods
    private AyatDTO convertToAyatDTO(Ayat ayat) {
        AyatDTO dto = new AyatDTO();
        dto.setSurahNumber(ayat.getSurahNumber());
        dto.setAyatNumber(ayat.getAyatNumber());
        dto.setArabicText(ayat.getArabicText());
        dto.setTransliteration(ayat.getTransliteration());
        dto.setTranslation(ayat.getTranslation());
        dto.setReference(ayat.getReference());
        dto.setJuzNumber(ayat.getJuzNumber());
        dto.setPageNumber(ayat.getPageNumber());
        dto.setThemes(ayat.getThemes());
        dto.setKeywords(ayat.getKeywords());
        return dto;
    }

    private SurahDTO convertToSurahDTO(Surah surah) {
        SurahDTO dto = new SurahDTO();
        dto.setNumber(surah.getNumber());
        dto.setNameArabic(surah.getNameArabic());
        dto.setNameEnglish(surah.getNameEnglish());
        dto.setMeaning(surah.getMeaning());
        dto.setRevelationType(surah.getRevelationType());
        dto.setNumberOfAyats(surah.getNumberOfAyats());
        dto.setPrimaryTheme(surah.getPrimaryTheme());
        return dto;
    }
}

