package com.islamic.study.services;

import com.islamic.study.models.Note;
import com.islamic.study.datastructures.NotesLinkedList;
import com.islamic.study.datastructures.TagsHashSet;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for managing notes and tags
 * Uses LinkedList for chronological notes and HashSet for unique tags
 */
@Service
public class NotesService {
    
    private NotesLinkedList notes;
    private TagsHashSet tags;
    
    @PostConstruct
    public void init() {
        notes = new NotesLinkedList();
        tags = new TagsHashSet();
        System.out.println("✅ Notes & Tags System initialized!");
    }
    
    // ===== NOTES OPERATIONS =====
    
    /**
     * Add a new note - O(1)
     */
    public Note addNote(String ayatReference, String content) {
        Note note = new Note(ayatReference, content);
        notes.addLast(note);
        return note;
    }
    
    /**
     * Get note by ID - O(1)
     */
    public Note getNote(String noteId) {
        return notes.get(noteId);
    }
    
    /**
     * Update note content - O(1)
     */
    public boolean updateNote(String noteId, String newContent) {
        return notes.update(noteId, newContent);
    }
    
    /**
     * Delete note - O(1)
     */
    public boolean deleteNote(String noteId) {
        Note note = notes.get(noteId);
        if (note != null) {
            // Remove tag associations
            for (String tag : note.getTags()) {
                tags.detachTagFromNote(tag, noteId);
            }
            return notes.delete(noteId);
        }
        return false;
    }
    
    /**
     * Get all notes (newest first)
     */
    public List<Note> getAllNotes() {
        return notes.getAllReverseChronological();
    }
    
    /**
     * Get notes for specific ayat
     */
    public List<Note> getNotesForAyat(String ayatReference) {
        return notes.getNotesForAyat(ayatReference);
    }
    
    /**
     * Get recent notes
     */
    public List<Note> getRecentNotes(int count) {
        return notes.getRecent(count);
    }
    
    /**
     * Search notes by content
     */
    public List<Note> searchNotes(String query) {
        return notes.searchNotes(query);
    }
    
    /**
     * Get total notes count
     */
    public int getNotesCount() {
        return notes.size();
    }
    
    // ===== TAGS OPERATIONS =====
    
    /**
     * Add tag to note - O(1)
     */
    public boolean addTagToNote(String noteId, String tag) {
        Note note = notes.get(noteId);
        if (note != null) {
            note.addTag(tag);
            tags.attachTagToNote(tag, noteId);
            return true;
        }
        return false;
    }
    
    /**
     * Remove tag from note - O(1)
     */
    public boolean removeTagFromNote(String noteId, String tag) {
        Note note = notes.get(noteId);
        if (note != null) {
            note.removeTag(tag);
            tags.detachTagFromNote(tag, noteId);
            return true;
        }
        return false;
    }
    
    /**
     * Get notes with specific tag
     */
    public List<Note> getNotesWithTag(String tag) {
        return notes.getNotesWithTag(tag);
    }
    
    /**
     * Get all tags
     */
    public Set<String> getAllTags() {
        return tags.getAllTags();
    }
    
    /**
     * Get tags sorted by usage
     */
    public List<Map<String, Object>> getTagsSortedByUsage() {
        return tags.getTagsSortedByUsage();
    }
    
    /**
     * Get top tags
     */
    public List<String> getTopTags(int limit) {
        return tags.getTopTags(limit);
    }
    
    /**
     * Create new custom tag
     */
    public boolean createTag(String tag, String color) {
        return tags.addTag(tag, color);
    }
    
    /**
     * Delete tag (removes from all notes)
     */
    public boolean deleteTag(String tag) {
        // Remove from all notes
        Set<String> noteIds = tags.getNotesForTag(tag);
        for (String noteId : noteIds) {
            Note note = notes.get(noteId);
            if (note != null) {
                note.removeTag(tag);
            }
        }
        return tags.removeTag(tag);
    }
    
    /**
     * Update tag color
     */
    public void updateTagColor(String tag, String color) {
        tags.setTagColor(tag, color);
    }
    
    // ===== STATISTICS =====
    
    /**
     * Get notes statistics
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalNotes", notes.size());
        stats.put("totalTags", tags.getTotalTags());
        stats.put("topTags", tags.getTopTags(5));
        
        // Count notes per ayat
        Map<String, Integer> notesPerAyat = new HashMap<>();
        for (Note note : notes.getAllChronological()) {
            String ref = note.getAyatReference();
            notesPerAyat.put(ref, notesPerAyat.getOrDefault(ref, 0) + 1);
        }
        
        stats.put("ayatsWithNotes", notesPerAyat.size());
        stats.put("avgNotesPerAyat", notesPerAyat.isEmpty() ? 0 : 
            notes.size() / (double) notesPerAyat.size());
        
        return stats;
    }
    
    // ===== EXPORT/IMPORT =====
    
    /**
     * Export all notes and tags to JSON-like structure
     */
    public Map<String, Object> exportData() {
        Map<String, Object> export = new HashMap<>();
        
        // Export notes
        List<Map<String, Object>> notesExport = new ArrayList<>();
        for (Note note : notes.getAllChronological()) {
            Map<String, Object> noteData = new HashMap<>();
            noteData.put("id", note.getId());
            noteData.put("ayatReference", note.getAyatReference());
            noteData.put("content", note.getContent());
            noteData.put("tags", note.getTags());
            noteData.put("color", note.getColor());
            noteData.put("createdAt", note.getCreatedAt().toString());
            noteData.put("updatedAt", note.getUpdatedAt().toString());
            notesExport.add(noteData);
        }
        
        export.put("notes", notesExport);
        export.put("tags", tags.getTagsSortedByUsage());
        export.put("exportDate", new Date().toString());
        export.put("version", "1.0");
        
        return export;
    }
    
    /**
     * Clear all notes and tags
     */
    public void clearAll() {
        notes.clear();
        tags.clear();
    }
}


