package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.*;

/**
 * HashSet implementation for managing favorite ayats
 * Use case: O(1) add/remove/contains for bookmarking favorite verses
 */
public class FavoritesSet {
    private Set<String> favoriteReferences; // Store references (e.g., "1:1")
    private Map<String, Ayat> favoriteAyats; // Quick access to full ayat data
    
    public FavoritesSet() {
        this.favoriteReferences = new HashSet<>();
        this.favoriteAyats = new HashMap<>();
    }

    /**
     * Add ayat to favorites - O(1)
     */
    public boolean addFavorite(Ayat ayat) {
        String ref = ayat.getReference();
        boolean added = favoriteReferences.add(ref);
        
        if (added) {
            favoriteAyats.put(ref, ayat);
        }
        
        return added;
    }

    /**
     * Remove ayat from favorites - O(1)
     */
    public boolean removeFavorite(String reference) {
        boolean removed = favoriteReferences.remove(reference);
        
        if (removed) {
            favoriteAyats.remove(reference);
        }
        
        return removed;
    }

    /**
     * Check if ayat is favorited - O(1)
     */
    public boolean isFavorite(String reference) {
        return favoriteReferences.contains(reference);
    }

    /**
     * Get all favorite ayats
     */
    public List<Ayat> getAllFavorites() {
        return new ArrayList<>(favoriteAyats.values());
    }

    /**
     * Get favorite count
     */
    public int size() {
        return favoriteReferences.size();
    }

    /**
     * Clear all favorites
     */
    public void clear() {
        favoriteReferences.clear();
        favoriteAyats.clear();
    }

    /**
     * Get favorites by surah
     */
    public List<Ayat> getFavoritesBySurah(int surahNumber) {
        List<Ayat> result = new ArrayList<>();
        
        for (Ayat ayat : favoriteAyats.values()) {
            if (ayat.getSurahNumber() == surahNumber) {
                result.add(ayat);
            }
        }
        
        return result;
    }

    /**
     * Export favorites as references
     */
    public String[] exportReferences() {
        return favoriteReferences.toArray(new String[0]);
    }

    /**
     * Import favorites from references
     */
    public void importReferences(String[] references) {
        favoriteReferences.addAll(Arrays.asList(references));
    }

    @Override
    public String toString() {
        return String.format("Favorites: %d ayats", size());
    }
}


