package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi HashMap untuk fast lookup Ayat
 * Use case: O(1) lookup berdasarkan reference (surah:ayat)
 */
public class AyatHashMap {
    private HashMap<String, Ayat> map;

    public AyatHashMap() {
        this.map = new HashMap<>();
    }

    /**
     * Put ayat dengan key = "surah:ayat" (O(1) average)
     */
    public void put(Ayat ayat) {
        String key = ayat.getReference();
        map.put(key, ayat);
    }

    /**
     * Get ayat berdasarkan reference (O(1) average)
     */
    public Ayat get(String reference) {
        return map.get(reference);
    }

    /**
     * Get ayat berdasarkan surah dan ayat number (O(1) average)
     */
    public Ayat get(int surahNumber, int ayatNumber) {
        String key = surahNumber + ":" + ayatNumber;
        return map.get(key);
    }

    /**
     * Check apakah ayat exists
     */
    public boolean contains(String reference) {
        return map.containsKey(reference);
    }

    /**
     * Get all ayats untuk suatu surah
     */
    public List<Ayat> getAyatsForSurah(int surahNumber) {
        List<Ayat> result = new ArrayList<>();
        for (Ayat ayat : map.values()) {
            if (ayat.getSurahNumber() == surahNumber) {
                result.add(ayat);
            }
        }
        return result;
    }

    /**
     * Get ayats yang memiliki theme tertentu
     */
    public List<Ayat> getAyatsByTheme(String theme) {
        List<Ayat> result = new ArrayList<>();
        for (Ayat ayat : map.values()) {
            if (ayat.getThemes().contains(theme)) {
                result.add(ayat);
            }
        }
        return result;
    }

    public int size() {
        return map.size();
    }

    public void clear() {
        map.clear();
    }

    /**
     * Get load factor (untuk performance analysis)
     */
    public double getLoadFactor() {
        return (double) map.size() / getBucketCount();
    }

    private int getBucketCount() {
        // Default capacity HashMap adalah 16
        int capacity = 16;
        while (capacity < map.size()) {
            capacity *= 2;
        }
        return capacity;
    }
}
