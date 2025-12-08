package com.islamic.study.dto;

import java.util.List;

/**
 * Single search result DTO (extends AyatDTO)
 */
public class SearchResultDTO extends AyatDTO {
    private int position;       // Position where pattern was found
    private String matchedText; // The actual matched text

    // Getters and Setters
    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getMatchedText() {
        return matchedText;
    }

    public void setMatchedText(String matchedText) {
        this.matchedText = matchedText;
    }
}
