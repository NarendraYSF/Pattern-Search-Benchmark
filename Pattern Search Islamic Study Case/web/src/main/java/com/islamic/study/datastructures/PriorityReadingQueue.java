package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.PriorityQueue;
import java.util.Comparator;

/**
 * Implementasi Priority Queue untuk smart reading plan
 * Use case: Prioritize ayats berdasarkan importance, difficulty, atau reading time
 */
public class PriorityReadingQueue {
    
    public enum PriorityType {
        BY_LENGTH,          // Prioritize shorter ayats first
        BY_IMPORTANCE,      // Based on themes/keywords
        BY_READING_TIME,    // Fastest to read first
        BY_JUZ_ORDER        // Sequential by Juz
    }

    private PriorityQueue<Ayat> queue;
    private PriorityType priorityType;

    public PriorityReadingQueue(PriorityType priorityType) {
        this.priorityType = priorityType;
        this.queue = new PriorityQueue<>(getComparator(priorityType));
    }

    /**
     * Get comparator berdasarkan priority type
     */
    private Comparator<Ayat> getComparator(PriorityType type) {
        switch (type) {
            case BY_LENGTH:
                return Comparator.comparingInt(Ayat::getWordCount);
            case BY_READING_TIME:
                return Comparator.comparingDouble(Ayat::getReadingTime);
            case BY_JUZ_ORDER:
                return Comparator.comparingInt(Ayat::getJuzNumber)
                        .thenComparingInt(Ayat::getPageNumber);
            case BY_IMPORTANCE:
                return (a1, a2) -> {
                    // Prioritize ayats dengan lebih banyak themes
                    int score1 = a1.getThemes().size() + a1.getKeywords().size();
                    int score2 = a2.getThemes().size() + a2.getKeywords().size();
                    return Integer.compare(score2, score1); // Higher score = higher priority
                };
            default:
                return Comparator.comparingInt(Ayat::getAyatNumber);
        }
    }

    /**
     * Enqueue ayat (O(log n))
     */
    public void enqueue(Ayat ayat) {
        queue.offer(ayat);
    }

    /**
     * Dequeue ayat dengan highest priority (O(log n))
     */
    public Ayat dequeue() {
        return queue.poll();
    }

    /**
     * Peek tanpa menghapus (O(1))
     */
    public Ayat peek() {
        return queue.peek();
    }

    /**
     * Get top N ayats dengan highest priority
     */
    public Ayat[] getTopN(int n) {
        Ayat[] result = new Ayat[Math.min(n, queue.size())];
        PriorityQueue<Ayat> temp = new PriorityQueue<>(queue);
        
        for (int i = 0; i < result.length; i++) {
            result[i] = temp.poll();
        }
        return result;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void clear() {
        queue.clear();
    }

    public PriorityType getPriorityType() {
        return priorityType;
    }

    @Override
    public String toString() {
        return String.format("Priority Queue (%s): %d ayats",
                priorityType, size());
    }
}
