package algorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi algoritma Rabin-Karp
 * 
 * Algoritma ini menggunakan hashing untuk mencari pattern dalam text.
 * Sangat efisien untuk mencari multiple patterns dalam satu text.
 * 
 * Kompleksitas Waktu: O(n + m) average case, O(nm) worst case
 * Kompleksitas Space: O(1)
 */
public class RabinKarpAlgorithm {
    
    private static final int PRIME = 101; // Bilangan prima untuk hashing
    private static final int BASE = 256;  // Basis untuk karakter ASCII extended
    
    /**
     * Mencari semua kemunculan pattern dalam text menggunakan Rabin-Karp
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
        
        // Hitung hash value dari pattern dan window pertama dari text
        long patternHash = calculateHash(pattern, m);
        long textHash = calculateHash(text.substring(0, m), m);
        
        // Hitung h = pow(BASE, m-1) % PRIME untuk rolling hash
        long h = 1;
        for (int i = 0; i < m - 1; i++) {
            h = (h * BASE) % PRIME;
        }
        
        // Slide pattern melalui text
        for (int i = 0; i <= n - m; i++) {
            // Jika hash value cocok, lakukan pengecekan karakter per karakter
            if (patternHash == textHash) {
                // Verifikasi dengan membandingkan karakter actual
                if (checkEqual(text, i, i + m - 1, pattern, 0, m - 1)) {
                    matches.add(i);
                }
            }
            
            // Hitung hash untuk window berikutnya menggunakan rolling hash
            if (i < n - m) {
                textHash = recalculateHash(text, i, i + m, textHash, m, h);
            }
        }
        
        return matches;
    }
    
    /**
     * Menghitung hash value dari string
     */
    private static long calculateHash(String str, int length) {
        long hash = 0;
        for (int i = 0; i < length; i++) {
            hash = (hash * BASE + str.charAt(i)) % PRIME;
        }
        return hash;
    }
    
    /**
     * Menghitung ulang hash value dengan rolling hash technique
     * Menghapus karakter pertama dan menambah karakter baru
     */
    private static long recalculateHash(String text, int oldIndex, int newIndex, 
                                        long oldHash, int patternLength, long h) {
        long newHash = oldHash;
        // Hapus karakter pertama
        newHash = (newHash - text.charAt(oldIndex) * h) % PRIME;
        // Tambah karakter baru
        newHash = (newHash * BASE + text.charAt(newIndex)) % PRIME;
        // Pastikan hash positif
        if (newHash < 0) {
            newHash += PRIME;
        }
        return newHash;
    }
    
    /**
     * Membandingkan substring dari text dengan pattern
     */
    private static boolean checkEqual(String text, int start1, int end1, 
                                      String pattern, int start2, int end2) {
        if (end1 - start1 != end2 - start2) {
            return false;
        }
        
        while (start1 <= end1 && start2 <= end2) {
            if (text.charAt(start1) != pattern.charAt(start2)) {
                return false;
            }
            start1++;
            start2++;
        }
        return true;
    }
    
    /**
     * Mencari multiple patterns dalam text
     * Berguna untuk mencari variasi kata yang berkaitan
     */
    public static List<PatternMatch> searchMultiplePatterns(String text, String[] patterns) {
        List<PatternMatch> allMatches = new ArrayList<>();
        
        for (String pattern : patterns) {
            List<Integer> positions = search(text, pattern);
            for (int pos : positions) {
                allMatches.add(new PatternMatch(pattern, pos));
            }
        }
        
        // Sort berdasarkan posisi
        allMatches.sort((a, b) -> Integer.compare(a.position, b.position));
        return allMatches;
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
    
    /**
     * Inner class untuk menyimpan hasil pencarian multiple patterns
     */
    public static class PatternMatch {
        public String pattern;
        public int position;
        
        public PatternMatch(String pattern, int position) {
            this.pattern = pattern;
            this.position = position;
        }
        
        @Override
        public String toString() {
            return String.format("Pattern '%s' found at position %d", pattern, position);
        }
    }
}

