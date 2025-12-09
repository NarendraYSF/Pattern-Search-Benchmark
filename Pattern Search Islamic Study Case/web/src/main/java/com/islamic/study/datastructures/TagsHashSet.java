package com.islamic.study.datastructures;

import java.util.*;

/**
 * HashSet implementation for managing tags
 * Use case: Unique tags, O(1) add/remove/contains, tag cloud
 * Complexity: O(1) for all basic operations
 */
public class TagsHashSet {
    
    private Set<String> allTags;
    private Map<String, Integer> tagCount; // Tag -> usage count
    private Map<String, Set<String>> tagToNotes; // Tag -> Set of note IDs
    private Map<String, String> tagColors; // Tag -> color
    
    public TagsHashSet() {
        this.allTags = new HashSet<>();
        this.tagCount = new HashMap<>();
        this.tagToNotes = new HashMap<>();
        this.tagColors = new HashMap<>();
        initializeDefaultTags();
    }
    
    /**
     * Initialize some default tags
     */
    private void initializeDefaultTags() {
        addTag("Important", "#FF5252");
        addTag("Favorite", "#FFD700");
        addTag("ToStudy", "#4CAF50");
        addTag("Memorized", "#2196F3");
        addTag("Question", "#FF9800");
        addTag("Reflection", "#9C27B0");
    }
    
    /**
     * Add a new tag - O(1)
     */
    public boolean addTag(String tag) {
        return addTag(tag, getRandomColor());
    }
    
    /**
     * Add tag with custom color - O(1)
     */
    public boolean addTag(String tag, String color) {
        if (tag == null || tag.trim().isEmpty()) {
            return false;
        }
        
        String normalizedTag = normalizeTag(tag);
        boolean added = allTags.add(normalizedTag);
        
        if (added) {
            tagCount.put(normalizedTag, 0);
            tagToNotes.put(normalizedTag, new HashSet<>());
            tagColors.put(normalizedTag, color);
        }
        
        return added;
    }
    
    /**
     * Remove a tag - O(1)
     */
    public boolean removeTag(String tag) {
        String normalizedTag = normalizeTag(tag);
        boolean removed = allTags.remove(normalizedTag);
        
        if (removed) {
            tagCount.remove(normalizedTag);
            tagToNotes.remove(normalizedTag);
            tagColors.remove(normalizedTag);
        }
        
        return removed;
    }
    
    /**
     * Check if tag exists - O(1)
     */
    public boolean hasTag(String tag) {
        return allTags.contains(normalizeTag(tag));
    }
    
    /**
     * Attach tag to a note - O(1)
     */
    public void attachTagToNote(String tag, String noteId) {
        String normalizedTag = normalizeTag(tag);
        
        if (!hasTag(normalizedTag)) {
            addTag(normalizedTag);
        }
        
        tagToNotes.get(normalizedTag).add(noteId);
        tagCount.put(normalizedTag, tagCount.get(normalizedTag) + 1);
    }
    
    /**
     * Detach tag from note - O(1)
     */
    public void detachTagFromNote(String tag, String noteId) {
        String normalizedTag = normalizeTag(tag);
        
        if (hasTag(normalizedTag)) {
            tagToNotes.get(normalizedTag).remove(noteId);
            int count = tagCount.get(normalizedTag);
            tagCount.put(normalizedTag, Math.max(0, count - 1));
        }
    }
    
    /**
     * Get all tags
     */
    public Set<String> getAllTags() {
        return new HashSet<>(allTags);
    }
    
    /**
     * Get tags sorted by usage count
     */
    public List<Map<String, Object>> getTagsSortedByUsage() {
        List<Map<String, Object>> tagList = new ArrayList<>();
        
        for (String tag : allTags) {
            Map<String, Object> tagInfo = new HashMap<>();
            tagInfo.put("name", tag);
            tagInfo.put("count", tagCount.get(tag));
            tagInfo.put("color", tagColors.get(tag));
            tagList.add(tagInfo);
        }
        
        // Sort by count descending
        tagList.sort((a, b) -> 
            Integer.compare((Integer) b.get("count"), (Integer) a.get("count")));
        
        return tagList;
    }
    
    /**
     * Get note IDs for a specific tag
     */
    public Set<String> getNotesForTag(String tag) {
        String normalizedTag = normalizeTag(tag);
        return tagToNotes.getOrDefault(normalizedTag, new HashSet<>());
    }
    
    /**
     * Get usage count for a tag
     */
    public int getTagCount(String tag) {
        String normalizedTag = normalizeTag(tag);
        return tagCount.getOrDefault(normalizedTag, 0);
    }
    
    /**
     * Get color for a tag
     */
    public String getTagColor(String tag) {
        String normalizedTag = normalizeTag(tag);
        return tagColors.getOrDefault(normalizedTag, "#757575");
    }
    
    /**
     * Update tag color
     */
    public void setTagColor(String tag, String color) {
        String normalizedTag = normalizeTag(tag);
        if (hasTag(normalizedTag)) {
            tagColors.put(normalizedTag, color);
        }
    }
    
    /**
     * Get total number of unique tags
     */
    public int getTotalTags() {
        return allTags.size();
    }
    
    /**
     * Get most used tags (top N)
     */
    public List<String> getTopTags(int limit) {
        return getTagsSortedByUsage().stream()
            .limit(limit)
            .map(m -> (String) m.get("name"))
            .collect(java.util.stream.Collectors.toList());
    }
    
    /**
     * Clear all tags
     */
    public void clear() {
        allTags.clear();
        tagCount.clear();
        tagToNotes.clear();
        tagColors.clear();
        initializeDefaultTags();
    }
    
    /**
     * Normalize tag (lowercase, trim, remove special chars)
     */
    private String normalizeTag(String tag) {
        return tag.trim().toLowerCase().replaceAll("[^a-z0-9]", "");
    }
    
    /**
     * Get random color for new tags
     */
    private String getRandomColor() {
        String[] colors = {
            "#FF5252", "#E91E63", "#9C27B0", "#673AB7",
            "#3F51B5", "#2196F3", "#03A9F4", "#00BCD4",
            "#009688", "#4CAF50", "#8BC34A", "#CDDC39",
            "#FFEB3B", "#FFC107", "#FF9800", "#FF5722"
        };
        Random random = new Random();
        return colors[random.nextInt(colors.length)];
    }
    
    @Override
    public String toString() {
        return String.format("TagsHashSet[%d unique tags, %d total usages]", 
            allTags.size(), 
            tagCount.values().stream().mapToInt(Integer::intValue).sum());
    }
}


