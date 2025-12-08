package com.islamic.study.dto;

/**
 * DTO untuk statistik keseluruhan
 */
public class StatisticsDTO {
    private int totalSurahs;
    private int totalAyats;
    private int totalWords;
    private int totalLetters;
    private double estimatedReadingTime;
    private int makkiSurahs;
    private int madaniSurahs;
    private int sajdahCount;

    // Getters and Setters
    public int getTotalSurahs() {
        return totalSurahs;
    }

    public void setTotalSurahs(int totalSurahs) {
        this.totalSurahs = totalSurahs;
    }

    public int getTotalAyats() {
        return totalAyats;
    }

    public void setTotalAyats(int totalAyats) {
        this.totalAyats = totalAyats;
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

    public int getMakkiSurahs() {
        return makkiSurahs;
    }

    public void setMakkiSurahs(int makkiSurahs) {
        this.makkiSurahs = makkiSurahs;
    }

    public int getMadaniSurahs() {
        return madaniSurahs;
    }

    public void setMadaniSurahs(int madaniSurahs) {
        this.madaniSurahs = madaniSurahs;
    }

    public int getSajdahCount() {
        return sajdahCount;
    }

    public void setSajdahCount(int sajdahCount) {
        this.sajdahCount = sajdahCount;
    }
}
