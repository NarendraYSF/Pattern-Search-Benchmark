package algorithms;

import java.util.*;

/**
 * Suffix Array based pattern matching
 * Efficient for multiple searches on the same text
 * Time Complexity: O(n log n) for construction, O(m log n) for search
 */
public class SuffixArrayAlgorithm {
    
    private String text;
    private Integer[] suffixArray;
    private int[] lcp; // Longest Common Prefix array
    
    /**
     * Build suffix array for the given text
     */
    public void buildSuffixArray(String text) {
        this.text = text.toLowerCase();
        int n = text.length();
        
        // Create suffix array
        suffixArray = new Integer[n];
        for (int i = 0; i < n; i++) {
            suffixArray[i] = i;
        }
        
        // Sort suffixes
        Arrays.sort(suffixArray, (a, b) -> this.text.substring(a).compareTo(this.text.substring(b)));
        
        // Build LCP array
        buildLCPArray();
    }
    
    /**
     * Build Longest Common Prefix array
     */
    private void buildLCPArray() {
        int n = text.length();
        lcp = new int[n];
        int[] rank = new int[n];
        
        // Build rank array
        for (int i = 0; i < n; i++) {
            rank[suffixArray[i]] = i;
        }
        
        int h = 0;
        for (int i = 0; i < n; i++) {
            if (rank[i] > 0) {
                int j = suffixArray[rank[i] - 1];
                while (i + h < n && j + h < n && text.charAt(i + h) == text.charAt(j + h)) {
                    h++;
                }
                lcp[rank[i]] = h;
                if (h > 0) h--;
            }
        }
    }
    
    /**
     * Search for pattern using binary search on suffix array
     */
    public List<Integer> search(String pattern) {
        List<Integer> positions = new ArrayList<>();
        String patternLower = pattern.toLowerCase();
        
        // Binary search for left boundary
        int left = binarySearchLeft(patternLower);
        if (left == -1) return positions;
        
        // Binary search for right boundary
        int right = binarySearchRight(patternLower);
        
        // Collect all positions
        for (int i = left; i <= right; i++) {
            positions.add(suffixArray[i]);
        }
        
        Collections.sort(positions);
        return positions;
    }
    
    private int binarySearchLeft(String pattern) {
        int left = 0, right = suffixArray.length - 1;
        int result = -1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String suffix = text.substring(suffixArray[mid]);
            
            if (suffix.startsWith(pattern)) {
                result = mid;
                right = mid - 1;
            } else if (suffix.compareTo(pattern) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
    
    private int binarySearchRight(String pattern) {
        int left = 0, right = suffixArray.length - 1;
        int result = -1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String suffix = text.substring(suffixArray[mid]);
            
            if (suffix.startsWith(pattern)) {
                result = mid;
                left = mid + 1;
            } else if (suffix.compareTo(pattern) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
    
    /**
     * Get longest repeated substring using LCP array
     */
    public String getLongestRepeatedSubstring() {
        int maxLen = 0;
        int maxIndex = 0;
        
        for (int i = 1; i < lcp.length; i++) {
            if (lcp[i] > maxLen) {
                maxLen = lcp[i];
                maxIndex = suffixArray[i];
            }
        }
        
        if (maxLen == 0) return "";
        return text.substring(maxIndex, maxIndex + maxLen);
    }
}

