package analytics;

import algorithms.*;
import models.Ayat;
import java.util.*;

/**
 * Comprehensive performance benchmarking system
 */
public class PerformanceBenchmark {
    
    public static class BenchmarkResult {
        public String algorithmName;
        public long executionTimeNs;
        public double executionTimeMs;
        public int matchesFound;
        public long memoryUsed;
        public double throughput; // characters per millisecond
        
        public BenchmarkResult(String algorithmName) {
            this.algorithmName = algorithmName;
        }
        
        public void printDetailed() {
            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("  Algorithm: " + algorithmName);
            System.out.println("  Time: " + String.format("%.6f ms (%.2f µs)", executionTimeMs, executionTimeNs / 1000.0));
            System.out.println("  Matches: " + matchesFound);
            System.out.println("  Memory: " + String.format("%.2f KB", memoryUsed / 1024.0));
            System.out.println("  Throughput: " + String.format("%.2f chars/ms", throughput));
            System.out.println("╚════════════════════════════════════════════════════════╝");
        }
    }
    
    /**
     * Run comprehensive benchmark on all algorithms
     */
    public static List<BenchmarkResult> runComprehensiveBenchmark(
            String text, String pattern, int iterations) {
        
        List<BenchmarkResult> results = new ArrayList<>();
        
        // Warm up JVM
        for (int i = 0; i < 10; i++) {
            new KMPAlgorithm().search(text, pattern);
        }
        
        // Benchmark KMP
        results.add(benchmarkKMP(text, pattern, iterations));
        
        // Benchmark Rabin-Karp
        results.add(benchmarkRabinKarp(text, pattern, iterations));
        
        // Benchmark Boyer-Moore
        results.add(benchmarkBoyerMoore(text, pattern, iterations));
        
        return results;
    }
    
    private static BenchmarkResult benchmarkKMP(String text, String pattern, int iterations) {
        BenchmarkResult result = new BenchmarkResult("KMP (Knuth-Morris-Pratt)");
        
        System.gc();
        long memBefore = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        long totalTime = 0;
        int matches = 0;
        
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            List<Integer> positions = new KMPAlgorithm().search(text, pattern);
            long end = System.nanoTime();
            
            totalTime += (end - start);
            matches = positions.size();
        }
        
        long memAfter = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        result.executionTimeNs = totalTime / iterations;
        result.executionTimeMs = result.executionTimeNs / 1_000_000.0;
        result.matchesFound = matches;
        result.memoryUsed = Math.max(0, memAfter - memBefore);
        result.throughput = text.length() / result.executionTimeMs;
        
        return result;
    }
    
    private static BenchmarkResult benchmarkRabinKarp(String text, String pattern, int iterations) {
        BenchmarkResult result = new BenchmarkResult("Rabin-Karp");
        
        System.gc();
        long memBefore = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        long totalTime = 0;
        int matches = 0;
        
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            List<Integer> positions = 
                RabinKarpAlgorithm.search(text, pattern);
            long end = System.nanoTime();
            
            totalTime += (end - start);
            matches = positions.size();
        }
        
        long memAfter = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        result.executionTimeNs = totalTime / iterations;
        result.executionTimeMs = result.executionTimeNs / 1_000_000.0;
        result.matchesFound = matches;
        result.memoryUsed = Math.max(0, memAfter - memBefore);
        result.throughput = text.length() / result.executionTimeMs;
        
        return result;
    }
    
    private static BenchmarkResult benchmarkBoyerMoore(String text, String pattern, int iterations) {
        BenchmarkResult result = new BenchmarkResult("Boyer-Moore");
        
        System.gc();
        long memBefore = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        long totalTime = 0;
        int matches = 0;
        
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            List<Integer> positions = new BoyerMooreAlgorithm().search(text, pattern);
            long end = System.nanoTime();
            
            totalTime += (end - start);
            matches = positions.size();
        }
        
        long memAfter = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        result.executionTimeNs = totalTime / iterations;
        result.executionTimeMs = result.executionTimeNs / 1_000_000.0;
        result.matchesFound = matches;
        result.memoryUsed = Math.max(0, memAfter - memBefore);
        result.throughput = text.length() / result.executionTimeMs;
        
        return result;
    }
    
    /**
     * Generate comparison table
     */
    public static void printComparisonTable(List<BenchmarkResult> results) {
        System.out.println("\n╔═══════════════════════════════╦════════════╦══════════╦═════════════════╗");
        System.out.println("║ Algorithm                     ║ Time (ms)  ║ Matches  ║ Throughput      ║");
        System.out.println("╠═══════════════════════════════╬════════════╬══════════╬═════════════════╣");
        
        for (BenchmarkResult result : results) {
            System.out.printf("║ %-29s ║ %10.6f ║ %8d ║ %10.2f c/ms ║%n",
                    result.algorithmName,
                    result.executionTimeMs,
                    result.matchesFound,
                    result.throughput);
        }
        
        System.out.println("╚═══════════════════════════════╩════════════╩══════════╩═════════════════╝");
        
        // Find fastest
        BenchmarkResult fastest = results.stream()
                .min(Comparator.comparingDouble(r -> r.executionTimeMs))
                .orElse(null);
        
        if (fastest != null) {
            System.out.println("\n🏆 Fastest Algorithm: " + fastest.algorithmName);
            System.out.println("   Performance: " + String.format("%.6f ms", fastest.executionTimeMs));
            
            // Calculate speedup factors
            System.out.println("\n📊 Speedup Factors:");
            for (BenchmarkResult result : results) {
                if (!result.algorithmName.equals(fastest.algorithmName)) {
                    double speedup = result.executionTimeMs / fastest.executionTimeMs;
                    System.out.printf("   %s: %.2fx faster than %s%n",
                            fastest.algorithmName, speedup, result.algorithmName);
                }
            }
        }
    }
}

