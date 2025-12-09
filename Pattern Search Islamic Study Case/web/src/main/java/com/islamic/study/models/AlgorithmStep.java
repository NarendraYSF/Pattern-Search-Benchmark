package com.islamic.study.models;

import java.util.*;

/**
 * Represents a single step in algorithm execution for visualization
 */
public class AlgorithmStep {
    
    public enum StepType {
        INITIALIZE,    // Setup phase
        COMPARE,       // Comparing characters
        MATCH,         // Found a match
        MISMATCH,      // Characters don't match
        SHIFT,         // Shifting pattern
        SKIP,          // Skipping characters
        FOUND,         // Pattern found!
        COMPLETE       // Algorithm finished
    }
    
    private int stepNumber;
    private StepType type;
    private int textPosition;      // Current position in text
    private int patternPosition;   // Current position in pattern
    private String explanation;    // Human-readable explanation
    private Map<String, Object> metadata; // Additional data
    private List<Integer> highlights; // Positions to highlight
    
    public AlgorithmStep() {
        this.metadata = new HashMap<>();
        this.highlights = new ArrayList<>();
    }
    
    public AlgorithmStep(int stepNumber, StepType type, int textPos, int patternPos, String explanation) {
        this();
        this.stepNumber = stepNumber;
        this.type = type;
        this.textPosition = textPos;
        this.patternPosition = patternPos;
        this.explanation = explanation;
    }
    
    // Getters and Setters
    public int getStepNumber() {
        return stepNumber;
    }
    
    public void setStepNumber(int stepNumber) {
        this.stepNumber = stepNumber;
    }
    
    public StepType getType() {
        return type;
    }
    
    public void setType(StepType type) {
        this.type = type;
    }
    
    public int getTextPosition() {
        return textPosition;
    }
    
    public void setTextPosition(int textPosition) {
        this.textPosition = textPosition;
    }
    
    public int getPatternPosition() {
        return patternPosition;
    }
    
    public void setPatternPosition(int patternPosition) {
        this.patternPosition = patternPosition;
    }
    
    public String getExplanation() {
        return explanation;
    }
    
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
    
    public Map<String, Object> getMetadata() {
        return metadata;
    }
    
    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
    
    public void addMetadata(String key, Object value) {
        this.metadata.put(key, value);
    }
    
    public List<Integer> getHighlights() {
        return highlights;
    }
    
    public void setHighlights(List<Integer> highlights) {
        this.highlights = highlights;
    }
    
    public void addHighlight(int position) {
        this.highlights.add(position);
    }
    
    @Override
    public String toString() {
        return String.format("Step %d [%s]: Text[%d] Pattern[%d] - %s", 
            stepNumber, type, textPosition, patternPosition, explanation);
    }
}


