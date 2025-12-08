package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;

/**
 * Implementasi Array untuk menyimpan Ayat
 * Use case: Fast random access untuk membaca ayat berdasarkan index
 */
public class AyatArray {
    private Ayat[] ayats;
    private int size;
    private int capacity;

    public AyatArray(int initialCapacity) {
        this.capacity = initialCapacity;
        this.ayats = new Ayat[capacity];
        this.size = 0;
    }

    /**
     * Menambah ayat ke array (O(1) average, O(n) jika perlu resize)
     */
    public void add(Ayat ayat) {
        if (size == capacity) {
            resize();
        }
        ayats[size++] = ayat;
    }

    /**
     * Get ayat by index (O(1))
     */
    public Ayat get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return ayats[index];
    }

    /**
     * Binary search untuk mencari ayat berdasarkan nomor (O(log n))
     * Asumsi: array sudah sorted berdasarkan ayatNumber
     */
    public int binarySearch(int ayatNumber) {
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midValue = ayats[mid].getAyatNumber();

            if (midValue == ayatNumber) {
                return mid;
            } else if (midValue < ayatNumber) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Resize array ketika penuh
     */
    private void resize() {
        capacity *= 2;
        Ayat[] newArray = new Ayat[capacity];
        System.arraycopy(ayats, 0, newArray, 0, size);
        ayats = newArray;
    }

    public int size() {
        return size;
    }

    public Ayat[] toArray() {
        Ayat[] result = new Ayat[size];
        System.arraycopy(ayats, 0, result, 0, size);
        return result;
    }
}
