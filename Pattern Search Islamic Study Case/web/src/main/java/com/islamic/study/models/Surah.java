package com.islamic.study.models;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Representasi dari satu surah dalam Al-Quran
 * Menyimpan informasi tentang nama surah dan daftar ayat-ayatnya
 */
public class Surah {
    private int number;
    private String nameArabic;
    private String nameEnglish;
    private String meaning;
    private String revelationType; // Makkiyah atau Madaniyah
    private int numberOfAyats;
    private List<Ayat> ayats;
    
    // Enhanced data types
    private int revelationOrder;              // Chronological revelation order
    private String revelationPlace;           // Makkah, Madinah, or Mixed
    private List<String> alternateNames;      // Other names of the surah
    private String primaryTheme;              // Main theme/topic
    private List<String> subThemes;           // Secondary themes
    private String occasion;                  // Occasion of revelation
    private int startJuz;                     // Starting Juz number
    private int endJuz;                       // Ending Juz number
    private int startPage;                    // Starting page in Mushaf
    private int endPage;                      // Ending page in Mushaf
    private boolean hasBasmala;               // Whether it begins with Bismillah
    private int rukuCount;                    // Number of Ruku (sections)
    private int sajdahCount;                  // Number of sajdah verses
    private Map<String, Integer> letterFrequency;  // Letter frequency analysis
    private List<String> relatedSurahs;       // Related surahs
    private String audioUrlComplete;          // Complete surah audio
    private double estimatedReadingTime;      // Total reading time
    private int totalWords;                   // Total word count
    private int totalLetters;                 // Total letter count
    private List<String> famousAyats;         // Well-known verses
    private String historicalBackground;      // Historical context
    private String keyMessage;                // Central message

    public Surah(int number, String nameArabic, String nameEnglish, 
                 String meaning, String revelationType, int numberOfAyats) {
        this.number = number;
        this.nameArabic = nameArabic;
        this.nameEnglish = nameEnglish;
        this.meaning = meaning;
        this.revelationType = revelationType;
        this.numberOfAyats = numberOfAyats;
        this.ayats = new ArrayList<>();
        
        // Initialize enhanced data types
        this.alternateNames = new ArrayList<>();
        this.subThemes = new ArrayList<>();
        this.letterFrequency = new HashMap<>();
        this.relatedSurahs = new ArrayList<>();
        this.famousAyats = new ArrayList<>();
        this.hasBasmala = true; // Most surahs have Bismillah
        this.sajdahCount = 0;
        this.totalWords = 0;
        this.totalLetters = 0;
        this.estimatedReadingTime = 0.0;
    }

    public void addAyat(Ayat ayat) {
        this.ayats.add(ayat);
        // Update statistics
        this.totalWords += ayat.getWordCount();
        this.totalLetters += ayat.getLetterCount();
        this.estimatedReadingTime += ayat.getReadingTime();
        if (ayat.hasSajdah()) {
            this.sajdahCount++;
        }
    }

    // Getters for original fields
    public int getNumber() {
        return number;
    }

    public String getNameArabic() {
        return nameArabic;
    }

    public String getNameEnglish() {
        return nameEnglish;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getRevelationType() {
        return revelationType;
    }

    public int getNumberOfAyats() {
        return numberOfAyats;
    }

    public List<Ayat> getAyats() {
        return ayats;
    }

    public Ayat getAyat(int ayatNumber) {
        if (ayatNumber > 0 && ayatNumber <= ayats.size()) {
            return ayats.get(ayatNumber - 1);
        }
        return null;
    }
    
    // Getters for enhanced data types
    public int getRevelationOrder() {
        return revelationOrder;
    }
    
    public String getRevelationPlace() {
        return revelationPlace;
    }
    
    public List<String> getAlternateNames() {
        return new ArrayList<>(alternateNames);
    }
    
    public String getPrimaryTheme() {
        return primaryTheme;
    }
    
    public List<String> getSubThemes() {
        return new ArrayList<>(subThemes);
    }
    
    public String getOccasion() {
        return occasion;
    }
    
    public int getStartJuz() {
        return startJuz;
    }
    
    public int getEndJuz() {
        return endJuz;
    }
    
    public int getStartPage() {
        return startPage;
    }
    
    public int getEndPage() {
        return endPage;
    }
    
    public boolean hasBasmala() {
        return hasBasmala;
    }
    
    public int getRukuCount() {
        return rukuCount;
    }
    
    public int getSajdahCount() {
        return sajdahCount;
    }
    
    public Map<String, Integer> getLetterFrequency() {
        return new HashMap<>(letterFrequency);
    }
    
    public List<String> getRelatedSurahs() {
        return new ArrayList<>(relatedSurahs);
    }
    
    public String getAudioUrlComplete() {
        return audioUrlComplete;
    }
    
    public double getEstimatedReadingTime() {
        return estimatedReadingTime;
    }
    
    public int getTotalWords() {
        return totalWords;
    }
    
    public int getTotalLetters() {
        return totalLetters;
    }
    
    public List<String> getFamousAyats() {
        return new ArrayList<>(famousAyats);
    }
    
    public String getHistoricalBackground() {
        return historicalBackground;
    }
    
    public String getKeyMessage() {
        return keyMessage;
    }
    
    // Setters for enhanced data types
    public void setRevelationOrder(int revelationOrder) {
        this.revelationOrder = revelationOrder;
    }
    
    public void setRevelationPlace(String revelationPlace) {
        this.revelationPlace = revelationPlace;
    }
    
    public void addAlternateName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.alternateNames.add(name);
        }
    }
    
    public void setPrimaryTheme(String primaryTheme) {
        this.primaryTheme = primaryTheme;
    }
    
    public void addSubTheme(String theme) {
        if (theme != null && !theme.trim().isEmpty()) {
            this.subThemes.add(theme);
        }
    }
    
    public void setOccasion(String occasion) {
        this.occasion = occasion;
    }
    
    public void setJuzRange(int startJuz, int endJuz) {
        this.startJuz = startJuz;
        this.endJuz = endJuz;
    }
    
    public void setPageRange(int startPage, int endPage) {
        this.startPage = startPage;
        this.endPage = endPage;
    }
    
    public void setHasBasmala(boolean hasBasmala) {
        this.hasBasmala = hasBasmala;
    }
    
    public void setRukuCount(int rukuCount) {
        this.rukuCount = rukuCount;
    }
    
    public void addLetterFrequency(String letter, int frequency) {
        this.letterFrequency.put(letter, frequency);
    }
    
    public void addRelatedSurah(String surahName) {
        if (surahName != null && !surahName.trim().isEmpty()) {
            this.relatedSurahs.add(surahName);
        }
    }
    
    public void setAudioUrlComplete(String audioUrl) {
        this.audioUrlComplete = audioUrl;
    }
    
    public void addFamousAyat(String ayatReference) {
        if (ayatReference != null && !ayatReference.trim().isEmpty()) {
            this.famousAyats.add(ayatReference);
        }
    }
    
    public void setHistoricalBackground(String background) {
        this.historicalBackground = background;
    }
    
    public void setKeyMessage(String keyMessage) {
        this.keyMessage = keyMessage;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%d. %s (%s) - %s\n", 
                number, nameArabic, nameEnglish, meaning));
        sb.append(String.format("   Wahyu: %s", revelationType));
        
        if (revelationOrder > 0) {
            sb.append(String.format(" | Urutan ke-%d", revelationOrder));
        }
        
        sb.append(String.format("\n   %d ayat", numberOfAyats));
        
        if (rukuCount > 0) {
            sb.append(String.format(" | %d ruku", rukuCount));
        }
        
        if (sajdahCount > 0) {
            sb.append(String.format(" | %d sajdah", sajdahCount));
        }
        
        if (startJuz > 0) {
            if (startJuz == endJuz) {
                sb.append(String.format("\n   Juz: %d", startJuz));
            } else {
                sb.append(String.format("\n   Juz: %d-%d", startJuz, endJuz));
            }
        }
        
        if (startPage > 0) {
            sb.append(String.format(" | Halaman: %d-%d", startPage, endPage));
        }
        
        if (primaryTheme != null && !primaryTheme.isEmpty()) {
            sb.append(String.format("\n   Tema Utama: %s", primaryTheme));
        }
        
        if (!subThemes.isEmpty()) {
            sb.append(String.format("\n   Sub-tema: %s", String.join(", ", subThemes)));
        }
        
        if (totalWords > 0) {
            sb.append(String.format("\n   Statistik: %d kata, %d huruf, ~%.1f menit", 
                    totalWords, totalLetters, estimatedReadingTime / 60.0));
        }
        
        if (!famousAyats.isEmpty()) {
            sb.append(String.format("\n   Ayat Terkenal: %s", String.join(", ", famousAyats)));
        }
        
        return sb.toString();
    }
}
