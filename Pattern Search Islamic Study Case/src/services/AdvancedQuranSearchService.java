package services;

import algorithms.*;
import analytics.*;
import models.*;
import java.util.*;
import java.io.*;

/**
 * Advanced Quran search service with sophisticated analytics
 */
public class AdvancedQuranSearchService extends QuranSearchService {
    
    private AhoCorasickAlgorithm ahoCorasick;
    private SuffixArrayAlgorithm suffixArray;
    private String combinedText;
    
    public AdvancedQuranSearchService(List<Surah> quranData) {
        super(quranData);
        initializeAdvancedStructures();
    }
    
    private void initializeAdvancedStructures() {
        // Build combined text for suffix array
        StringBuilder sb = new StringBuilder();
        for (Surah surah : super.getQuranData()) {
            for (Ayat ayah : surah.getAyats()) {
                sb.append(ayah.getTextTranslation()).append(" ");
            }
        }
        combinedText = sb.toString();
    }
    
    /**
     * Multi-pattern search using Aho-Corasick
     */
    public MultiPatternSearchResult searchMultiplePatterns(String[] patterns) {
        long startTime = System.nanoTime();
        
        ahoCorasick = new AhoCorasickAlgorithm();
        ahoCorasick.buildTrie(patterns);
        
        Map<String, List<Ayat>> patternMatches = new HashMap<>();
        Map<String, Integer> patternCounts = new HashMap<>();
        
        for (String pattern : patterns) {
            patternMatches.put(pattern, new ArrayList<>());
            patternCounts.put(pattern, 0);
        }
        
        for (Surah surah : super.getQuranData()) {
            for (Ayat ayah : surah.getAyats()) {
                String text = ayah.getTextTranslation();
                List<AhoCorasickAlgorithm.PatternMatch> matches = ahoCorasick.search(text);
                
                for (AhoCorasickAlgorithm.PatternMatch match : matches) {
                    String pattern = match.pattern.toLowerCase();
                    if (patternMatches.containsKey(pattern)) {
                        patternMatches.get(pattern).add(ayah);
                        patternCounts.put(pattern, patternCounts.get(pattern) + 1);
                    }
                }
            }
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        return new MultiPatternSearchResult(patterns, patternMatches, patternCounts, executionTime);
    }
    
    /**
     * Phrase search with exact ordering
     */
    public PhraseSearchResult searchPhrase(String phrase) {
        long startTime = System.nanoTime();
        
        List<Ayat> matches = new ArrayList<>();
        String phraseLower = phrase.toLowerCase();
        
        for (Surah surah : super.getQuranData()) {
            for (Ayat ayah : surah.getAyats()) {
                if (ayah.getTextTranslation().toLowerCase().contains(phraseLower)) {
                    matches.add(ayah);
                }
            }
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        return new PhraseSearchResult(phrase, matches, executionTime);
    }
    
    /**
     * Proximity search - find words within N words of each other
     */
    public ProximitySearchResult searchProximity(String word1, String word2, int maxDistance) {
        List<ProximityMatch> matches = new ArrayList<>();
        
        for (Surah surah : super.getQuranData()) {
            for (Ayat ayah : surah.getAyats()) {
                String text = ayah.getTextTranslation().toLowerCase();
                String[] words = text.split("\\s+");
                
                for (int i = 0; i < words.length; i++) {
                    if (words[i].contains(word1.toLowerCase())) {
                        for (int j = Math.max(0, i - maxDistance); 
                             j < Math.min(words.length, i + maxDistance + 1); j++) {
                            if (j != i && words[j].contains(word2.toLowerCase())) {
                                int distance = Math.abs(i - j);
                                matches.add(new ProximityMatch(ayah, word1, word2, distance));
                                break;
                            }
                        }
                    }
                }
            }
        }
        
        return new ProximitySearchResult(word1, word2, maxDistance, matches);
    }
    
    /**
     * Advanced text analytics
     */
    public AnalyticsReport generateAnalyticsReport(String targetWord) {
        List<Ayat> allAyats = new ArrayList<>();
        for (Surah surah : super.getQuranData()) {
            allAyats.addAll(surah.getAyats());
        }
        
        AnalyticsReport report = new AnalyticsReport(targetWord);
        
        // TF-IDF scores
        report.tfidfScores = TextAnalyzer.calculateTFIDF(allAyats, targetWord);
        
        // Co-occurrence analysis
        report.coOccurrence = TextAnalyzer.analyzeCoOccurrence(
            allAyats, new String[]{targetWord}, 5);
        
        // Statistical analysis
        report.lengthStats = TextAnalyzer.calculateLengthStatistics(allAyats);
        report.lexicalDiversity = TextAnalyzer.calculateLexicalDiversity(allAyats);
        
        return report;
    }
    
    /**
     * Generate N-gram analysis
     */
    public NGramReport generateNGramReport(int n, int topK) {
        List<Ayat> allAyats = new ArrayList<>();
        for (Surah surah : super.getQuranData()) {
            allAyats.addAll(surah.getAyats());
        }
        
        Map<String, Integer> ngrams = TextAnalyzer.generateNGrams(allAyats, n);
        List<Map.Entry<String, Integer>> topNGrams = TextAnalyzer.getTopNGrams(ngrams, topK);
        
        return new NGramReport(n, topNGrams);
    }
    
    /**
     * Export search results to file
     */
    public void exportResults(String filename, List<Ayat> ayahs) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("=".repeat(80));
            writer.println("QURAN SEARCH RESULTS EXPORT");
            writer.println("Generated: " + new Date());
            writer.println("=".repeat(80));
            writer.println();
            
            for (int i = 0; i < ayahs.size(); i++) {
                Ayat ayah = ayahs.get(i);
                writer.println("Result #" + (i + 1));
                writer.println("-".repeat(80));
                writer.println("Surah: " + ayah.getSurahName() + " (" + ayah.getSurahNumber() + ")");
                writer.println("Ayat: " + ayah.getAyatNumber());
                writer.println();
                writer.println("Arabic: " + ayah.getTextArabic());
                writer.println("Translation: " + ayah.getTextTranslation());
                writer.println();
            }
            
            writer.println("=".repeat(80));
            writer.println("Total Results: " + ayahs.size());
            writer.println("=".repeat(80));
        }
    }
    
    // Inner classes for results
    
    public static class MultiPatternSearchResult {
        public String[] patterns;
        public Map<String, List<Ayat>> patternMatches;
        public Map<String, Integer> patternCounts;
        public double executionTimeMs;
        
        public MultiPatternSearchResult(String[] patterns, Map<String, List<Ayat>> patternMatches,
                                       Map<String, Integer> patternCounts, double executionTimeMs) {
            this.patterns = patterns;
            this.patternMatches = patternMatches;
            this.patternCounts = patternCounts;
            this.executionTimeMs = executionTimeMs;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║         MULTI-PATTERN SEARCH (Aho-Corasick)           ║");
            System.out.println("╚════════════════════════════════════════════════════════╝\n");
            
            System.out.println("⏱️  Execution Time: " + String.format("%.4f ms", executionTimeMs));
            System.out.println("🔍 Patterns Searched: " + patterns.length);
            System.out.println();
            
            System.out.println("📊 Results per Pattern:");
            System.out.println("─".repeat(60));
            
            for (String pattern : patterns) {
                int count = patternCounts.get(pattern);
                System.out.printf("   %-20s : %d matches%n", pattern, count);
            }
        }
    }
    
    public static class PhraseSearchResult {
        public String phrase;
        public List<Ayat> matches;
        public double executionTimeMs;
        
        public PhraseSearchResult(String phrase, List<Ayat> matches, double executionTimeMs) {
            this.phrase = phrase;
            this.matches = matches;
            this.executionTimeMs = executionTimeMs;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║              PHRASE SEARCH RESULTS                     ║");
            System.out.println("╚════════════════════════════════════════════════════════╝\n");
            
            System.out.println("🔍 Phrase: \"" + phrase + "\"");
            System.out.println("✅ Matches Found: " + matches.size());
            System.out.println("⏱️  Execution Time: " + String.format("%.4f ms", executionTimeMs));
        }
    }
    
    public static class ProximityMatch {
        public Ayat ayah;
        public String word1;
        public String word2;
        public int distance;
        
        public ProximityMatch(Ayat ayah, String word1, String word2, int distance) {
            this.ayah = ayah;
            this.word1 = word1;
            this.word2 = word2;
            this.distance = distance;
        }
    }
    
    public static class ProximitySearchResult {
        public String word1;
        public String word2;
        public int maxDistance;
        public List<ProximityMatch> matches;
        
        public ProximitySearchResult(String word1, String word2, int maxDistance, List<ProximityMatch> matches) {
            this.word1 = word1;
            this.word2 = word2;
            this.maxDistance = maxDistance;
            this.matches = matches;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║           PROXIMITY SEARCH RESULTS                     ║");
            System.out.println("╚════════════════════════════════════════════════════════╝\n");
            
            System.out.println("🔍 Words: \"" + word1 + "\" and \"" + word2 + "\"");
            System.out.println("📏 Max Distance: " + maxDistance + " words");
            System.out.println("✅ Matches Found: " + matches.size());
        }
    }
    
    public static class AnalyticsReport {
        public String targetWord;
        public Map<String, Double> tfidfScores;
        public Map<String, Map<String, Integer>> coOccurrence;
        public Map<String, Double> lengthStats;
        public double lexicalDiversity;
        
        public AnalyticsReport(String targetWord) {
            this.targetWord = targetWord;
        }
        
        public void printDetailed() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║           ADVANCED ANALYTICS REPORT                    ║");
            System.out.println("╚════════════════════════════════════════════════════════╝\n");
            
            System.out.println("📊 Target Word: " + targetWord);
            System.out.println();
            
            System.out.println("🎯 TF-IDF Scores (Top 10):");
            System.out.println("─".repeat(60));
            tfidfScores.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .limit(10)
                    .forEach(e -> System.out.printf("   %-25s : %.6f%n", e.getKey(), e.getValue()));
            
            System.out.println("\n📈 Text Statistics:");
            System.out.println("─".repeat(60));
            System.out.printf("   Lexical Diversity: %.4f%n", lexicalDiversity);
            System.out.printf("   Avg Ayat Length: %.2f words%n", lengthStats.get("mean"));
            System.out.printf("   Std Deviation: %.2f%n", lengthStats.get("stdDev"));
        }
    }
    
    public static class NGramReport {
        public int n;
        public List<Map.Entry<String, Integer>> topNGrams;
        
        public NGramReport(int n, List<Map.Entry<String, Integer>> topNGrams) {
            this.n = n;
            this.topNGrams = topNGrams;
        }
        
        public void printSummary() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║              " + n + "-GRAM ANALYSIS                          ║");
            System.out.println("╚════════════════════════════════════════════════════════╝\n");
            
            System.out.println("📊 Top " + topNGrams.size() + " most frequent " + n + "-grams:");
            System.out.println("─".repeat(70));
            
            for (int i = 0; i < topNGrams.size(); i++) {
                Map.Entry<String, Integer> entry = topNGrams.get(i);
                System.out.printf("%2d. %-50s : %d%n", (i + 1), entry.getKey(), entry.getValue());
            }
        }
    }
    
    protected List<Surah> getQuranData() {
        return super.getQuranData();
    }
}

