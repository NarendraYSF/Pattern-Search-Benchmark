package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrasi struktur data LINKED LIST dalam konteks Al-Quran
 * Doubly Linked List untuk navigasi maju-mundur antar ayat
 */
public class LinkedListStructure {

    private Node head;
    private Node tail;
    private int size;

    /**
     * Node class untuk Linked List
     */
    private static class Node {
        Ayat data;
        Node next;
        Node prev;

        Node(Ayat data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public LinkedListStructure() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Menambah ayat di akhir list
     * Time Complexity: O(1)
     */
    public void addLast(Ayat ayat) {
        Node newNode = new Node(ayat);
        
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    /**
     * Menambah ayat di awal list
     * Time Complexity: O(1)
     */
    public void addFirst(Ayat ayat) {
        Node newNode = new Node(ayat);
        
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Menghapus ayat pertama
     * Time Complexity: O(1)
     */
    public Ayat removeFirst() {
        if (isEmpty()) {
            return null;
        }
        
        Ayat data = head.data;
        head = head.next;
        
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        
        size--;
        return data;
    }

    /**
     * Menghapus ayat terakhir
     * Time Complexity: O(1)
     */
    public Ayat removeLast() {
        if (isEmpty()) {
            return null;
        }
        
        Ayat data = tail.data;
        tail = tail.prev;
        
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        
        size--;
        return data;
    }

    /**
     * Mendapatkan ayat pada index tertentu
     * Time Complexity: O(n)
     */
    public Ayat get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node current;
        // Optimize: start from head or tail depending on index
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        
        return current.data;
    }

    /**
     * Mencari ayat dengan reference
     * Time Complexity: O(n)
     */
    public Ayat search(String reference) {
        Node current = head;
        while (current != null) {
            if (current.data.getReference().equals(reference)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Traverse forward (dari awal ke akhir)
     */
    public List<Ayat> traverseForward() {
        List<Ayat> result = new ArrayList<>();
        Node current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    /**
     * Traverse backward (dari akhir ke awal)
     */
    public List<Ayat> traverseBackward() {
        List<Ayat> result = new ArrayList<>();
        Node current = tail;
        while (current != null) {
            result.add(current.data);
            current = current.prev;
        }
        return result;
    }

    /**
     * Filter berdasarkan tema
     * Time Complexity: O(n)
     */
    public List<Ayat> filterByTheme(String theme) {
        List<Ayat> results = new ArrayList<>();
        Node current = head;
        
        while (current != null) {
            if (current.data.getThemes().stream()
                .anyMatch(t -> t.equalsIgnoreCase(theme))) {
                results.add(current.data);
            }
            current = current.next;
        }
        
        return results;
    }

    // Utility methods
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public Ayat getFirst() {
        return isEmpty() ? null : head.data;
    }

    public Ayat getLast() {
        return isEmpty() ? null : tail.data;
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "Linked List Structure Analysis:\n" +
            "- Type: Doubly Linked List\n" +
            "- Size: %d nodes\n" +
            "- Memory: ~%d bytes\n" +
            "- Insert Front: O(1)\n" +
            "- Insert Back: O(1)\n" +
            "- Delete Front: O(1)\n" +
            "- Delete Back: O(1)\n" +
            "- Access: O(n)\n" +
            "- Search: O(n)\n" +
            "- Bidirectional: Yes",
            size, size * 24 // rough estimate (3 pointers per node)
        );
    }
}
