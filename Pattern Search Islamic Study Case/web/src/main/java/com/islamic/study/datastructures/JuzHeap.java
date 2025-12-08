package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Min-Heap untuk Ayat berdasarkan Juz number
 * Use case: Always get ayat from earliest Juz, sequential reading plan
 */
public class JuzHeap {
    private List<Ayat> heap;

    public JuzHeap() {
        this.heap = new ArrayList<>();
    }

    /**
     * Insert ayat ke heap (O(log n))
     */
    public void insert(Ayat ayat) {
        heap.add(ayat);
        heapifyUp(heap.size() - 1);
    }

    /**
     * Extract minimum (ayat dengan Juz terkecil) (O(log n))
     */
    public Ayat extractMin() {
        if (heap.isEmpty()) {
            return null;
        }

        Ayat min = heap.get(0);
        Ayat last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return min;
    }

    /**
     * Peek minimum tanpa menghapus (O(1))
     */
    public Ayat peek() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    /**
     * Heapify up untuk maintain heap property
     */
    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (compare(heap.get(index), heap.get(parentIndex)) >= 0) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    /**
     * Heapify down untuk maintain heap property
     */
    private void heapifyDown(int index) {
        while (true) {
            int smallest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < heap.size() && compare(heap.get(left), heap.get(smallest)) < 0) {
                smallest = left;
            }

            if (right < heap.size() && compare(heap.get(right), heap.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

    /**
     * Compare two ayats berdasarkan Juz, then Page
     */
    private int compare(Ayat a1, Ayat a2) {
        if (a1.getJuzNumber() != a2.getJuzNumber()) {
            return Integer.compare(a1.getJuzNumber(), a2.getJuzNumber());
        }
        return Integer.compare(a1.getPageNumber(), a2.getPageNumber());
    }

    /**
     * Swap elements
     */
    private void swap(int i, int j) {
        Ayat temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * Heap sort - return sorted array
     */
    public Ayat[] heapSort() {
        Ayat[] sorted = new Ayat[heap.size()];
        JuzHeap tempHeap = new JuzHeap();
        tempHeap.heap = new ArrayList<>(this.heap);

        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = tempHeap.extractMin();
        }
        return sorted;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void clear() {
        heap.clear();
    }
}
