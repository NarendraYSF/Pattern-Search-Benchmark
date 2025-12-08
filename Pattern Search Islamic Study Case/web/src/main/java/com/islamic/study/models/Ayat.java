package com.islamic.study.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Representasi dari satu ayat dalam Al-Quran
 * Menyimpan informasi tentang surah, nomor ayat, dan teks ayat
 */
public class Ayat {
    private int surahNumber;
    private int ayatNumber;
    private String arabicText;
    private String transliteration;
    private String translation;
    
    // Enhanced data types
    private int juzNumber;              // Juz (part) number (1-30)
    private int pageNumber;             // Page number in Mushaf
    private int hizbNumber;             // Hizb (quarter) number (1-60)
    private boolean hasSajdah;          // Whether verse requires prostration
    private String sajdahType;          // Type: "recommended" or "obligatory"
    private List<String> themes;        // Thematic tags
    private String historicalContext;   // Asbabun Nuzul
    private List<String> keywords;      // Key concepts
    private String tafsirReference;     // Reference to commentary
    private String audioUrl;            // URL to audio recitation
    private int wordCount;              // Number of words in Arabic text
    private int letterCount;            // Number of letters in Arabic text
    private double readingTime;         // Estimated reading time in seconds
    private String manzilNumber;        // Manzil (1-7) for weekly reading

    public Ayat(int surahNumber, int ayatNumber, String arabicText, 
                String transliteration, String translation) {
        this.surahNumber = surahNumber;
        this.ayatNumber = ayatNumber;
        this.arabicText = arabicText;
        this.transliteration = transliteration;
        this.translation = translation;
        
        // Initialize enhanced data types
        this.themes = new ArrayList<>();
        this.keywords = new ArrayList<>();
        this.hasSajdah = false;
        this.sajdahType = "none";
        this.historicalContext = "";
        this.tafsirReference = "";
        this.audioUrl = "";
        
        // Calculate word and letter counts
        this.wordCount = countWords(arabicText);
        this.letterCount = countLetters(arabicText);
        this.readingTime = calculateReadingTime(wordCount);
    }

    // Helper methods for calculations
    private int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        return text.trim().split("\\s+").length;
    }
    
    private int countLetters(String text) {
        if (text == null) {
            return 0;
        }
        return text.replaceAll("[^\\p{L}]", "").length();
    }
    
    private double calculateReadingTime(int words) {
        // Average reading speed: 2 words per second for Arabic
        return words / 2.0;
    }

    // Getters for original fields
    public int getSurahNumber() {
        return surahNumber;
    }

    public int getAyatNumber() {
        return ayatNumber;
    }

    public String getArabicText() {
        return arabicText;
    }

    public String getTransliteration() {
        return transliteration;
    }

    public String getTranslation() {
        return translation;
    }
    
    // Getters for enhanced data types
    public int getJuzNumber() {
        return juzNumber;
    }
    
    public int getPageNumber() {
        return pageNumber;
    }
    
    public int getHizbNumber() {
        return hizbNumber;
    }
    
    public boolean hasSajdah() {
        return hasSajdah;
    }
    
    public String getSajdahType() {
        return sajdahType;
    }
    
    public List<String> getThemes() {
        return new ArrayList<>(themes);
    }
    
    public String getHistoricalContext() {
        return historicalContext;
    }
    
    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }
    
    public String getTafsirReference() {
        return tafsirReference;
    }
    
    public String getAudioUrl() {
        return audioUrl;
    }
    
    public int getWordCount() {
        return wordCount;
    }
    
    public int getLetterCount() {
        return letterCount;
    }
    
    public double getReadingTime() {
        return readingTime;
    }
    
    public String getManzilNumber() {
        return manzilNumber;
    }
    
    // Setters for enhanced data types
    public void setJuzNumber(int juzNumber) {
        this.juzNumber = juzNumber;
    }
    
    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public void setHizbNumber(int hizbNumber) {
        this.hizbNumber = hizbNumber;
    }
    
    public void setSajdah(boolean hasSajdah, String sajdahType) {
        this.hasSajdah = hasSajdah;
        this.sajdahType = sajdahType;
    }
    
    public void addTheme(String theme) {
        if (theme != null && !theme.trim().isEmpty()) {
            this.themes.add(theme);
        }
    }
    
    public void setHistoricalContext(String context) {
        this.historicalContext = context;
    }
    
    public void addKeyword(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            this.keywords.add(keyword);
        }
    }
    
    public void setTafsirReference(String tafsirReference) {
        this.tafsirReference = tafsirReference;
    }
    
    public void setAudioUrl(String audioUrl) {
        this.audioUrl = audioUrl;
    }
    
    public void setManzilNumber(String manzilNumber) {
        this.manzilNumber = manzilNumber;
    }

    /**
     * Mendapatkan referensi ayat dalam format "Surah:Ayat"
     */
    public String getReference() {
        return String.format("%d:%d", surahNumber, ayatNumber);
    }
    
    // Alias methods for compatibility with advanced analytics
    public String getTextArabic() {
        return arabicText;
    }
    
    public String getTextTranslation() {
        return translation;
    }
    
    public String getSurahName() {
        return "Surah " + surahNumber;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("QS %d:%d (Juz %d, Page %d)\n", 
                surahNumber, ayatNumber, juzNumber, pageNumber));
        sb.append(arabicText).append("\n");
        sb.append(transliteration).append("\n");
        sb.append("Terjemahan: ").append(translation).append("\n");
        
        if (hasSajdah) {
            sb.append(String.format("⚠️ Sajdah (%s)\n", sajdahType));
        }
        
        if (!themes.isEmpty()) {
            sb.append("Tema: ").append(String.join(", ", themes)).append("\n");
        }
        
        if (!keywords.isEmpty()) {
            sb.append("Kata Kunci: ").append(String.join(", ", keywords)).append("\n");
        }
        
        sb.append(String.format("Statistik: %d kata, %d huruf, ~%.1f detik\n", 
                wordCount, letterCount, readingTime));
        
        return sb.toString();
    }
}
