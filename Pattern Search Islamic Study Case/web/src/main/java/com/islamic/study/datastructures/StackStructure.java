package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

/**
 * Demonstrasi struktur data STACK dalam konteks Al-Quran
 * Digunakan untuk history navigation (undo/redo), backtracking
 * LIFO: Last In First Out
 */
public class StackStructure {
    private Stack<Ayat> readingHistory;
    private int maxSize;

    public StackStructure() {
        this(100);
    }

    public StackStructure(int maxSize) {
        this.readingHistory = new Stack<>();
        this.maxSize = maxSize;
    }

    /**
     * Push - Menambah ayat ke history
     * Time Complexity: O(1)
     */
    public boolean push(Ayat ayat) {
        if (readingHistory.size() >= maxSize) {
            return false;
        }
        readingHistory.push(ayat);
        return true;
    }

    /**
     * Pop - Mengambil dan menghapus ayat terakhir dari history
     * Time Complexity: O(1)
     */
    public Ayat pop() {
        if (isEmpty()) {
            return null;
        }
        return readingHistory.pop();
    }

    /**
     * Peek - Melihat ayat terakhir tanpa menghapus
     * Time Complexity: O(1)
     */
    public Ayat peek() {
        if (isEmpty()) {
            return null;
        }
        return readingHistory.peek();
    }

    /**
     * Get last N items from history
     */
    public List<Ayat> getLastN(int n) {
        List<Ayat> result = new ArrayList<>();
        int count = Math.min(n, size());
        
        for (int i = size() - 1; i >= size() - count; i--) {
            result.add(readingHistory.get(i));
        }
        
        return result;
    }

    /**
     * Undo - kembali ke ayat sebelumnya
     */
    public Ayat undo() {
        return pop();
    }

    /**
     * Clear history before certain point
     */
    public void clearBefore(int count) {
        while (size() > count && !isEmpty()) {
            readingHistory.remove(0);
        }
    }

    /**
     * Find in history
     */
    public Ayat findInHistory(String reference) {
        for (Ayat ayat : readingHistory) {
            if (ayat.getReference().equals(reference)) {
                return ayat;
            }
        }
        return null;
    }

    /**
     * Get reading statistics from history
     */
    public HistoryStats getHistoryStats() {
        int totalWords = 0;
        double totalTime = 0;
        List<String> themes = new ArrayList<>();
        
        for (Ayat ayat : readingHistory) {
            totalWords += ayat.getWordCount();
            totalTime += ayat.getReadingTime();
            
            for (String theme : ayat.getThemes()) {
                if (!themes.contains(theme)) {
                    themes.add(theme);
                }
            }
        }
        
        return new HistoryStats(size(), totalWords, totalTime, themes);
    }

    /**
     * Inner class untuk history statistics
     */
    public static class HistoryStats {
        public int ayatsRead;
        public int totalWords;
        public double totalTime;
        public List<String> uniqueThemes;

        public HistoryStats(int ayatsRead, int totalWords, double totalTime, List<String> uniqueThemes) {
            this.ayatsRead = ayatsRead;
            this.totalWords = totalWords;
            this.totalTime = totalTime;
            this.uniqueThemes = uniqueThemes;
        }

        @Override
        public String toString() {
            return String.format(
                "History Stats:\n" +
                "- Ayats Read: %d\n" +
                "- Total Words: %d\n" +
                "- Total Time: %.2f seconds\n" +
                "- Unique Themes: %d (%s)",
                ayatsRead, totalWords, totalTime,
                uniqueThemes.size(), String.join(", ", uniqueThemes)
            );
        }
    }

    // Utility methods
    public int size() {
        return readingHistory.size();
    }

    public boolean isEmpty() {
        return readingHistory.isEmpty();
    }

    public boolean isFull() {
        return readingHistory.size() >= maxSize;
    }

    public void clear() {
        readingHistory.clear();
    }

    public List<Ayat> toList() {
        return new ArrayList<>(readingHistory);
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        HistoryStats stats = getHistoryStats();
        return String.format(
            "Stack Structure Analysis:\n" +
            "- Type: LIFO (Last In First Out)\n" +
            "- Current Size: %d\n" +
            "- Max Capacity: %d\n" +
            "- Utilization: %.2f%%\n" +
            "- Ayats in History: %d\n" +
            "- Total Words Read: %d\n" +
            "- Total Time: %.2f seconds\n" +
            "- Push: O(1)\n" +
            "- Pop: O(1)\n" +
            "- Peek: O(1)\n" +
            "- Use Case: Reading history, Undo/Redo, Backtracking",
            size(), maxSize, (size() * 100.0 / maxSize),
            stats.ayatsRead, stats.totalWords, stats.totalTime
        );
    }
}
