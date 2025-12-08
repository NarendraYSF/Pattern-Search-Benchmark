package com.islamic.study.dto;

/**
 * Data Transfer Object untuk Surah (summary)
 */
public class SurahDTO {
    private int number;
    private String nameArabic;
    private String nameEnglish;
    private String meaning;
    private String revelationType;
    private int numberOfAyats;
    private int revelationOrder;
    private String primaryTheme;
    private int startJuz;
    private int endJuz;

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

    public String getPrimaryTheme() {
        return primaryTheme;
    }

    public void setPrimaryTheme(String primaryTheme) {
        this.primaryTheme = primaryTheme;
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
}
