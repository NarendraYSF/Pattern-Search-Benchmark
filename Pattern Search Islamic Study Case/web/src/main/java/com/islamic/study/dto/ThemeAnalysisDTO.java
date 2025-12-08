package com.islamic.study.dto;

import java.util.List;

/**
 * DTO untuk analisis tematik
 */
public class ThemeAnalysisDTO {
    private List<ThemeCount> topThemes;
    private List<KeywordCount> topKeywords;

    // Nested classes
    public static class ThemeCount {
        private String theme;
        private int count;

        public ThemeCount(String theme, int count) {
            this.theme = theme;
            this.count = count;
        }

        public String getTheme() {
            return theme;
        }

        public void setTheme(String theme) {
            this.theme = theme;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }
    }

    public static class KeywordCount {
        private String keyword;
        private int count;

        public KeywordCount(String keyword, int count) {
            this.keyword = keyword;
            this.count = count;
        }

        public String getKeyword() {
            return keyword;
        }

        public void setKeyword(String keyword) {
            this.keyword = keyword;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }
    }

    // Getters and Setters
    public List<ThemeCount> getTopThemes() {
        return topThemes;
    }

    public void setTopThemes(List<ThemeCount> topThemes) {
        this.topThemes = topThemes;
    }

    public List<KeywordCount> getTopKeywords() {
        return topKeywords;
    }

    public void setTopKeywords(List<KeywordCount> topKeywords) {
        this.topKeywords = topKeywords;
    }
}
