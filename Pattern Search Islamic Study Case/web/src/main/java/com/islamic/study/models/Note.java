package com.islamic.study.models;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Model representing a user note/annotation on an ayat
 */
public class Note {
    private String id;
    private String ayatReference; // e.g., "1:1"
    private String content;
    private Set<String> tags;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String color; // For visual organization
    
    public Note() {
        this.id = UUID.randomUUID().toString();
        this.tags = new HashSet<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.color = "#FFD700"; // Default gold
    }
    
    public Note(String ayatReference, String content) {
        this();
        this.ayatReference = ayatReference;
        this.content = content;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getAyatReference() {
        return ayatReference;
    }
    
    public void setAyatReference(String ayatReference) {
        this.ayatReference = ayatReference;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
        this.updatedAt = LocalDateTime.now();
    }
    
    public Set<String> getTags() {
        return tags;
    }
    
    public void setTags(Set<String> tags) {
        this.tags = tags;
    }
    
    public void addTag(String tag) {
        this.tags.add(tag);
        this.updatedAt = LocalDateTime.now();
    }
    
    public void removeTag(String tag) {
        this.tags.remove(tag);
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean hasTag(String tag) {
        return this.tags.contains(tag);
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    @Override
    public String toString() {
        return String.format("Note[%s] on %s: %s (tags: %s)", 
            id.substring(0, 8), ayatReference, 
            content.length() > 50 ? content.substring(0, 50) + "..." : content,
            tags);
    }
}


