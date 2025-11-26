import algorithms.BoyerMooreAlgorithm;
import algorithms.KMPAlgorithm;
import algorithms.RabinKarpAlgorithm;
import java.util.List;

/**
 * Unit test sederhana untuk menguji algoritma pattern matching
 */
public class TestAlgorithms {
    
    private static int testsRun = 0;
    private static int testsPassed = 0;
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              TEST SUITE - PATTERN MATCHING              ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        testKMPAlgorithm();
        testRabinKarpAlgorithm();
        testBoyerMooreAlgorithm();
        testEdgeCases();
        testArabicText();
        
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║ HASIL TEST: %d/%d tests passed                         ║%n", testsPassed, testsRun);
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        if (testsPassed == testsRun) {
            System.out.println("✅ Semua test berhasil!");
        } else {
            System.out.println("❌ Ada test yang gagal!");
        }
    }
    
    private static void testKMPAlgorithm() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Testing KMP Algorithm");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Test 1: Basic search
        String text1 = "ABABDABACDABABCABAB";
        String pattern1 = "ABABCABAB";
        List<Integer> result1 = KMPAlgorithm.search(text1, pattern1);
        assertEquals("KMP: Basic search", result1.size(), 1, result1.get(0) == 10);
        
        // Test 2: Multiple occurrences
        String text2 = "AABAACAADAABAABA";
        String pattern2 = "AABA";
        List<Integer> result2 = KMPAlgorithm.search(text2, pattern2);
        assertEquals("KMP: Multiple occurrences", result2.size(), 3, true);
        
        // Test 3: Not found
        String text3 = "ABCDEFGH";
        String pattern3 = "XYZ";
        List<Integer> result3 = KMPAlgorithm.search(text3, pattern3);
        assertEquals("KMP: Pattern not found", result3.size(), 0, true);
        
        // Test 4: Case insensitive
        String text4 = "Bismillah Rahman Rahim";
        String pattern4 = "rahman";
        List<Integer> result4 = KMPAlgorithm.searchIgnoreCase(text4, pattern4);
        assertEquals("KMP: Case insensitive", result4.size(), 1, true);
        
        System.out.println();
    }
    
    private static void testRabinKarpAlgorithm() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Testing Rabin-Karp Algorithm");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Test 1: Basic search
        String text1 = "GEEKS FOR GEEKS";
        String pattern1 = "GEEKS";
        List<Integer> result1 = RabinKarpAlgorithm.search(text1, pattern1);
        assertEquals("Rabin-Karp: Basic search", result1.size(), 2, true);
        
        // Test 2: Single character
        String text2 = "AAAA";
        String pattern2 = "A";
        List<Integer> result2 = RabinKarpAlgorithm.search(text2, pattern2);
        assertEquals("Rabin-Karp: Single character", result2.size(), 4, true);
        
        // Test 3: Multiple patterns
        String text3 = "Allah is Rahman and Rahim";
        String[] patterns3 = {"Allah", "Rahman", "Rahim"};
        List<RabinKarpAlgorithm.PatternMatch> result3 = 
            RabinKarpAlgorithm.searchMultiplePatterns(text3, patterns3);
        assertEquals("Rabin-Karp: Multiple patterns", result3.size(), 3, true);
        
        // Test 4: Long text
        String text4 = "This is a test string for testing the Rabin-Karp algorithm";
        String pattern4 = "test";
        List<Integer> result4 = RabinKarpAlgorithm.search(text4, pattern4);
        assertEquals("Rabin-Karp: Long text", result4.size(), 2, true);
        
        System.out.println();
    }
    
    private static void testBoyerMooreAlgorithm() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Testing Boyer-Moore Algorithm");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Test 1: Basic search
        String text1 = "HERE IS A SIMPLE EXAMPLE";
        String pattern1 = "EXAMPLE";
        List<Integer> result1 = BoyerMooreAlgorithm.search(text1, pattern1);
        assertEquals("Boyer-Moore: Basic search", result1.size(), 1, true);
        
        // Test 2: Pattern at beginning
        String text2 = "ABCDEFGH";
        String pattern2 = "ABC";
        List<Integer> result2 = BoyerMooreAlgorithm.search(text2, pattern2);
        assertEquals("Boyer-Moore: Pattern at beginning", result2.size(), 1, result2.get(0) == 0);
        
        // Test 3: Pattern at end
        String text3 = "ABCDEFGH";
        String pattern3 = "FGH";
        List<Integer> result3 = BoyerMooreAlgorithm.search(text3, pattern3);
        assertEquals("Boyer-Moore: Pattern at end", result3.size(), 1, true);
        
        // Test 4: Optimized version
        String text4 = "ABRACADABRA";
        String pattern4 = "ABRA";
        List<Integer> result4 = BoyerMooreAlgorithm.searchOptimized(text4, pattern4);
        assertEquals("Boyer-Moore: Optimized search", result4.size(), 2, true);
        
        System.out.println();
    }
    
    private static void testEdgeCases() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Testing Edge Cases");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Test 1: Empty pattern
        List<Integer> result1 = KMPAlgorithm.search("test", "");
        assertEquals("Edge: Empty pattern", result1.size(), 0, true);
        
        // Test 2: Pattern longer than text
        List<Integer> result2 = KMPAlgorithm.search("abc", "abcdef");
        assertEquals("Edge: Pattern longer than text", result2.size(), 0, true);
        
        // Test 3: Identical text and pattern
        String same = "IDENTICAL";
        List<Integer> result3 = KMPAlgorithm.search(same, same);
        assertEquals("Edge: Identical text and pattern", result3.size(), 1, result3.get(0) == 0);
        
        // Test 4: Null handling
        try {
            List<Integer> result4 = RabinKarpAlgorithm.search(null, "test");
            assertEquals("Edge: Null text", result4.size(), 0, true);
        } catch (Exception e) {
            System.out.println("❌ Edge: Null text - Exception thrown");
            testsRun++;
        }
        
        System.out.println();
    }
    
    private static void testArabicText() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Testing Arabic Text Support");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Test 1: Arabic characters
        String text1 = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";
        String pattern1 = "اللَّهِ";
        List<Integer> result1 = KMPAlgorithm.search(text1, pattern1);
        assertEquals("Arabic: Basic search", result1.size() > 0, true, true);
        
        // Test 2: Transliteration
        String text2 = "Bismillahir Rahmanir Rahim";
        String pattern2 = "Rahman";
        List<Integer> result2 = RabinKarpAlgorithm.search(text2, pattern2);
        assertEquals("Arabic: Transliteration", result2.size(), 1, true);
        
        // Test 3: Mixed Arabic and Latin
        String text3 = "Allah الله is One";
        String pattern3 = "Allah";
        List<Integer> result3 = BoyerMooreAlgorithm.search(text3, pattern3);
        assertEquals("Arabic: Mixed text", result3.size(), 1, true);
        
        System.out.println();
    }
    
    private static void assertEquals(String testName, int actual, int expected, boolean condition) {
        testsRun++;
        boolean passed = (actual == expected) && condition;
        if (passed) {
            testsPassed++;
            System.out.println("✅ " + testName + " - PASSED");
        } else {
            System.out.println("❌ " + testName + " - FAILED (expected: " + expected + ", got: " + actual + ")");
        }
    }
    
    private static void assertEquals(String testName, boolean actual, boolean expected, boolean condition) {
        testsRun++;
        boolean passed = (actual == expected) && condition;
        if (passed) {
            testsPassed++;
            System.out.println("✅ " + testName + " - PASSED");
        } else {
            System.out.println("❌ " + testName + " - FAILED (expected: " + expected + ", got: " + actual + ")");
        }
    }
}

