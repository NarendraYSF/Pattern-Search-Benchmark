package com.islamic.study.dto;

import java.util.List;

/**
 * Data Transfer Object untuk Surah (detail lengkap)
 */
public class SurahDetailDTO {
    private int number;
    private String nameArabic;
    private String nameEnglish;
    private String meaning;
    private String revelationType;
    private int numberOfAyats;
    private int revelationOrder;
    private String revelationPlace;
    private List<String> alternateNames;
    private String primaryTheme;
    private List<String> subThemes;
    private int startJuz;
    private int endJuz;
    private int startPage;
    private int endPage;
    private int rukuCount;
    private int sajdahCount;
    private String keyMessage;
    private String historicalBackground;
    private List<String> famousAyats;
    private List<String> relatedSurahs;
    private int totalWords;
    private int totalLetters;
    private double estimatedReadingTime;
    private List<AyatDTO> ayats;

    // Getters and Setters
    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getNameArabic() {
        return nameArabic;
    }

    public void setNameArabic(String nameArabic) {
        this.nameArabic = nameArabic;
    }

    public String getNameEnglish() {
        return nameEnglish;
    }

    public void setNameEnglish(String nameEnglish) {
        this.nameEnglish = nameEnglish;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getRevelationType() {
        return revelationType;
    }

    public void setRevelationType(String revelationType) {
        this.revelationType = revelationType;
    }

    public int getNumberOfAyats() {
        return numberOfAyats;
    }

    public void setNumberOfAyats(int numberOfAyats) {
        this.numberOfAyats = numberOfAyats;
    }

    public int getRevelationOrder() {
        return revelationOrder;
    }

    public void setRevelationOrder(int revelationOrder) {
        this.revelationOrder = revelationOrder;
    }

    public String getRevelationPlace() {
        return revelationPlace;
    }

    public void setRevelationPlace(String revelationPlace) {
        this.revelationPlace = revelationPlace;
    }

    public List<String> getAlternateNames() {
        return alternateNames;
    }

    public void setAlternateNames(List<String> alternateNames) {
        this.alternateNames = alternateNames;
    }

    public String getPrimaryTheme() {
        return primaryTheme;
    }

    public void setPrimaryTheme(String primaryTheme) {
        this.primaryTheme = primaryTheme;
    }

    public List<String> getSubThemes() {
        return subThemes;
    }

    public void setSubThemes(List<String> subThemes) {
        this.subThemes = subThemes;
    }

    public int getStartJuz() {
        return startJuz;
    }

    public void setStartJuz(int startJuz) {
        this.startJuz = startJuz;
    }

    public int getEndJuz() {
        return endJuz;
    }

    public void setEndJuz(int endJuz) {
        this.endJuz = endJuz;
    }

    public int getStartPage() {
        return startPage;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
    }

    public int getEndPage() {
        return endPage;
    }

    public void setEndPage(int endPage) {
        this.endPage = endPage;
    }

    public int getRukuCount() {
        return rukuCount;
    }

    public void setRukuCount(int rukuCount) {
        this.rukuCount = rukuCount;
    }

    public int getSajdahCount() {
        return sajdahCount;
    }

    public void setSajdahCount(int sajdahCount) {
        this.sajdahCount = sajdahCount;
    }

    public String getKeyMessage() {
        return keyMessage;
    }

    public void setKeyMessage(String keyMessage) {
        this.keyMessage = keyMessage;
    }

    public String getHistoricalBackground() {
        return historicalBackground;
    }

    public void setHistoricalBackground(String historicalBackground) {
        this.historicalBackground = historicalBackground;
    }

    public List<String> getFamousAyats() {
        return famousAyats;
    }

    public void setFamousAyats(List<String> famousAyats) {
        this.famousAyats = famousAyats;
    }

    public List<String> getRelatedSurahs() {
        return relatedSurahs;
    }

    public void setRelatedSurahs(List<String> relatedSurahs) {
        this.relatedSurahs = relatedSurahs;
    }

    public int getTotalWords() {
        return totalWords;
    }

    public void setTotalWords(int totalWords) {
        this.totalWords = totalWords;
    }

    public int getTotalLetters() {
        return totalLetters;
    }

    public void setTotalLetters(int totalLetters) {
        this.totalLetters = totalLetters;
    }

    public double getEstimatedReadingTime() {
        return estimatedReadingTime;
    }

    public void setEstimatedReadingTime(double estimatedReadingTime) {
        this.estimatedReadingTime = estimatedReadingTime;
    }

    public List<AyatDTO> getAyats() {
        return ayats;
    }

    public void setAyats(List<AyatDTO> ayats) {
        this.ayats = ayats;
    }
}
