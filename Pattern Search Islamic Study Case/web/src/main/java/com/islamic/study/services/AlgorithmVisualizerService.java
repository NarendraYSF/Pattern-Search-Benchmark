package com.islamic.study.services;

import com.islamic.study.models.AlgorithmStep;
import com.islamic.study.models.VisualizationResult;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service for generating step-by-step algorithm visualizations
 * Implements multiple pattern matching algorithms with detailed steps
 */
@Service
public class AlgorithmVisualizerService {
    
    /**
     * Visualize algorithm execution
     */
    public VisualizationResult visualize(String algorithm, String text, String pattern) {
        long startTime = System.nanoTime();
        
        VisualizationResult result;
        
        switch (algorithm.toLowerCase()) {
            case "naive":
                result = visualizeNaive(text, pattern);
                break;
            case "kmp":
                result = visualizeKMP(text, pattern);
                break;
            case "boyer-moore":
                result = visualizeBoyerMoore(text, pattern);
                break;
            default:
                result = visualizeNaive(text, pattern);
        }
        
        long endTime = System.nanoTime();
        result.setExecutionTimeNanos(endTime - startTime);
        
        return result;
    }
    
    /**
     * Naive (Brute Force) Algorithm with visualization
     */
    private VisualizationResult visualizeNaive(String text, String pattern) {
        VisualizationResult result = new VisualizationResult("Naive/Brute Force", text, pattern);
        int stepCount = 0;
        int comparisons = 0;
        int shifts = 0;
        
        int n = text.length();
        int m = pattern.length();
        
        // Step 0: Initialize
        AlgorithmStep initStep = new AlgorithmStep(stepCount++, AlgorithmStep.StepType.INITIALIZE, 
            0, 0, "Initialize: Text length = " + n + ", Pattern length = " + m);
        initStep.addMetadata("algorithm", "Naive/Brute Force");
        initStep.addMetadata("complexity", "O(n*m)");
        result.addStep(initStep);
        
        // Main algorithm
        for (int i = 0; i <= n - m; i++) {
            boolean found = true;
            
            // Compare pattern with text at position i
            for (int j = 0; j < m; j++) {
                comparisons++;
                
                char textChar = text.charAt(i + j);
                char patternChar = pattern.charAt(j);
                
                if (textChar == patternChar) {
                    // Match!
                    AlgorithmStep step = new AlgorithmStep(stepCount++, 
                        AlgorithmStep.StepType.COMPARE, i + j, j,
                        String.format("Comparing: text[%d]='%c' == pattern[%d]='%c' ✓", 
                            i + j, textChar, j, patternChar));
                    step.addHighlight(i + j);
                    step.addMetadata("match", true);
                    result.addStep(step);
                } else {
                    // Mismatch
                    AlgorithmStep step = new AlgorithmStep(stepCount++, 
                        AlgorithmStep.StepType.MISMATCH, i + j, j,
                        String.format("Mismatch: text[%d]='%c' != pattern[%d]='%c' ✗", 
                            i + j, textChar, j, patternChar));
                    step.addHighlight(i + j);
                    step.addMetadata("match", false);
                    result.addStep(step);
                    found = false;
                    break;
                }
            }
            
            if (found) {
                // Pattern found!
                AlgorithmStep foundStep = new AlgorithmStep(stepCount++, 
                    AlgorithmStep.StepType.FOUND, i, 0,
                    "✓ Pattern FOUND at position " + i);
                for (int k = 0; k < m; k++) {
                    foundStep.addHighlight(i + k);
                }
                foundStep.addMetadata("position", i);
                result.addStep(foundStep);
                result.addMatchPosition(i);
            } else if (i < n - m) {
                // Shift pattern
                shifts++;
                AlgorithmStep shiftStep = new AlgorithmStep(stepCount++, 
                    AlgorithmStep.StepType.SHIFT, i + 1, 0,
                    "Shift pattern to position " + (i + 1));
                shiftStep.addMetadata("shiftAmount", 1);
                result.addStep(shiftStep);
            }
        }
        
        // Complete
        AlgorithmStep completeStep = new AlgorithmStep(stepCount++, 
            AlgorithmStep.StepType.COMPLETE, n, m,
            "Algorithm complete. Found " + result.getMatchPositions().size() + " matches.");
        result.addStep(completeStep);
        
        result.setTotalComparisons(comparisons);
        result.setTotalShifts(shifts);
        result.addStatistic("averageComparisonsPerMatch", 
            result.getMatchPositions().isEmpty() ? 0 : comparisons / (double) result.getMatchPositions().size());
        
        return result;
    }
    
    /**
     * KMP Algorithm with visualization
     */
    private VisualizationResult visualizeKMP(String text, String pattern) {
        VisualizationResult result = new VisualizationResult("KMP (Knuth-Morris-Pratt)", text, pattern);
        int stepCount = 0;
        int comparisons = 0;
        int shifts = 0;
        
        int n = text.length();
        int m = pattern.length();
        
        // Step 0: Initialize
        AlgorithmStep initStep = new AlgorithmStep(stepCount++, AlgorithmStep.StepType.INITIALIZE, 
            0, 0, "Initialize KMP: Computing LPS (Longest Prefix Suffix) array");
        initStep.addMetadata("algorithm", "KMP");
        initStep.addMetadata("complexity", "O(n+m)");
        result.addStep(initStep);
        
        // Build LPS array
        int[] lps = computeLPSArray(pattern, result, stepCount);
        stepCount += m; // Approximate steps for LPS computation
        
        AlgorithmStep lpsStep = new AlgorithmStep(stepCount++, AlgorithmStep.StepType.INITIALIZE,
            0, 0, "LPS array computed: " + Arrays.toString(lps));
        lpsStep.addMetadata("lps", lps);
        result.addStep(lpsStep);
        
        // Main KMP search
        int i = 0; // Text index
        int j = 0; // Pattern index
        
        while (i < n) {
            comparisons++;
            
            char textChar = text.charAt(i);
            char patternChar = pattern.charAt(j);
            
            if (textChar == patternChar) {
                // Match
                AlgorithmStep step = new AlgorithmStep(stepCount++, 
                    AlgorithmStep.StepType.COMPARE, i, j,
                    String.format("Match: text[%d]='%c' == pattern[%d]='%c'", i, textChar, j, patternChar));
                step.addHighlight(i);
                step.addMetadata("match", true);
                result.addStep(step);
                
                i++;
                j++;
                
                if (j == m) {
                    // Pattern found!
                    int matchPos = i - j;
                    AlgorithmStep foundStep = new AlgorithmStep(stepCount++, 
                        AlgorithmStep.StepType.FOUND, matchPos, 0,
                        "✓ Pattern FOUND at position " + matchPos);
                    for (int k = 0; k < m; k++) {
                        foundStep.addHighlight(matchPos + k);
                    }
                    result.addStep(foundStep);
                    result.addMatchPosition(matchPos);
                    
                    j = lps[j - 1];
                }
            } else {
                // Mismatch
                AlgorithmStep step = new AlgorithmStep(stepCount++, 
                    AlgorithmStep.StepType.MISMATCH, i, j,
                    String.format("Mismatch: text[%d]='%c' != pattern[%d]='%c'", i, textChar, j, patternChar));
                step.addHighlight(i);
                step.addMetadata("match", false);
                result.addStep(step);
                
                if (j != 0) {
                    // Use LPS to skip
                    int skipTo = lps[j - 1];
                    shifts++;
                    AlgorithmStep skipStep = new AlgorithmStep(stepCount++, 
                        AlgorithmStep.StepType.SKIP, i, skipTo,
                        String.format("Using LPS: Skip pattern to position %d (saved comparisons!)", skipTo));
                    skipStep.addMetadata("lpsValue", skipTo);
                    result.addStep(skipStep);
                    j = skipTo;
                } else {
                    i++;
                }
            }
        }
        
        // Complete
        AlgorithmStep completeStep = new AlgorithmStep(stepCount++, 
            AlgorithmStep.StepType.COMPLETE, n, m,
            "KMP complete. Found " + result.getMatchPositions().size() + " matches with smart skipping!");
        result.addStep(completeStep);
        
        result.setTotalComparisons(comparisons);
        result.setTotalShifts(shifts);
        result.addStatistic("lpsArray", lps);
        
        return result;
    }
    
    /**
     * Boyer-Moore Algorithm with visualization
     */
    private VisualizationResult visualizeBoyerMoore(String text, String pattern) {
        VisualizationResult result = new VisualizationResult("Boyer-Moore", text, pattern);
        int stepCount = 0;
        int comparisons = 0;
        int shifts = 0;
        
        int n = text.length();
        int m = pattern.length();
        
        // Initialize
        AlgorithmStep initStep = new AlgorithmStep(stepCount++, AlgorithmStep.StepType.INITIALIZE,
            0, 0, "Initialize Boyer-Moore: Building bad character table");
        initStep.addMetadata("algorithm", "Boyer-Moore");
        initStep.addMetadata("complexity", "O(n/m) best case");
        result.addStep(initStep);
        
        // Build bad character table
        Map<Character, Integer> badChar = buildBadCharTable(pattern);
        
        AlgorithmStep tableStep = new AlgorithmStep(stepCount++, AlgorithmStep.StepType.INITIALIZE,
            0, 0, "Bad character table built: " + badChar.size() + " characters mapped");
        tableStep.addMetadata("badCharTable", badChar);
        result.addStep(tableStep);
        
        // Main algorithm - compare from right to left!
        int shift = 0;
        while (shift <= n - m) {
            int j = m - 1;
            
            // Compare from right to left
            while (j >= 0) {
                comparisons++;
                
                char textChar = text.charAt(shift + j);
                char patternChar = pattern.charAt(j);
                
                if (textChar == patternChar) {
                    // Match from right
                    AlgorithmStep step = new AlgorithmStep(stepCount++,
                        AlgorithmStep.StepType.COMPARE, shift + j, j,
                        String.format("Match (from right): text[%d]='%c' == pattern[%d]='%c'", 
                            shift + j, textChar, j, patternChar));
                    step.addHighlight(shift + j);
                    step.addMetadata("match", true);
                    step.addMetadata("direction", "right-to-left");
                    result.addStep(step);
                    j--;
                } else {
                    // Mismatch
                    AlgorithmStep step = new AlgorithmStep(stepCount++,
                        AlgorithmStep.StepType.MISMATCH, shift + j, j,
                        String.format("Mismatch: text[%d]='%c' != pattern[%d]='%c'", 
                            shift + j, textChar, j, patternChar));
                    step.addHighlight(shift + j);
                    step.addMetadata("match", false);
                    result.addStep(step);
                    break;
                }
            }
            
            if (j < 0) {
                // Pattern found!
                AlgorithmStep foundStep = new AlgorithmStep(stepCount++,
                    AlgorithmStep.StepType.FOUND, shift, 0,
                    "✓ Pattern FOUND at position " + shift);
                for (int k = 0; k < m; k++) {
                    foundStep.addHighlight(shift + k);
                }
                result.addStep(foundStep);
                result.addMatchPosition(shift);
                
                shifts++;
                shift += (shift + m < n) ? m - badChar.getOrDefault(text.charAt(shift + m), -1) : 1;
            } else {
                // Use bad character rule for shift
                char mismatchChar = text.charAt(shift + j);
                int badCharShift = Math.max(1, j - badChar.getOrDefault(mismatchChar, -1));
                
                shifts++;
                AlgorithmStep shiftStep = new AlgorithmStep(stepCount++,
                    AlgorithmStep.StepType.SHIFT, shift + badCharShift, 0,
                    String.format("Bad character shift: Move pattern by %d positions (character '%c' not in pattern or at wrong position)", 
                        badCharShift, mismatchChar));
                shiftStep.addMetadata("shiftAmount", badCharShift);
                shiftStep.addMetadata("badCharacter", mismatchChar);
                result.addStep(shiftStep);
                
                shift += badCharShift;
            }
        }
        
        // Complete
        AlgorithmStep completeStep = new AlgorithmStep(stepCount++,
            AlgorithmStep.StepType.COMPLETE, n, m,
            "Boyer-Moore complete. Found " + result.getMatchPositions().size() + " matches with smart shifts!");
        result.addStep(completeStep);
        
        result.setTotalComparisons(comparisons);
        result.setTotalShifts(shifts);
        
        return result;
    }
    
    /**
     * Compute LPS array for KMP
     */
    private int[] computeLPSArray(String pattern, VisualizationResult result, int stepOffset) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;
        
        lps[0] = 0;
        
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
     * Build bad character table for Boyer-Moore
     */
    private Map<Character, Integer> buildBadCharTable(String pattern) {
        Map<Character, Integer> badChar = new HashMap<>();
        int m = pattern.length();
        
        for (int i = 0; i < m - 1; i++) {
            badChar.put(pattern.charAt(i), i);
        }
        
        return badChar;
    }
    
    /**
     * Compare multiple algorithms side-by-side
     */
    public Map<String, VisualizationResult> compareAlgorithms(String text, String pattern, List<String> algorithms) {
        Map<String, VisualizationResult> results = new LinkedHashMap<>();
        
        for (String algorithm : algorithms) {
            VisualizationResult result = visualize(algorithm, text, pattern);
            results.put(algorithm, result);
        }
        
        return results;
    }
    
    /**
     * Get algorithm comparison statistics
     */
    public Map<String, Object> getComparisonStats(Map<String, VisualizationResult> results) {
        Map<String, Object> stats = new HashMap<>();
        
        for (Map.Entry<String, VisualizationResult> entry : results.entrySet()) {
            String algo = entry.getKey();
            VisualizationResult result = entry.getValue();
            
            Map<String, Object> algoStats = new HashMap<>();
            algoStats.put("steps", result.getTotalSteps());
            algoStats.put("comparisons", result.getTotalComparisons());
            algoStats.put("shifts", result.getTotalShifts());
            algoStats.put("matches", result.getMatchPositions().size());
            algoStats.put("timeMs", result.getExecutionTimeMs());
            
            stats.put(algo, algoStats);
        }
        
        // Find fastest
        String fastest = results.entrySet().stream()
            .min(Comparator.comparingLong(e -> e.getValue().getExecutionTimeNanos()))
            .map(Map.Entry::getKey)
            .orElse("N/A");
        
        stats.put("fastest", fastest);
        
        return stats;
    }
}


