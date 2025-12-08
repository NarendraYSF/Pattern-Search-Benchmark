package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrasi struktur data ARRAY dalam konteks Al-Quran
 * Menggunakan array untuk menyimpan dan mengakses data ayat
 */
public class ArrayStructure {
    private Ayat[] ayatArray;
    private int size;
    private int capacity;

    /**
     * Constructor dengan kapasitas default
     */
    public ArrayStructure() {
        this(100);
    }

    /**
     * Constructor dengan kapasitas custom
     */
    public ArrayStructure(int capacity) {
        this.capacity = capacity;
        this.ayatArray = new Ayat[capacity];
        this.size = 0;
    }

    /**
     * Menambah ayat ke array
     * Time Complexity: O(1) atau O(n) jika perlu resize
     */
    public void add(Ayat ayat) {
        if (size >= capacity) {
            resize();
        }
        ayatArray[size++] = ayat;
    }

    /**
     * Mendapatkan ayat pada index tertentu
     * Time Complexity: O(1)
     */
    public Ayat get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return ayatArray[index];
    }

    /**
     * Mencari ayat berdasarkan surah dan nomor ayat
     * Time Complexity: O(n)
     */
    public Ayat search(int surahNumber, int ayatNumber) {
        for (int i = 0; i < size; i++) {
            if (ayatArray[i].getSurahNumber() == surahNumber &&
                ayatArray[i].getAyatNumber() == ayatNumber) {
                return ayatArray[i];
            }
        }
        return null;
    }

    /**
     * Mencari semua ayat dalam Juz tertentu
     * Time Complexity: O(n)
     */
    public List<Ayat> searchByJuz(int juzNumber) {
        List<Ayat> results = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (ayatArray[i].getJuzNumber() == juzNumber) {
                results.add(ayatArray[i]);
            }
        }
        return results;
    }

    /**
     * Sort array berdasarkan nomor surah dan ayat
     * Time Complexity: O(n log n) - Quick Sort
     */
    public void sort() {
        quickSort(0, size - 1);
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        Ayat pivot = ayatArray[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compareAyat(ayatArray[j], pivot) < 0) {
                i++;
                swap(i, j);
            }
        }
        swap(i + 1, high);
        return i + 1;
    }

    private int compareAyat(Ayat a1, Ayat a2) {
        if (a1.getSurahNumber() != a2.getSurahNumber()) {
            return a1.getSurahNumber() - a2.getSurahNumber();
        }
        return a1.getAyatNumber() - a2.getAyatNumber();
    }

    private void swap(int i, int j) {
        Ayat temp = ayatArray[i];
        ayatArray[i] = ayatArray[j];
        ayatArray[j] = temp;
    }

    /**
     * Resize array ketika penuh
     * Time Complexity: O(n)
     */
    private void resize() {
        capacity *= 2;
        Ayat[] newArray = new Ayat[capacity];
        System.arraycopy(ayatArray, 0, newArray, 0, size);
        ayatArray = newArray;
    }

    /**
     * Binary Search (array harus sudah di-sort)
     * Time Complexity: O(log n)
     */
    public Ayat binarySearch(int surahNumber, int ayatNumber) {
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Ayat midAyat = ayatArray[mid];

            if (midAyat.getSurahNumber() == surahNumber &&
                midAyat.getAyatNumber() == ayatNumber) {
                return midAyat;
            }

            if (compareAyat(midAyat, new Ayat(surahNumber, ayatNumber, "", "", "")) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    // Utility methods
    public int size() {
        return size;
    }

    public int capacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        ayatArray = new Ayat[capacity];
        size = 0;
    }

    /**
     * Convert to List
     */
    public List<Ayat> toList() {
        List<Ayat> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(ayatArray[i]);
        }
        return list;
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "Array Structure Analysis:\n" +
            "- Size: %d\n" +
            "- Capacity: %d\n" +
            "- Utilization: %.2f%%\n" +
            "- Memory: %d bytes\n" +
            "- Access Time: O(1)\n" +
            "- Search Time: O(n)\n" +
            "- Insert Time: O(1) amortized",
            size, capacity, (size * 100.0 / capacity),
            capacity * 8 // rough estimate
        );
    }
}
