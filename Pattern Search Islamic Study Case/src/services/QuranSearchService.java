package services;

import algorithms.BoyerMooreAlgorithm;
import algorithms.KMPAlgorithm;
import algorithms.RabinKarpAlgorithm;
import models.Ayah;
import models.Surah;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service untuk melakukan pencarian dalam teks Al-Quran
 * Menggunakan berbagai algoritma pattern matching
 */
public class QuranSearchService {
    
    private List<Surah> quranData;
    
    public QuranSearchService(List<Surah> quranData) {
        this.quranData = quranData;
    }
    
    /**
     * Get the Quran data (for subclass access)
     */
    protected List<Surah> getQuranData() {
        return quranData;
    }
    
    /**
     * Mencari ayat menggunakan algoritma KMP
     */
    public SearchResult searchWithKMP(String keyword) {
        long startTime = System.nanoTime();
        List<Ayah> results = new ArrayList<>();
        int totalOccurrences = 0;
        
        String lowerKeyword = keyword.toLowerCase();
        
        for (Surah surah : quranData) {
            for (Ayah ayah : surah.getAyahs()) {
                String text = (ayah.getTransliteration() + " " + ayah.getTranslation()).toLowerCase();
                List<Integer> positions = KMPAlgorithm.search(text, lowerKeyword);
                
                if (!positions.isEmpty()) {
                    results.add(ayah);
                    totalOccurrences += positions.size();
                }
            }
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0; // Convert to milliseconds
        
        return new SearchResult("KMP", keyword, results, totalOccurrences, executionTime);
    }
    
    /**
     * Mencari ayat menggunakan algoritma Rabin-Karp
     */
    public SearchResult searchWithRabinKarp(String keyword) {
        long startTime = System.nanoTime();
        List<Ayah> results = new ArrayList<>();
        int totalOccurrences = 0;
        
        String lowerKeyword = keyword.toLowerCase();
        
        for (Surah surah : quranData) {
            for (Ayah ayah : surah.getAyahs()) {
                String text = (ayah.getTransliteration() + " " + ayah.getTranslation()).toLowerCase();
                List<Integer> positions = RabinKarpAlgorithm.search(text, lowerKeyword);
                
                if (!positions.isEmpty()) {
                    results.add(ayah);
                    totalOccurrences += positions.size();
                }
            }
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        return new SearchResult("Rabin-Karp", keyword, results, totalOccurrences, executionTime);
    }
    
    /**
     * Mencari ayat menggunakan algoritma Boyer-Moore
     */
    public SearchResult searchWithBoyerMoore(String keyword) {
        long startTime = System.nanoTime();
        List<Ayah> results = new ArrayList<>();
        int totalOccurrences = 0;
        
        String lowerKeyword = keyword.toLowerCase();
        
        for (Surah surah : quranData) {
            for (Ayah ayah : surah.getAyahs()) {
                String text = (ayah.getTransliteration() + " " + ayah.getTranslation()).toLowerCase();
                List<Integer> positions = BoyerMooreAlgorithm.search(text, lowerKeyword);
                
                if (!positions.isEmpty()) {
                    results.add(ayah);
                    totalOccurrences += positions.size();
                }
            }
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        return new SearchResult("Boyer-Moore", keyword, results, totalOccurrences, executionTime);
    }
    
    /**
     * Membandingkan performa semua algoritma
     */
    public List<SearchResult> compareAlgorithms(String keyword) {
        List<SearchResult> results = new ArrayList<>();
        results.add(searchWithKMP(keyword));
        results.add(searchWithRabinKarp(keyword));
        results.add(searchWithBoyerMoore(keyword));
        return results;
    }
    
    /**
     * Mencari multiple keywords (tema) menggunakan Rabin-Karp
     */
    public ThemeSearchResult searchTheme(String themeName, String[] keywords) {
        long startTime = System.nanoTime();
        Map<String, List<Ayah>> keywordResults = new HashMap<>();
        List<Ayah> allResults = new ArrayList<>();
        
        for (String keyword : keywords) {
            List<Ayah> results = new ArrayList<>();
            String lowerKeyword = keyword.toLowerCase();
            
            for (Surah surah : quranData) {
                for (Ayah ayah : surah.getAyahs()) {
                    String text = (ayah.getTransliteration() + " " + ayah.getTranslation()).toLowerCase();
                    
                    if (RabinKarpAlgorithm.contains(text, lowerKeyword)) {
                        results.add(ayah);
                        if (!allResults.contains(ayah)) {
                            allResults.add(ayah);
                        }
                    }
                }
            }
            
            keywordResults.put(keyword, results);
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        return new ThemeSearchResult(themeName, keywords, keywordResults, allResults, executionTime);
    }
    
    /**
     * Mendapatkan word frequency analysis
     */
    public Map<String, Integer> getWordFrequency(String[] words) {
        Map<String, Integer> frequency = new HashMap<>();
        
        for (String word : words) {
            int count = 0;
            String lowerWord = word.toLowerCase();
            
            for (Surah surah : quranData) {
                for (Ayah ayah : surah.getAyahs()) {
                    String text = (ayah.getTransliteration() + " " + ayah.getTranslation()).toLowerCase();
                    count += KMPAlgorithm.count(text, lowerWord);
                }
            }
            
            frequency.put(word, count);
        }
        
        return frequency;
    }
    
    /**
     * Inner class untuk menyimpan hasil pencarian
     */
    public static class SearchResult {
        public String algorithmName;
        public String keyword;
        public List<Ayah> matchedAyahs;
        public int totalOccurrences;
        public double executionTimeMs;
        
        public SearchResult(String algorithmName, String keyword, List<Ayah> matchedAyahs, 
                          int totalOccurrences, double executionTimeMs) {
            this.algorithmName = algorithmName;
            this.keyword = keyword;
            this.matchedAyahs = matchedAyahs;
            this.totalOccurrences = totalOccurrences;
            this.executionTimeMs = executionTimeMs;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════════╗");
            System.out.println("║ Algoritma: " + algorithmName);
            System.out.println("║ Keyword: \"" + keyword + "\"");
            System.out.println("║ Ayat ditemukan: " + matchedAyahs.size());
            System.out.println("║ Total kemunculan: " + totalOccurrences);
            System.out.println(String.format("║ Waktu eksekusi: %.4f ms", executionTimeMs));
            System.out.println("╚════════════════════════════════════════════════════════════╝");
        }
        
        public void printDetails() {
            printSummary();
            System.out.println("\n📖 Ayat-ayat yang ditemukan:\n");
            for (Ayah ayah : matchedAyahs) {
                System.out.println("─────────────────────────────────────────────────────────────");
                System.out.println(ayah);
                System.out.println();
            }
        }
    }
    
    /**
     * Inner class untuk hasil pencarian tema
     */
    public static class ThemeSearchResult {
        public String themeName;
        public String[] keywords;
        public Map<String, List<Ayah>> keywordResults;
        public List<Ayah> allMatchedAyahs;
        public double executionTimeMs;
        
        public ThemeSearchResult(String themeName, String[] keywords, 
                                Map<String, List<Ayah>> keywordResults,
                                List<Ayah> allMatchedAyahs, double executionTimeMs) {
            this.themeName = themeName;
            this.keywords = keywords;
            this.keywordResults = keywordResults;
            this.allMatchedAyahs = allMatchedAyahs;
            this.executionTimeMs = executionTimeMs;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════════╗");
            System.out.println("║ Pencarian Tema: " + themeName);
            System.out.println("║ Keywords: " + String.join(", ", keywords));
            System.out.println("║ Total ayat ditemukan: " + allMatchedAyahs.size());
            System.out.println(String.format("║ Waktu eksekusi: %.4f ms", executionTimeMs));
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            
            System.out.println("\n📊 Detail per keyword:");
            for (String keyword : keywords) {
                List<Ayah> ayahs = keywordResults.get(keyword);
                System.out.println(String.format("  - %s: %d ayat", keyword, ayahs.size()));
            }
        }
    }
}

