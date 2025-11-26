package algorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi algoritma KMP (Knuth-Morris-Pratt)
 * 
 * Algoritma ini menggunakan preprocessing untuk membuat LPS (Longest Proper Prefix which is also Suffix) array
 * yang membantu menghindari pengecekan karakter yang sudah cocok sebelumnya.
 * 
 * Kompleksitas Waktu: O(n + m) di mana n adalah panjang teks dan m adalah panjang pattern
 * Kompleksitas Space: O(m)
 */
public class KMPAlgorithm {
    
    /**
     * Mencari semua kemunculan pattern dalam text menggunakan KMP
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
        
        // Preprocessing: Membuat LPS array
        int[] lps = computeLPSArray(pattern);
        
        int n = text.length();
        int m = pattern.length();
        int i = 0; // index untuk text
        int j = 0; // index untuk pattern
        
        while (i < n) {
            // Karakter cocok, lanjutkan ke karakter berikutnya
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            
            // Pattern ditemukan
            if (j == m) {
                matches.add(i - j);
                j = lps[j - 1];
            }
            // Karakter tidak cocok setelah j kecocokan
            else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        
        return matches;
    }
    
    /**
     * Menghitung LPS (Longest Proper Prefix which is also Suffix) array
     * LPS array menyimpan panjang longest proper prefix yang juga suffix
     * 
     * @param pattern Pattern untuk dihitung LPS-nya
     * @return Array LPS
     */
    private static int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0; // panjang previous longest prefix suffix
        int i = 1;
        
        lps[0] = 0; // lps[0] selalu 0
        
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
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
        List<Integer> matches = search(text, pattern);
        return !matches.isEmpty();
    }
    
    /**
     * Mencari dengan case-insensitive
     */
    public static List<Integer> searchIgnoreCase(String text, String pattern) {
        return search(text.toLowerCase(), pattern.toLowerCase());
    }
}

