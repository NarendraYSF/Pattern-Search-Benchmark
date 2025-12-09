package com.islamic.study.models;

import java.util.*;

/**
 * Complete visualization result for an algorithm execution
 */
public class VisualizationResult {
    private String algorithm;
    private String text;
    private String pattern;
    private List<AlgorithmStep> steps;
    private List<Integer> matchPositions;
    private long executionTimeNanos;
    private int totalComparisons;
    private int totalShifts;
    private Map<String, Object> statistics;
    
    public VisualizationResult() {
        this.steps = new ArrayList<>();
        this.matchPositions = new ArrayList<>();
        this.statistics = new HashMap<>();
    }
    
    public VisualizationResult(String algorithm, String text, String pattern) {
        this();
        this.algorithm = algorithm;
        this.text = text;
        this.pattern = pattern;
    }
    
    // Getters and Setters
    public String getAlgorithm() {
        return algorithm;
    }
    
    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
    }
    
    public String getPattern() {
        return pattern;
    }
    
    public void setPattern(String pattern) {
        this.pattern = pattern;
    }
    
    public List<AlgorithmStep> getSteps() {
        return steps;
    }
    
    public void setSteps(List<AlgorithmStep> steps) {
        this.steps = steps;
    }
    
    public void addStep(AlgorithmStep step) {
        this.steps.add(step);
    }
    
    public List<Integer> getMatchPositions() {
        return matchPositions;
    }
    
    public void setMatchPositions(List<Integer> matchPositions) {
        this.matchPositions = matchPositions;
    }
    
    public void addMatchPosition(int position) {
        this.matchPositions.add(position);
    }
    
    public long getExecutionTimeNanos() {
        return executionTimeNanos;
    }
    
    public void setExecutionTimeNanos(long executionTimeNanos) {
        this.executionTimeNanos = executionTimeNanos;
    }
    
    public double getExecutionTimeMs() {
        return executionTimeNanos / 1_000_000.0;
    }
    
    public int getTotalComparisons() {
        return totalComparisons;
    }
    
    public void setTotalComparisons(int totalComparisons) {
        this.totalComparisons = totalComparisons;
    }
    
    public int getTotalShifts() {
        return totalShifts;
    }
    
    public void setTotalShifts(int totalShifts) {
        this.totalShifts = totalShifts;
    }
    
    public Map<String, Object> getStatistics() {
        return statistics;
    }
    
    public void setStatistics(Map<String, Object> statistics) {
        this.statistics = statistics;
    }
    
    public void addStatistic(String key, Object value) {
        this.statistics.put(key, value);
    }
    
    public int getTotalSteps() {
        return steps.size();
    }
    
    @Override
    public String toString() {
        return String.format("%s: %d steps, %d matches, %.3fms", 
            algorithm, steps.size(), matchPositions.size(), getExecutionTimeMs());
    }
}


