package com.islamic.study.controllers;

import com.islamic.study.models.Note;
import com.islamic.study.services.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API Controller for Notes & Tags System
 */
@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NotesController {

    @Autowired
    private NotesService notesService;

    // ===== NOTES ENDPOINTS =====

    /**
     * POST /api/notes/add
     * Add a new note
     */
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addNote(@RequestBody Map<String, String> request) {
        String ayatReference = request.get("ayatReference");
        String content = request.get("content");
        
        if (ayatReference == null || content == null) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "ayatReference and content are required"
            ));
        }
        
        long startTime = System.nanoTime();
        Note note = notesService.addNote(ayatReference, content);
        long endTime = System.nanoTime();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Note added successfully");
        response.put("note", convertNoteToMap(note));
        response.put("executionTimeMs", String.format("%.3f", (endTime - startTime) / 1_000_000.0));
        response.put("dataStructure", "LinkedList");
        response.put("complexity", "O(1)");
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/notes/{noteId}
     * Get a specific note
     */
    @GetMapping("/{noteId}")
    public ResponseEntity<Map<String, Object>> getNote(@PathVariable String noteId) {
        Note note = notesService.getNote(noteId);
        
        if (note == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "note", convertNoteToMap(note),
            "dataStructure", "LinkedList + HashMap Index",
            "complexity", "O(1)"
        ));
    }

    /**
     * PUT /api/notes/{noteId}
     * Update note content
     */
    @PutMapping("/{noteId}")
    public ResponseEntity<Map<String, Object>> updateNote(
            @PathVariable String noteId,
            @RequestBody Map<String, String> request) {
        
        String newContent = request.get("content");
        if (newContent == null) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "content is required"
            ));
        }
        
        boolean updated = notesService.updateNote(noteId, newContent);
        
        if (updated) {
            Note note = notesService.getNote(noteId);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Note updated successfully",
                "note", convertNoteToMap(note),
                "complexity", "O(1)"
            ));
        }
        
        return ResponseEntity.notFound().build();
    }

    /**
     * DELETE /api/notes/{noteId}
     * Delete a note
     */
    @DeleteMapping("/{noteId}")
    public ResponseEntity<Map<String, Object>> deleteNote(@PathVariable String noteId) {
        boolean deleted = notesService.deleteNote(noteId);
        
        if (deleted) {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Note deleted successfully",
                "complexity", "O(1)"
            ));
        }
        
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /api/notes
     * Get all notes
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllNotes(
            @RequestParam(defaultValue = "50") int limit) {
        
        List<Note> allNotes = notesService.getAllNotes();
        List<Note> limitedNotes = allNotes.stream()
            .limit(limit)
            .collect(java.util.stream.Collectors.toList());
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "notes", limitedNotes.stream()
                .map(this::convertNoteToMap)
                .collect(java.util.stream.Collectors.toList()),
            "count", limitedNotes.size(),
            "total", allNotes.size(),
            "order", "Newest first"
        ));
    }

    /**
     * GET /api/notes/ayat/{reference}
     * Get notes for specific ayat
     */
    @GetMapping("/ayat/{reference}")
    public ResponseEntity<Map<String, Object>> getNotesForAyat(@PathVariable String reference) {
        List<Note> ayatNotes = notesService.getNotesForAyat(reference);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "ayatReference", reference,
            "notes", ayatNotes.stream()
                .map(this::convertNoteToMap)
                .collect(java.util.stream.Collectors.toList()),
            "count", ayatNotes.size()
        ));
    }

    /**
     * GET /api/notes/recent
     * Get recent notes
     */
    @GetMapping("/recent")
    public ResponseEntity<Map<String, Object>> getRecentNotes(
            @RequestParam(defaultValue = "10") int count) {
        
        List<Note> recentNotes = notesService.getRecentNotes(count);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "notes", recentNotes.stream()
                .map(this::convertNoteToMap)
                .collect(java.util.stream.Collectors.toList()),
            "count", recentNotes.size()
        ));
    }

    /**
     * POST /api/notes/search
     * Search notes by content
     */
    @PostMapping("/search")
    public ResponseEntity<Map<String, Object>> searchNotes(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        
        if (query == null || query.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "query is required"
            ));
        }
        
        List<Note> results = notesService.searchNotes(query);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "query", query,
            "results", results.stream()
                .map(this::convertNoteToMap)
                .collect(java.util.stream.Collectors.toList()),
            "count", results.size()
        ));
    }

    // ===== TAGS ENDPOINTS =====

    /**
     * POST /api/notes/{noteId}/tags
     * Add tag to note
     */
    @PostMapping("/{noteId}/tags")
    public ResponseEntity<Map<String, Object>> addTagToNote(
            @PathVariable String noteId,
            @RequestBody Map<String, String> request) {
        
        String tag = request.get("tag");
        if (tag == null) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "tag is required"
            ));
        }
        
        boolean added = notesService.addTagToNote(noteId, tag);
        
        if (added) {
            Note note = notesService.getNote(noteId);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Tag added to note",
                "note", convertNoteToMap(note),
                "dataStructure", "HashSet",
                "complexity", "O(1)"
            ));
        }
        
        return ResponseEntity.notFound().build();
    }

    /**
     * DELETE /api/notes/{noteId}/tags/{tag}
     * Remove tag from note
     */
    @DeleteMapping("/{noteId}/tags/{tag}")
    public ResponseEntity<Map<String, Object>> removeTagFromNote(
            @PathVariable String noteId,
            @PathVariable String tag) {
        
        boolean removed = notesService.removeTagFromNote(noteId, tag);
        
        if (removed) {
            Note note = notesService.getNote(noteId);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Tag removed from note",
                "note", convertNoteToMap(note),
                "complexity", "O(1)"
            ));
        }
        
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /api/notes/tags/{tag}
     * Get notes with specific tag
     */
    @GetMapping("/tags/{tag}")
    public ResponseEntity<Map<String, Object>> getNotesWithTag(@PathVariable String tag) {
        List<Note> taggedNotes = notesService.getNotesWithTag(tag);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "tag", tag,
            "notes", taggedNotes.stream()
                .map(this::convertNoteToMap)
                .collect(java.util.stream.Collectors.toList()),
            "count", taggedNotes.size()
        ));
    }

    /**
     * GET /api/notes/tags
     * Get all tags with usage count
     */
    @GetMapping("/tags")
    public ResponseEntity<Map<String, Object>> getAllTags() {
        return ResponseEntity.ok(Map.of(
            "success", true,
            "tags", notesService.getTagsSortedByUsage(),
            "count", notesService.getAllTags().size(),
            "dataStructure", "HashSet"
        ));
    }

    /**
     * POST /api/notes/tags/create
     * Create a new tag
     */
    @PostMapping("/tags/create")
    public ResponseEntity<Map<String, Object>> createTag(@RequestBody Map<String, String> request) {
        String tag = request.get("tag");
        String color = request.getOrDefault("color", "#757575");
        
        if (tag == null) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "tag is required"
            ));
        }
        
        boolean created = notesService.createTag(tag, color);
        
        return ResponseEntity.ok(Map.of(
            "success", created,
            "message", created ? "Tag created" : "Tag already exists",
            "tag", tag,
            "color", color
        ));
    }

    // ===== STATISTICS & EXPORT =====

    /**
     * GET /api/notes/statistics
     * Get notes statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        return ResponseEntity.ok(notesService.getStatistics());
    }

    /**
     * GET /api/notes/export
     * Export all notes and tags
     */
    @GetMapping("/export")
    public ResponseEntity<Map<String, Object>> exportData() {
        return ResponseEntity.ok(notesService.exportData());
    }

    // ===== HELPER METHODS =====

    private Map<String, Object> convertNoteToMap(Note note) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", note.getId());
        map.put("ayatReference", note.getAyatReference());
        map.put("content", note.getContent());
        map.put("tags", note.getTags());
        map.put("color", note.getColor());
        map.put("createdAt", note.getCreatedAt().toString());
        map.put("updatedAt", note.getUpdatedAt().toString());
        return map;
    }
}


