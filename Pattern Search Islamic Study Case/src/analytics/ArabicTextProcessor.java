package analytics;

import java.util.*;

/**
 * Advanced Arabic text processing utilities
 * Includes root extraction, diacritics removal, and normalization
 */
public class ArabicTextProcessor {
    
    // Arabic diacritical marks
    private static final String ARABIC_DIACRITICS = "[\u064B-\u0652\u0640]";
    
    // Arabic letters
    private static final String ARABIC_LETTERS = "[\u0621-\u063A\u0641-\u064A]";
    
    /**
     * Remove diacritics from Arabic text
     */
    public static String removeDiacritics(String text) {
        return text.replaceAll(ARABIC_DIACRITICS, "");
    }
    
    /**
     * Normalize Arabic text
     */
    public static String normalizeArabic(String text) {
        // Remove diacritics
        text = removeDiacritics(text);
        
        // Normalize Alef variants
        text = text.replaceAll("[\u0622\u0623\u0625]", "\u0627"); // أ إ آ -> ا
        
        // Normalize Teh Marbuta
        text = text.replaceAll("\u0629", "\u0647"); // ة -> ه
        
        // Normalize Yeh variants
        text = text.replaceAll("\u0649", "\u064A"); // ى -> ي
        
        return text;
    }
    
    /**
     * Extract root patterns from Arabic words (simplified)
     * This is a basic implementation - full Arabic morphology is very complex
     */
    public static String extractBasicRoot(String word) {
        word = normalizeArabic(word);
        
        // Remove common prefixes
        word = word.replaceAll("^[\u0627\u0644]", ""); // Remove Al-
        word = word.replaceAll("^[\u0628\u0644\u0641\u0643\u0648]", ""); // Remove prepositions
        
        // Remove common suffixes
        word = word.replaceAll("[\u0629\u0647]$", ""); // Remove ة ه
        word = word.replaceAll("[\u064A\u0648\u0646]$", ""); // Remove ي و ن
        
        return word;
    }
    
    /**
     * Check if text contains Arabic characters
     */
    public static boolean containsArabic(String text) {
        return text.matches(".*" + ARABIC_LETTERS + ".*");
    }
    
    /**
     * Extract all Arabic words from mixed text
     */
    public static List<String> extractArabicWords(String text) {
        List<String> arabicWords = new ArrayList<>();
        String[] words = text.split("\\s+");
        
        for (String word : words) {
            if (containsArabic(word)) {
                arabicWords.add(normalizeArabic(word));
            }
        }
        
        return arabicWords;
    }
    
    /**
     * Count Arabic letters in text
     */
    public static int countArabicLetters(String text) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if (c >= '\u0621' && c <= '\u064A') {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Transliterate common Arabic words to Latin
     * (Limited mapping for demonstration)
     */
    public static String transliterate(String arabicText) {
        Map<String, String> commonWords = new HashMap<>();
        commonWords.put("الله", "Allah");
        commonWords.put("الرحمن", "Rahman");
        commonWords.put("الرحيم", "Rahim");
        commonWords.put("الصلاة", "Salat");
        commonWords.put("الزكاة", "Zakat");
        commonWords.put("الصوم", "Sawm");
        commonWords.put("الحج", "Hajj");
        commonWords.put("القرآن", "Quran");
        commonWords.put("محمد", "Muhammad");
        commonWords.put("الإسلام", "Islam");
        
        String result = arabicText;
        for (Map.Entry<String, String> entry : commonWords.entrySet()) {
            result = result.replace(entry.getKey(), entry.getValue());
        }
        
        return result;
    }
    
    /**
     * Analyze Arabic text statistics
     */
    public static Map<String, Integer> analyzeArabicText(String text) {
        Map<String, Integer> stats = new HashMap<>();
        
        stats.put("totalChars", text.length());
        stats.put("arabicLetters", countArabicLetters(text));
        stats.put("arabicWords", extractArabicWords(text).size());
        stats.put("diacritics", text.length() - removeDiacritics(text).length());
        
        return stats;
    }
}

