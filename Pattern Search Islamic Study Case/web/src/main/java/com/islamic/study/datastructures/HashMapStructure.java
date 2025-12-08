package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.*;

/**
 * Demonstrasi struktur data HASHMAP dalam konteks Al-Quran
 * Digunakan untuk:
 * - Index ayat by reference untuk O(1) lookup
 * - Grouping by Juz, Surah, Theme
 * - Frequency analysis
 */
public class HashMapStructure {

    private Map<String, Ayat> ayatIndex;           // Key: "1:1", Value: Ayat
    private Map<Integer, List<Ayat>> juzIndex;      // Key: Juz number, Value: List of Ayat
    private Map<String, List<Ayat>> themeIndex;     // Key: Theme, Value: List of Ayat
    private Map<String, Integer> wordFrequency;     // Key: Word, Value: Frequency
    private Map<String, Integer> themeFrequency;    // Key: Theme, Value: Count

    public HashMapStructure() {
        this.ayatIndex = new HashMap<>();
        this.juzIndex = new HashMap<>();
        this.themeIndex = new HashMap<>();
        this.wordFrequency = new HashMap<>();
        this.themeFrequency = new HashMap<>();
    }

    /**
     * Index ayat by reference
     * Time Complexity: O(1)
     */
    public void indexAyat(Ayat ayat) {
        String reference = ayat.getReference();
        ayatIndex.put(reference, ayat);

        // Index by Juz
        int juz = ayat.getJuzNumber();
        juzIndex.computeIfAbsent(juz, k -> new ArrayList<>()).add(ayat);

        // Index by themes
        for (String theme : ayat.getThemes()) {
            themeIndex.computeIfAbsent(theme, k -> new ArrayList<>()).add(ayat);
            themeFrequency.put(theme, themeFrequency.getOrDefault(theme, 0) + 1);
        }

        // Word frequency analysis
        String[] words = ayat.getTransliteration().toLowerCase().split("\\s+");
        for (String word : words) {
            wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
        }
    }

    /**
     * Get ayat by reference
     * Time Complexity: O(1)
     */
    public Ayat getByReference(String reference) {
        return ayatIndex.get(reference);
    }

    /**
     * Get all ayats in a Juz
     * Time Complexity: O(1)
     */
    public List<Ayat> getByJuz(int juzNumber) {
        return juzIndex.getOrDefault(juzNumber, new ArrayList<>());
    }

    /**
     * Get all ayats with a theme
     * Time Complexity: O(1)
     */
    public List<Ayat> getByTheme(String theme) {
        return themeIndex.getOrDefault(theme, new ArrayList<>());
    }

    /**
     * Get word frequency
     * Time Complexity: O(1)
     */
    public int getWordFrequency(String word) {
        return wordFrequency.getOrDefault(word.toLowerCase(), 0);
    }

    /**
     * Get theme frequency
     * Time Complexity: O(1)
     */
    public int getThemeFrequency(String theme) {
        return themeFrequency.getOrDefault(theme, 0);
    }

    /**
     * Get top N most frequent words
     */
    public List<Map.Entry<String, Integer>> getTopWords(int n) {
        return wordFrequency.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(n)
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    /**
     * Get top N most frequent themes
     */
    public List<Map.Entry<String, Integer>> getTopThemes(int n) {
        return themeFrequency.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(n)
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    /**
     * Search ayats containing multiple keywords (AND operation)
     * Uses hash map for efficient lookup
     */
    public List<Ayat> searchWithMultipleKeywords(List<String> keywords) {
        if (keywords.isEmpty()) {
            return new ArrayList<>();
        }

        // Get ayats with first keyword
        Set<Ayat> result = new HashSet<>();
        String firstKeyword = keywords.get(0);
        
        for (Ayat ayat : ayatIndex.values()) {
            boolean hasAllKeywords = true;
            for (String keyword : keywords) {
                if (ayat.getKeywords().stream()
                    .noneMatch(k -> k.toLowerCase().contains(keyword.toLowerCase()))) {
                    hasAllKeywords = false;
                    break;
                }
            }
            if (hasAllKeywords) {
                result.add(ayat);
            }
        }

        return new ArrayList<>(result);
    }

    /**
     * Group ayats by Surah
     */
    public Map<Integer, List<Ayat>> groupBySurah() {
        Map<Integer, List<Ayat>> grouped = new HashMap<>();
        
        for (Ayat ayat : ayatIndex.values()) {
            int surahNumber = ayat.getSurahNumber();
            grouped.computeIfAbsent(surahNumber, k -> new ArrayList<>()).add(ayat);
        }
        
        return grouped;
    }

    /**
     * Get all unique themes
     */
    public Set<String> getAllThemes() {
        return themeIndex.keySet();
    }

    /**
     * Get all Juz numbers
     */
    public Set<Integer> getAllJuzNumbers() {
        return juzIndex.keySet();
    }

    /**
     * Check if ayat exists
     * Time Complexity: O(1)
     */
    public boolean contains(String reference) {
        return ayatIndex.containsKey(reference);
    }

    // Utility methods
    public int getTotalAyats() {
        return ayatIndex.size();
    }

    public int getTotalJuz() {
        return juzIndex.size();
    }

    public int getTotalThemes() {
        return themeIndex.size();
    }

    public int getTotalUniqueWords() {
        return wordFrequency.size();
    }

    public void clear() {
        ayatIndex.clear();
        juzIndex.clear();
        themeIndex.clear();
        wordFrequency.clear();
        themeFrequency.clear();
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "HashMap Structure Analysis:\n" +
            "- Total Ayats Indexed: %d\n" +
            "- Total Juz: %d\n" +
            "- Total Themes: %d\n" +
            "- Total Unique Words: %d\n" +
            "- Avg Ayats per Juz: %.2f\n" +
            "- Avg Ayats per Theme: %.2f\n" +
            "- Insert: O(1) average\n" +
            "- Lookup: O(1) average\n" +
            "- Delete: O(1) average\n" +
            "- Use Case: Fast lookup, Indexing, Grouping, Frequency analysis",
            getTotalAyats(),
            getTotalJuz(),
            getTotalThemes(),
            getTotalUniqueWords(),
            getTotalAyats() * 1.0 / Math.max(1, getTotalJuz()),
            getTotalAyats() * 1.0 / Math.max(1, getTotalThemes())
        );
    }

    /**
     * Get load factor (for hash table performance analysis)
     */
    public double getLoadFactor() {
        return ayatIndex.size() * 1.0 / 16; // Default initial capacity
    }
}
