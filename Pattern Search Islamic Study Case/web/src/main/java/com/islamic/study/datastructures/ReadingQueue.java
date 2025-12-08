package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementasi Queue untuk Reading Plan
 * Use case: FIFO untuk rencana bacaan berurutan
 * Contoh: Queue untuk hafalan, queue untuk bacaan harian
 */
public class ReadingQueue {
    private Queue<Ayat> queue;
    private String planName;

    public ReadingQueue(String planName) {
        this.queue = new LinkedList<>();
        this.planName = planName;
    }

    /**
     * Enqueue: Tambah ayat ke rencana bacaan (O(1))
     */
    public void enqueue(Ayat ayat) {
        queue.offer(ayat);
    }

    /**
     * Dequeue: Ambil ayat berikutnya untuk dibaca (O(1))
     */
    public Ayat dequeue() {
        return queue.poll();
    }

    /**
     * Peek: Lihat ayat berikutnya tanpa menghapus (O(1))
     */
    public Ayat peek() {
        return queue.peek();
    }

    /**
     * Check apakah queue kosong
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    /**
     * Get jumlah ayat yang tersisa
     */
    public int getRemainingCount() {
        return queue.size();
    }

    /**
     * Clear semua rencana bacaan
     */
    public void clear() {
        queue.clear();
    }

    /**
     * Enqueue multiple ayats
     */
    public void enqueueAll(Ayat[] ayats) {
        for (Ayat ayat : ayats) {
            if (ayat != null) {
                enqueue(ayat);
            }
        }
    }

    /**
     * Get estimasi waktu baca total
     */
    public double getTotalReadingTime() {
        double total = 0;
        for (Ayat ayat : queue) {
            total += ayat.getReadingTime();
        }
        return total;
    }

    /**
     * Get all ayats in queue (without removing them)
     */
    public Ayat[] toArray() {
        return queue.toArray(new Ayat[0]);
    }

    public String getPlanName() {
        return planName;
    }

    @Override
    public String toString() {
        return String.format("Reading Plan '%s': %d ayats remaining (%.1f minutes)",
                planName, getRemainingCount(), getTotalReadingTime() / 60.0);
    }
}
