package com.islamic.study.dto;

/**
 * Request DTO untuk pencarian teks
 */
public class SearchRequestDTO {
    private String query;
    private String algorithm;  // kmp, boyer-moore, rabin-karp, aho-corasick, suffix-array
    private String searchIn;   // transliteration, translation, arabic

    // Getters and Setters
    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getSearchIn() {
        return searchIn;
    }

    public void setSearchIn(String searchIn) {
        this.searchIn = searchIn;
    }
}
