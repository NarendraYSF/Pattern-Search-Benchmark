package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import java.util.List;

/**
 * Implementasi Matrix untuk menyimpan Al-Quran
 * Rows = Surah (114), Columns = Ayat (max 286)
 * Use case: Quick access ke ayat tertentu, pattern analysis dalam matrix
 */
public class QuranMatrix {
    private Ayat[][] matrix;
    private int rows;    // Jumlah surah (114)
    private int maxCols; // Maksimal ayat per surah (286 untuk Al-Baqarah)

    public QuranMatrix(int numberOfSurahs, int maxAyatsPerSurah) {
        this.rows = numberOfSurahs;
        this.maxCols = maxAyatsPerSurah;
        this.matrix = new Ayat[rows][maxCols];
    }

    /**
     * Set ayat pada posisi [surah][ayat]
     */
    public void setAyat(int surahIndex, int ayatIndex, Ayat ayat) {
        if (surahIndex >= 0 && surahIndex < rows && 
            ayatIndex >= 0 && ayatIndex < maxCols) {
            matrix[surahIndex][ayatIndex] = ayat;
        }
    }

    /**
     * Get ayat dari posisi [surah][ayat] (O(1))
     */
    public Ayat getAyat(int surahIndex, int ayatIndex) {
        if (surahIndex >= 0 && surahIndex < rows && 
            ayatIndex >= 0 && ayatIndex < maxCols) {
            return matrix[surahIndex][ayatIndex];
        }
        return null;
    }

    /**
     * Load dari list of Surahs
     */
    public void loadFromSurahs(List<Surah> surahs) {
        for (Surah surah : surahs) {
            int surahIndex = surah.getNumber() - 1;
            List<Ayat> ayats = surah.getAyats();
            for (int i = 0; i < ayats.size(); i++) {
                setAyat(surahIndex, i, ayats.get(i));
            }
        }
    }

    /**
     * Transpose matrix (Experimental: reorganize by Juz instead of Surah)
     */
    public QuranMatrix transpose() {
        QuranMatrix transposed = new QuranMatrix(maxCols, rows);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < maxCols; j++) {
                if (matrix[i][j] != null) {
                    transposed.matrix[j][i] = matrix[i][j];
                }
            }
        }
        return transposed;
    }

    /**
     * Hitung total ayat yang ada
     */
    public int countTotalAyats() {
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < maxCols; j++) {
                if (matrix[i][j] != null) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Get all ayat dalam satu surah
     */
    public Ayat[] getSurahAyats(int surahIndex) {
        if (surahIndex < 0 || surahIndex >= rows) {
            return new Ayat[0];
        }

        // Count non-null ayats
        int count = 0;
        for (int j = 0; j < maxCols; j++) {
            if (matrix[surahIndex][j] != null) {
                count++;
            }
        }

        // Copy to result array
        Ayat[] result = new Ayat[count];
        int index = 0;
        for (int j = 0; j < maxCols; j++) {
            if (matrix[surahIndex][j] != null) {
                result[index++] = matrix[surahIndex][j];
            }
        }
        return result;
    }

    public int getRows() {
        return rows;
    }

    public int getMaxCols() {
        return maxCols;
    }
}
