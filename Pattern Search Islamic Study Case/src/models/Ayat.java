package models;

/**
 * Representasi dari satu ayat dalam Al-Quran
 * Menyimpan informasi tentang surah, nomor ayat, dan teks ayat
 */
public class Ayat {
    private int surahNumber;
    private int ayahNumber;
    private String arabicText;
    private String transliteration;
    private String translation;

    public Ayat(int surahNumber, int ayahNumber, String arabicText, 
                String transliteration, String translation) {
        this.surahNumber = surahNumber;
        this.ayahNumber = ayahNumber;
        this.arabicText = arabicText;
        this.transliteration = transliteration;
        this.translation = translation;
    }

    // Getters
    public int getSurahNumber() {
        return surahNumber;
    }

    public int getAyahNumber() {
        return ayahNumber;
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

    /**
     * Mendapatkan referensi ayat dalam format "Surah:Ayat"
     */
    public String getReference() {
        return String.format("%d:%d", surahNumber, ayahNumber);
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
        return String.format("QS %d:%d\n%s\n%s\nTerjemahan: %s",
                surahNumber, ayahNumber, arabicText, transliteration, translation);
    }
}

