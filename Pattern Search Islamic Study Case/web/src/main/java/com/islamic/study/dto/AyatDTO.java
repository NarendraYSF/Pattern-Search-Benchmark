package com.islamic.study.dto;

import java.util.List;

/**
 * Data Transfer Object untuk Ayat
 */
public class AyatDTO {
    private int surahNumber;
    private int ayatNumber;
    private String arabicText;
    private String transliteration;
    private String translation;
    private String reference;
    private int juzNumber;
    private int pageNumber;
    private int hizbNumber;
    private String manzilNumber;
    private boolean hasSajdah;
    private String sajdahType;
    private List<String> themes;
    private List<String> keywords;
    private String historicalContext;
    private String tafsirReference;
    private int wordCount;
    private int letterCount;
    private double readingTime;

    // Getters and Setters
    public int getSurahNumber() {
        return surahNumber;
    }

    public void setSurahNumber(int surahNumber) {
        this.surahNumber = surahNumber;
    }

    public int getAyatNumber() {
        return ayatNumber;
    }

    public void setAyatNumber(int ayatNumber) {
        this.ayatNumber = ayatNumber;
    }

    public String getArabicText() {
        return arabicText;
    }

    public void setArabicText(String arabicText) {
        this.arabicText = arabicText;
    }

    public String getTransliteration() {
        return transliteration;
    }

    public void setTransliteration(String transliteration) {
        this.transliteration = transliteration;
    }

    public String getTranslation() {
        return translation;
    }

    public void setTranslation(String translation) {
        this.translation = translation;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public int getJuzNumber() {
        return juzNumber;
    }

    public void setJuzNumber(int juzNumber) {
        this.juzNumber = juzNumber;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public int getHizbNumber() {
        return hizbNumber;
    }

    public void setHizbNumber(int hizbNumber) {
        this.hizbNumber = hizbNumber;
    }

    public String getManzilNumber() {
        return manzilNumber;
    }

    public void setManzilNumber(String manzilNumber) {
        this.manzilNumber = manzilNumber;
    }

    public boolean isHasSajdah() {
        return hasSajdah;
    }

    public void setHasSajdah(boolean hasSajdah) {
        this.hasSajdah = hasSajdah;
    }

    public String getSajdahType() {
        return sajdahType;
    }

    public void setSajdahType(String sajdahType) {
        this.sajdahType = sajdahType;
    }

    public List<String> getThemes() {
        return themes;
    }

    public void setThemes(List<String> themes) {
        this.themes = themes;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public String getHistoricalContext() {
        return historicalContext;
    }

    public void setHistoricalContext(String historicalContext) {
        this.historicalContext = historicalContext;
    }

    public String getTafsirReference() {
        return tafsirReference;
    }

    public void setTafsirReference(String tafsirReference) {
        this.tafsirReference = tafsirReference;
    }

    public int getWordCount() {
        return wordCount;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public int getLetterCount() {
        return letterCount;
    }

    public void setLetterCount(int letterCount) {
        this.letterCount = letterCount;
    }

    public double getReadingTime() {
        return readingTime;
    }

    public void setReadingTime(double readingTime) {
        this.readingTime = readingTime;
    }
}
