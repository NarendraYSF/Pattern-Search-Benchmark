package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

/**
 * Implementasi HashSet untuk unique themes dan keywords
 * Use case: Fast membership testing, unique collection
 */
public class ThemeHashSet {
    private HashSet<String> themes;
    private HashSet<String> keywords;

    public ThemeHashSet() {
        this.themes = new HashSet<>();
        this.keywords = new HashSet<>();
    }

    /**
     * Add theme (O(1) average)
     */
    public void addTheme(String theme) {
        themes.add(theme);
    }

    /**
     * Add keyword (O(1) average)
     */
    public void addKeyword(String keyword) {
        keywords.add(keyword);
    }

    /**
     * Extract semua themes dari ayat
     */
    public void extractFromAyat(Ayat ayat) {
        themes.addAll(ayat.getThemes());
        keywords.addAll(ayat.getKeywords());
    }

    /**
     * Check apakah theme exists (O(1) average)
     */
    public boolean hasTheme(String theme) {
        return themes.contains(theme);
    }

    /**
     * Check apakah keyword exists (O(1) average)
     */
    public boolean hasKeyword(String keyword) {
        return keywords.contains(keyword);
    }

    /**
     * Get intersection (common themes) dengan HashSet lain
     */
    public Set<String> getCommonThemes(ThemeHashSet other) {
        Set<String> common = new HashSet<>(this.themes);
        common.retainAll(other.themes);
        return common;
    }

    /**
     * Get union (all unique themes) dengan HashSet lain
     */
    public Set<String> getAllUniqueThemes(ThemeHashSet other) {
        Set<String> all = new HashSet<>(this.themes);
        all.addAll(other.themes);
        return all;
    }

    /**
     * Get difference (themes yang ada di this tapi tidak di other)
     */
    public Set<String> getUniqTheOnly(ThemeHashSet other) {
        Set<String> diff = new HashSet<>(this.themes);
        diff.removeAll(other.themes);
        return diff;
    }

    public Set<String> getAllThemes() {
        return new HashSet<>(themes);
    }

    public Set<String> getAllKeywords() {
        return new HashSet<>(keywords);
    }

    public int getThemeCount() {
        return themes.size();
    }

    public int getKeywordCount() {
        return keywords.size();
    }

    @Override
    public String toString() {
        return String.format("Themes: %d unique, Keywords: %d unique",
                getThemeCount(), getKeywordCount());
    }
}
