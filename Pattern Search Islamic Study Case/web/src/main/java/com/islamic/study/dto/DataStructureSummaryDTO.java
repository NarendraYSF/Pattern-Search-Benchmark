package com.islamic.study.dto;

import java.util.Map;
import java.util.HashMap;

/**
 * Summary DTO untuk semua data structures
 */
public class DataStructureSummaryDTO {
    private Map<String, DataStructureInfo> structures;

    public static class DataStructureInfo {
        private String name;
        private String description;
        private String complexity;
        private String useCase;
        private int itemCount;
        private boolean available;

        public DataStructureInfo(String name, String description, String complexity, 
                                String useCase, int itemCount) {
            this.name = name;
            this.description = description;
            this.complexity = complexity;
            this.useCase = useCase;
            this.itemCount = itemCount;
            this.available = true;
        }

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getComplexity() { return complexity; }
        public void setComplexity(String complexity) { this.complexity = complexity; }
        public String getUseCase() { return useCase; }
        public void setUseCase(String useCase) { this.useCase = useCase; }
        public int getItemCount() { return itemCount; }
        public void setItemCount(int itemCount) { this.itemCount = itemCount; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean available) { this.available = available; }
    }

    public DataStructureSummaryDTO() {
        this.structures = new HashMap<>();
    }

    public void addStructure(String key, DataStructureInfo info) {
        structures.put(key, info);
    }

    public Map<String, DataStructureInfo> getStructures() {
        return structures;
    }

    public void setStructures(Map<String, DataStructureInfo> structures) {
        this.structures = structures;
    }
}
