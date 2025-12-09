package com.islamic.study.datastructures;

import com.islamic.study.models.Note;
import java.util.*;

/**
 * Doubly LinkedList implementation for managing notes
 * Use case: Chronological order, easy insertion/deletion, bidirectional traversal
 * Complexity: O(1) insert/delete at ends, O(n) search
 */
public class NotesLinkedList {
    
    private class Node {
        Note data;
        Node prev;
        Node next;
        
        Node(Note data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
    
    private Node head;
    private Node tail;
    private int size;
    private Map<String, Node> noteIndex; // For O(1) lookup by ID
    
    public NotesLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.noteIndex = new HashMap<>();
    }
    
    /**
     * Add note to the end (most recent) - O(1)
     */
    public void addLast(Note note) {
        Node newNode = new Node(note);
        
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        
        noteIndex.put(note.getId(), newNode);
        size++;
    }
    
    /**
     * Add note to the beginning (oldest) - O(1)
     */
    public void addFirst(Note note) {
        Node newNode = new Node(note);
        
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        
        noteIndex.put(note.getId(), newNode);
        size++;
    }
    
    /**
     * Get note by ID - O(1) using index
     */
    public Note get(String noteId) {
        Node node = noteIndex.get(noteId);
        return node != null ? node.data : null;
    }
    
    /**
     * Update note - O(1)
     */
    public boolean update(String noteId, String newContent) {
        Node node = noteIndex.get(noteId);
        if (node != null) {
            node.data.setContent(newContent);
            return true;
        }
        return false;
    }
    
    /**
     * Delete note by ID - O(1)
     */
    public boolean delete(String noteId) {
        Node node = noteIndex.get(noteId);
        if (node == null) {
            return false;
        }
        
        // Remove from linked list
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }
        
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        
        // Remove from index
        noteIndex.remove(noteId);
        size--;
        
        return true;
    }
    
    /**
     * Get all notes in chronological order (oldest to newest)
     */
    public List<Note> getAllChronological() {
        List<Note> notes = new ArrayList<>();
        Node current = head;
        
        while (current != null) {
            notes.add(current.data);
            current = current.next;
        }
        
        return notes;
    }
    
    /**
     * Get all notes in reverse chronological order (newest to oldest)
     */
    public List<Note> getAllReverseChronological() {
        List<Note> notes = new ArrayList<>();
        Node current = tail;
        
        while (current != null) {
            notes.add(current.data);
            current = current.prev;
        }
        
        return notes;
    }
    
    /**
     * Get notes for specific ayat
     */
    public List<Note> getNotesForAyat(String ayatReference) {
        List<Note> notes = new ArrayList<>();
        Node current = head;
        
        while (current != null) {
            if (current.data.getAyatReference().equals(ayatReference)) {
                notes.add(current.data);
            }
            current = current.next;
        }
        
        return notes;
    }
    
    /**
     * Get notes with specific tag
     */
    public List<Note> getNotesWithTag(String tag) {
        List<Note> notes = new ArrayList<>();
        Node current = head;
        
        while (current != null) {
            if (current.data.hasTag(tag)) {
                notes.add(current.data);
            }
            current = current.next;
        }
        
        return notes;
    }
    
    /**
     * Search notes by content
     */
    public List<Note> searchNotes(String query) {
        List<Note> results = new ArrayList<>();
        Node current = head;
        String lowerQuery = query.toLowerCase();
        
        while (current != null) {
            if (current.data.getContent().toLowerCase().contains(lowerQuery)) {
                results.add(current.data);
            }
            current = current.next;
        }
        
        return results;
    }
    
    /**
     * Get recent notes (last N)
     */
    public List<Note> getRecent(int count) {
        List<Note> notes = new ArrayList<>();
        Node current = tail;
        int added = 0;
        
        while (current != null && added < count) {
            notes.add(current.data);
            current = current.prev;
            added++;
        }
        
        return notes;
    }
    
    /**
     * Clear all notes
     */
    public void clear() {
        head = tail = null;
        noteIndex.clear();
        size = 0;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
    
    @Override
    public String toString() {
        return String.format("NotesLinkedList[%d notes]", size);
    }
}


