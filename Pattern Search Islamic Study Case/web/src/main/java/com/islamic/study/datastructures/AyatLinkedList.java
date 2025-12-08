package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;

/**
 * Implementasi Linked List untuk menyimpan Ayat
 * Use case: Sequential reading, efficient insertion/deletion
 */
public class AyatLinkedList {
    
    private class Node {
        Ayat data;
        Node next;
        Node prev;

        Node(Ayat data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public AyatLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Tambah ayat di akhir (O(1))
     */
    public void addLast(Ayat ayat) {
        Node newNode = new Node(ayat);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    /**
     * Tambah ayat di awal (O(1))
     */
    public void addFirst(Ayat ayat) {
        Node newNode = new Node(ayat);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Get ayat berdasarkan index (O(n))
     */
    public Ayat get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Hapus ayat pertama (O(1))
     */
    public Ayat removeFirst() {
        if (head == null) {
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
     * Reverse linked list untuk bacaan terbalik
     */
    public void reverse() {
        Node current = head;
        Node temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
