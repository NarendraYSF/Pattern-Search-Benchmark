package analytics;

import models.Ayat;
import models.Surah;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Advanced text analytics for Quran text
 * Includes TF-IDF, N-grams, and statistical analysis
 */
public class TextAnalyzer {
    
    /**
     * Calculate TF-IDF scores for words across documents (ayahs)
     */
    public static Map<String, Double> calculateTFIDF(List<Ayat> ayahs, String targetWord) {
        Map<String, Double> tfidfScores = new HashMap<>();
        targetWord = targetWord.toLowerCase();
        
        // Calculate IDF
        int totalDocs = ayahs.size();
        int docsWithWord = 0;
        
        for (Ayat ayah : ayahs) {
            if (ayah.getTextArabic().toLowerCase().contains(targetWord) ||
                ayah.getTextTranslation().toLowerCase().contains(targetWord)) {
                docsWithWord++;
            }
        }
        
        double idf = Math.log((double) totalDocs / (docsWithWord + 1));
        
        // Calculate TF-IDF for each ayah
        for (Ayat ayah : ayahs) {
            String text = (ayah.getTextArabic() + " " + ayah.getTextTranslation()).toLowerCase();
            int wordCount = countOccurrences(text, targetWord);
            String[] words = text.split("\\s+");
            double tf = (double) wordCount / words.length;
            double tfidf = tf * idf;
            
            if (tfidf > 0) {
                String key = ayah.getSurahName() + ":" + ayah.getAyatNumber();
                tfidfScores.put(key, tfidf);
            }
        }
        
        return tfidfScores;
    }
    
    /**
     * Generate N-grams from text
     */
    public static Map<String, Integer> generateNGrams(List<Ayat> ayahs, int n) {
        Map<String, Integer> ngramCounts = new HashMap<>();
        
        for (Ayat ayah : ayahs) {
            String text = ayah.getTextTranslation().toLowerCase();
            String[] words = text.split("\\s+");
            
            for (int i = 0; i <= words.length - n; i++) {
                StringBuilder ngram = new StringBuilder();
                for (int j = 0; j < n; j++) {
                    if (j > 0) ngram.append(" ");
                    ngram.append(words[i + j]);
                }
                String ngramStr = ngram.toString();
                ngramCounts.put(ngramStr, ngramCounts.getOrDefault(ngramStr, 0) + 1);
            }
        }
        
        return ngramCounts;
    }
    
    /**
     * Find most common N-grams
     */
    public static List<Map.Entry<String, Integer>> getTopNGrams(Map<String, Integer> ngrams, int topK) {
        return ngrams.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(topK)
                .collect(Collectors.toList());
    }
    
    /**
     * Analyze word co-occurrence within a window
     */
    public static Map<String, Map<String, Integer>> analyzeCoOccurrence(
            List<Ayat> ayahs, String[] targetWords, int windowSize) {
        
        Map<String, Map<String, Integer>> coOccurrence = new HashMap<>();
        
        for (String word : targetWords) {
            coOccurrence.put(word.toLowerCase(), new HashMap<>());
        }
        
        for (Ayat ayah : ayahs) {
            String text = ayah.getTextTranslation().toLowerCase();
            String[] words = text.split("\\s+");
            
            for (int i = 0; i < words.length; i++) {
                String currentWord = words[i].replaceAll("[^a-z]", "");
                
                if (Arrays.asList(targetWords).contains(currentWord)) {
                    // Look at surrounding words within window
                    int start = Math.max(0, i - windowSize);
                    int end = Math.min(words.length, i + windowSize + 1);
                    
                    for (int j = start; j < end; j++) {
                        if (i != j) {
                            String contextWord = words[j].replaceAll("[^a-z]", "");
                            if (!contextWord.isEmpty() && contextWord.length() > 2) {
                                Map<String, Integer> contextMap = coOccurrence.get(currentWord);
                                contextMap.put(contextWord, contextMap.getOrDefault(contextWord, 0) + 1);
                            }
                        }
                    }
                }
            }
        }
        
        return coOccurrence;
    }
    
    /**
     * Calculate lexical diversity (Type-Token Ratio)
     */
    public static double calculateLexicalDiversity(List<Ayat> ayahs) {
        Set<String> uniqueWords = new HashSet<>();
        int totalWords = 0;
        
        for (Ayat ayah : ayahs) {
            String text = ayah.getTextTranslation().toLowerCase();
            String[] words = text.split("\\s+");
            totalWords += words.length;
            
            for (String word : words) {
                String cleanWord = word.replaceAll("[^a-z]", "");
                if (!cleanWord.isEmpty()) {
                    uniqueWords.add(cleanWord);
                }
            }
        }
        
        return totalWords > 0 ? (double) uniqueWords.size() / totalWords : 0.0;
    }
    
    /**
     * Calculate average ayah length statistics
     */
    public static Map<String, Double> calculateLengthStatistics(List<Ayat> ayahs) {
        Map<String, Double> stats = new HashMap<>();
        
        int[] lengths = ayahs.stream()
                .mapToInt(a -> a.getTextTranslation().split("\\s+").length)
                .toArray();
        
        double mean = Arrays.stream(lengths).average().orElse(0.0);
        double variance = Arrays.stream(lengths)
                .mapToDouble(len -> Math.pow(len - mean, 2))
                .average().orElse(0.0);
        double stdDev = Math.sqrt(variance);
        
        stats.put("mean", mean);
        stats.put("variance", variance);
        stats.put("stdDev", stdDev);
        stats.put("min", (double) Arrays.stream(lengths).min().orElse(0));
        stats.put("max", (double) Arrays.stream(lengths).max().orElse(0));
        
        return stats;
    }
    
    /**
     * Find similar ayahs using Jaccard similarity
     */
    public static List<SimilarityResult> findSimilarAyats(Ayat target, List<Ayat> candidates, double threshold) {
        List<SimilarityResult> results = new ArrayList<>();
        Set<String> targetWords = getWordSet(target.getTextTranslation());
        
        for (Ayat candidate : candidates) {
            if (candidate.equals(target)) continue;
            
            Set<String> candidateWords = getWordSet(candidate.getTextTranslation());
            double similarity = calculateJaccardSimilarity(targetWords, candidateWords);
            
            if (similarity >= threshold) {
                results.add(new SimilarityResult(candidate, similarity));
            }
        }
        
        results.sort((a, b) -> Double.compare(b.similarity, a.similarity));
        return results;
    }
    
    private static Set<String> getWordSet(String text) {
        return Arrays.stream(text.toLowerCase().split("\\s+"))
                .map(w -> w.replaceAll("[^a-z]", ""))
                .filter(w -> w.length() > 2)
                .collect(Collectors.toSet());
    }
    
    private static double calculateJaccardSimilarity(Set<String> set1, Set<String> set2) {
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        
        return union.isEmpty() ? 0.0 : (double) intersection.size() / union.size();
    }
    
    private static int countOccurrences(String text, String word) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(word, index)) != -1) {
            count++;
            index += word.length();
        }
        return count;
    }
    
    /**
     * Result class for similarity analysis
     */
    public static class SimilarityResult {
        public Ayat ayah;
        public double similarity;
        
        public SimilarityResult(Ayat ayah, double similarity) {
            this.ayah = ayah;
            this.similarity = similarity;
        }
    }
}

