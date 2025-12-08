package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

/**
 * Demonstrasi struktur data QUEUE dalam konteks Al-Quran
 * Digunakan untuk reading queue (antrian bacaan)
 * FIFO: First In First Out
 */
public class QueueStructure {
    private Queue<Ayat> readingQueue;
    private int maxSize;

    public QueueStructure() {
        this(100);
    }

    public QueueStructure(int maxSize) {
        this.readingQueue = new LinkedList<>();
        this.maxSize = maxSize;
    }

    /**
     * Enqueue - Menambah ayat ke antrian bacaan
     * Time Complexity: O(1)
     */
    public boolean enqueue(Ayat ayat) {
        if (readingQueue.size() >= maxSize) {
            return false;
        }
        return readingQueue.offer(ayat);
    }

    /**
     * Dequeue - Mengambil dan menghapus ayat dari antrian
     * Time Complexity: O(1)
     */
    public Ayat dequeue() {
        return readingQueue.poll();
    }

    /**
     * Peek - Melihat ayat di depan antrian tanpa menghapus
     * Time Complexity: O(1)
     */
    public Ayat peek() {
        return readingQueue.peek();
    }

    /**
     * Menambahkan batch ayat (misalnya satu surah)
     */
    public void enqueueBatch(List<Ayat> ayats) {
        for (Ayat ayat : ayats) {
            if (!enqueue(ayat)) {
                break; // Stop if queue is full
            }
        }
    }

    /**
     * Process reading queue (simulasi membaca)
     * Returns list of processed ayats
     */
    public List<Ayat> processReadingQueue(int count) {
        List<Ayat> processed = new ArrayList<>();
        for (int i = 0; i < count && !isEmpty(); i++) {
            processed.add(dequeue());
        }
        return processed;
    }

    /**
     * Get remaining reading time
     */
    public double getRemainingReadingTime() {
        double totalTime = 0;
        for (Ayat ayat : readingQueue) {
            totalTime += ayat.getReadingTime();
        }
        return totalTime;
    }

    /**
     * Filter queue by theme (keeps only matching ayats)
     */
    public void filterByTheme(String theme) {
        Queue<Ayat> filtered = new LinkedList<>();
        while (!isEmpty()) {
            Ayat ayat = dequeue();
            if (ayat.getThemes().stream()
                .anyMatch(t -> t.equalsIgnoreCase(theme))) {
                filtered.offer(ayat);
            }
        }
        readingQueue = filtered;
    }

    // Utility methods
    public int size() {
        return readingQueue.size();
    }

    public boolean isEmpty() {
        return readingQueue.isEmpty();
    }

    public boolean isFull() {
        return readingQueue.size() >= maxSize;
    }

    public void clear() {
        readingQueue.clear();
    }

    public List<Ayat> toList() {
        return new ArrayList<>(readingQueue);
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "Queue Structure Analysis:\n" +
            "- Type: FIFO (First In First Out)\n" +
            "- Current Size: %d\n" +
            "- Max Capacity: %d\n" +
            "- Utilization: %.2f%%\n" +
            "- Remaining Reading Time: %.2f seconds\n" +
            "- Enqueue: O(1)\n" +
            "- Dequeue: O(1)\n" +
            "- Peek: O(1)\n" +
            "- Use Case: Reading queue, Sequential processing",
            size(), maxSize, (size() * 100.0 / maxSize),
            getRemainingReadingTime()
        );
    }
}
