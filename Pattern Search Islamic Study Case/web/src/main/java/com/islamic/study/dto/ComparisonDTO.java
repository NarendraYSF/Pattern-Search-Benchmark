package com.islamic.study.dto;

import java.util.List;
import java.util.Map;

/**
 * DTO untuk comparison antar data structures
 */
public class ComparisonDTO {
    private List<StructureComparison> structures;
    private Map<String, PerformanceMetrics> performanceMetrics;
    private String recommendation;

    public static class StructureComparison {
        private String name;
        private Map<String, String> complexities;
        private List<String> bestFor;
        private List<String> worstFor;

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Map<String, String> getComplexities() {
            return complexities;
        }

        public void setComplexities(Map<String, String> complexities) {
            this.complexities = complexities;
        }

        public List<String> getBestFor() {
            return bestFor;
        }

        public void setBestFor(List<String> bestFor) {
            this.bestFor = bestFor;
        }

        public List<String> getWorstFor() {
            return worstFor;
        }

        public void setWorstFor(List<String> worstFor) {
            this.worstFor = worstFor;
        }
    }

    public static class PerformanceMetrics {
        private long insertTime;
        private long searchTime;
        private long deleteTime;
        private int memoryUsage;

        // Getters and Setters
        public long getInsertTime() {
            return insertTime;
        }

        public void setInsertTime(long insertTime) {
            this.insertTime = insertTime;
        }

        public long getSearchTime() {
            return searchTime;
        }

        public void setSearchTime(long searchTime) {
            this.searchTime = searchTime;
        }

        public long getDeleteTime() {
            return deleteTime;
        }

        public void setDeleteTime(long deleteTime) {
            this.deleteTime = deleteTime;
        }

        public int getMemoryUsage() {
            return memoryUsage;
        }

        public void setMemoryUsage(int memoryUsage) {
            this.memoryUsage = memoryUsage;
        }
    }

    // Getters and Setters
    public List<StructureComparison> getStructures() {
        return structures;
    }

    public void setStructures(List<StructureComparison> structures) {
        this.structures = structures;
    }

    public Map<String, PerformanceMetrics> getPerformanceMetrics() {
        return performanceMetrics;
    }

    public void setPerformanceMetrics(Map<String, PerformanceMetrics> performanceMetrics) {
        this.performanceMetrics = performanceMetrics;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}
