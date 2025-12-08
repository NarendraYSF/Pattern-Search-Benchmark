package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.Stack;

/**
 * Implementasi Stack untuk Search/Reading History
 * Use case: LIFO untuk undo/redo, navigation history
 */
public class HistoryStack {
    private Stack<Ayat> history;
    private Stack<Ayat> future; // Untuk redo functionality
    private int maxSize;

    public HistoryStack(int maxSize) {
        this.history = new Stack<>();
        this.future = new Stack<>();
        this.maxSize = maxSize;
    }

    /**
     * Push: Tambah ayat ke history (O(1))
     */
    public void push(Ayat ayat) {
        if (history.size() >= maxSize) {
            // Remove oldest entry
            history.remove(0);
        }
        history.push(ayat);
        future.clear(); // Clear future ketika ada aksi baru
    }

    /**
     * Pop: Kembali ke ayat sebelumnya (Undo) (O(1))
     */
    public Ayat pop() {
        if (history.isEmpty()) {
            return null;
        }
        Ayat ayat = history.pop();
        future.push(ayat);
        return ayat;
    }

    /**
     * Peek: Lihat ayat terakhir tanpa menghapus (O(1))
     */
    public Ayat peek() {
        return history.isEmpty() ? null : history.peek();
    }

    /**
     * Redo: Kembali ke ayat berikutnya (O(1))
     */
    public Ayat redo() {
        if (future.isEmpty()) {
            return null;
        }
        Ayat ayat = future.pop();
        history.push(ayat);
        return ayat;
    }

    /**
     * Check apakah bisa undo
     */
    public boolean canUndo() {
        return !history.isEmpty();
    }

    /**
     * Check apakah bisa redo
     */
    public boolean canRedo() {
        return !future.isEmpty();
    }

    /**
     * Get all history as array (newest first)
     */
    public Ayat[] getHistory() {
        return history.toArray(new Ayat[0]);
    }

    /**
     * Clear all history
     */
    public void clear() {
        history.clear();
        future.clear();
    }

    public int size() {
        return history.size();
    }

    @Override
    public String toString() {
        return String.format("History: %d items (can undo: %b, can redo: %b)",
                size(), canUndo(), canRedo());
    }
}
