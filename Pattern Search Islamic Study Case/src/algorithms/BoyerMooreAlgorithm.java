package algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementasi algoritma Boyer-Moore
 * 
 * Algoritma ini adalah salah satu algoritma pencarian string paling efisien dalam praktik.
 * Menggunakan dua heuristik: Bad Character Rule dan Good Suffix Rule.
 * 
 * Kompleksitas Waktu: O(n/m) best case, O(nm) worst case
 * Kompleksitas Space: O(k) dimana k adalah ukuran alphabet
 */
public class BoyerMooreAlgorithm {
    
    /**
     * Mencari semua kemunculan pattern dalam text menggunakan Boyer-Moore
     * 
     * @param text Teks yang akan dicari
     * @param pattern Pattern yang dicari
     * @return List indeks di mana pattern ditemukan
     */
    public static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        
        if (text == null || pattern == null || pattern.length() == 0 || text.length() < pattern.length()) {
            return matches;
        }
        
        int n = text.length();
        int m = pattern.length();
        
        // Preprocessing: Membuat Bad Character table
        Map<Character, Integer> badCharTable = buildBadCharTable(pattern);
        
        int shift = 0; // shift dari pattern relatif terhadap text
        
        while (shift <= n - m) {
            int j = m - 1;
            
            // Bandingkan pattern dari kanan ke kiri
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                j--;
            }
            
            // Pattern ditemukan
            if (j < 0) {
                matches.add(shift);
                // Shift pattern untuk mencari kemunculan berikutnya
                shift += (shift + m < n) ? m - badCharTable.getOrDefault(text.charAt(shift + m), -1) : 1;
            } else {
                // Shift pattern menggunakan Bad Character Rule
                int badCharShift = j - badCharTable.getOrDefault(text.charAt(shift + j), -1);
                shift += Math.max(1, badCharShift);
            }
        }
        
        return matches;
    }
    
    /**
     * Membuat Bad Character table untuk preprocessing
     * Tabel ini menyimpan posisi terakhir setiap karakter dalam pattern
     */
    private static Map<Character, Integer> buildBadCharTable(String pattern) {
        Map<Character, Integer> table = new HashMap<>();
        int m = pattern.length();
        
        // Untuk setiap karakter dalam pattern, simpan posisi terakhirnya
        for (int i = 0; i < m; i++) {
            table.put(pattern.charAt(i), i);
        }
        
        return table;
    }
    
    /**
     * Versi optimized dengan preprocessing tambahan untuk Good Suffix Rule
     * Lebih efisien untuk pattern yang panjang
     */
    public static List<Integer> searchOptimized(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        
        if (text == null || pattern == null || pattern.length() == 0 || text.length() < pattern.length()) {
            return matches;
        }
        
        int n = text.length();
        int m = pattern.length();
        
        // Preprocessing
        Map<Character, Integer> badCharTable = buildBadCharTable(pattern);
        int[] goodSuffixTable = buildGoodSuffixTable(pattern);
        
        int shift = 0;
        
        while (shift <= n - m) {
            int j = m - 1;
            
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                j--;
            }
            
            if (j < 0) {
                matches.add(shift);
                shift += goodSuffixTable[0];
            } else {
                int badCharShift = j - badCharTable.getOrDefault(text.charAt(shift + j), -1);
                int goodSuffixShift = goodSuffixTable[j + 1];
                shift += Math.max(badCharShift, goodSuffixShift);
            }
        }
        
        return matches;
    }
    
    /**
     * Membuat Good Suffix table untuk preprocessing
     * Tabel ini menyimpan informasi tentang suffix dari pattern
     */
    private static int[] buildGoodSuffixTable(String pattern) {
        int m = pattern.length();
        int[] table = new int[m + 1];
        int[] suffix = computeSuffixes(pattern);
        
        // Initialize all shifts to pattern length
        for (int i = 0; i <= m; i++) {
            table[i] = m;
        }
        
        // Case 1: Pattern tidak memiliki suffix yang cocok
        int j = 0;
        for (int i = m - 1; i >= 0; i--) {
            if (suffix[i] == i + 1) {
                for (; j < m - 1 - i; j++) {
                    if (table[j] == m) {
                        table[j] = m - 1 - i;
                    }
                }
            }
        }
        
        // Case 2: Pattern memiliki suffix yang cocok
        for (int i = 0; i < m - 1; i++) {
            table[m - suffix[i]] = m - 1 - i;
        }
        
        return table;
    }
    
    /**
     * Menghitung suffix array untuk Good Suffix table
     */
    private static int[] computeSuffixes(String pattern) {
        int m = pattern.length();
        int[] suffix = new int[m];
        suffix[m - 1] = m;
        
        int g = m - 1;
        int f = 0;
        
        for (int i = m - 2; i >= 0; i--) {
            if (i > g && suffix[i + m - 1 - f] < i - g) {
                suffix[i] = suffix[i + m - 1 - f];
            } else {
                if (i < g) {
                    g = i;
                }
                f = i;
                while (g >= 0 && pattern.charAt(g) == pattern.charAt(g + m - 1 - f)) {
                    g--;
                }
                suffix[i] = f - g;
            }
        }
        
        return suffix;
    }
    
    /**
     * Menghitung jumlah kemunculan pattern dalam text
     */
    public static int count(String text, String pattern) {
        return search(text, pattern).size();
    }
    
    /**
     * Mengecek apakah pattern ada dalam text
     */
    public static boolean contains(String text, String pattern) {
        return !search(text, pattern).isEmpty();
    }
    
    /**
     * Mencari dengan case-insensitive
     */
    public static List<Integer> searchIgnoreCase(String text, String pattern) {
        return search(text.toLowerCase(), pattern.toLowerCase());
    }
}

