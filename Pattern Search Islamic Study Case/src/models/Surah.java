package models;

import java.util.ArrayList;
import java.util.List;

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
    private int numberOfAyahs;
    private List<Ayah> ayahs;

    public Surah(int number, String nameArabic, String nameEnglish, 
                 String meaning, String revelationType, int numberOfAyahs) {
        this.number = number;
        this.nameArabic = nameArabic;
        this.nameEnglish = nameEnglish;
        this.meaning = meaning;
        this.revelationType = revelationType;
        this.numberOfAyahs = numberOfAyahs;
        this.ayahs = new ArrayList<>();
    }

    public void addAyah(Ayah ayah) {
        this.ayahs.add(ayah);
    }

    // Getters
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

    public int getNumberOfAyahs() {
        return numberOfAyahs;
    }

    public List<Ayah> getAyahs() {
        return ayahs;
    }

    public Ayah getAyah(int ayahNumber) {
        if (ayahNumber > 0 && ayahNumber <= ayahs.size()) {
            return ayahs.get(ayahNumber - 1);
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("%d. %s (%s) - %s [%s] - %d ayat",
                number, nameArabic, nameEnglish, meaning, 
                revelationType, numberOfAyahs);
    }
}

