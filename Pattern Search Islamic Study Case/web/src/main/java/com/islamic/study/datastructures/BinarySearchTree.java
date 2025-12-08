package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Binary Search Tree untuk Ayat
 * Use case: Sorted storage, range queries, in-order traversal
 * Sorted by: SurahNumber, then AyatNumber
 */
public class BinarySearchTree {
    
    private class TreeNode {
        Ayat data;
        TreeNode left;
        TreeNode right;

        TreeNode(Ayat data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private TreeNode root;
    private int size;

    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Insert ayat ke BST (O(log n) average, O(n) worst case)
     */
    public void insert(Ayat ayat) {
        root = insertHelper(root, ayat);
        size++;
    }

    private TreeNode insertHelper(TreeNode node, Ayat ayat) {
        if (node == null) {
            return new TreeNode(ayat);
        }

        int cmp = compare(ayat, node.data);
        if (cmp < 0) {
            node.left = insertHelper(node.left, ayat);
        } else if (cmp > 0) {
            node.right = insertHelper(node.right, ayat);
        }
        // If equal, tidak insert duplicate

        return node;
    }

    /**
     * Search ayat (O(log n) average)
     */
    public Ayat search(int surahNumber, int ayatNumber) {
        return searchHelper(root, surahNumber, ayatNumber);
    }

    private Ayat searchHelper(TreeNode node, int surahNumber, int ayatNumber) {
        if (node == null) {
            return null;
        }

        if (node.data.getSurahNumber() == surahNumber && 
            node.data.getAyatNumber() == ayatNumber) {
            return node.data;
        }

        Ayat temp = new Ayat(surahNumber, ayatNumber, "", "", "");
        int cmp = compare(temp, node.data);

        if (cmp < 0) {
            return searchHelper(node.left, surahNumber, ayatNumber);
        } else {
            return searchHelper(node.right, surahNumber, ayatNumber);
        }
    }

    /**
     * In-order traversal - returns sorted ayats (O(n))
     */
    public List<Ayat> inOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        inOrderHelper(root, result);
        return result;
    }

    private void inOrderHelper(TreeNode node, List<Ayat> result) {
        if (node != null) {
            inOrderHelper(node.left, result);
            result.add(node.data);
            inOrderHelper(node.right, result);
        }
    }

    /**
     * Pre-order traversal (O(n))
     */
    public List<Ayat> preOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        preOrderHelper(root, result);
        return result;
    }

    private void preOrderHelper(TreeNode node, List<Ayat> result) {
        if (node != null) {
            result.add(node.data);
            preOrderHelper(node.left, result);
            preOrderHelper(node.right, result);
        }
    }

    /**
     * Post-order traversal (O(n))
     */
    public List<Ayat> postOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        postOrderHelper(root, result);
        return result;
    }

    private void postOrderHelper(TreeNode node, List<Ayat> result) {
        if (node != null) {
            postOrderHelper(node.left, result);
            postOrderHelper(node.right, result);
            result.add(node.data);
        }
    }

    /**
     * Range query - get ayats dalam range tertentu
     */
    public List<Ayat> rangeQuery(int fromSurah, int fromAyat, int toSurah, int toAyat) {
        List<Ayat> result = new ArrayList<>();
        Ayat from = new Ayat(fromSurah, fromAyat, "", "", "");
        Ayat to = new Ayat(toSurah, toAyat, "", "", "");
        rangeQueryHelper(root, from, to, result);
        return result;
    }

    private void rangeQueryHelper(TreeNode node, Ayat from, Ayat to, List<Ayat> result) {
        if (node == null) {
            return;
        }

        if (compare(from, node.data) < 0) {
            rangeQueryHelper(node.left, from, to, result);
        }

        if (compare(from, node.data) <= 0 && compare(node.data, to) <= 0) {
            result.add(node.data);
        }

        if (compare(node.data, to) < 0) {
            rangeQueryHelper(node.right, from, to, result);
        }
    }

    /**
     * Get height of tree
     */
    public int getHeight() {
        return getHeightHelper(root);
    }

    private int getHeightHelper(TreeNode node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(getHeightHelper(node.left), getHeightHelper(node.right));
    }

    /**
     * Compare two ayats
     */
    private int compare(Ayat a1, Ayat a2) {
        if (a1.getSurahNumber() != a2.getSurahNumber()) {
            return Integer.compare(a1.getSurahNumber(), a2.getSurahNumber());
        }
        return Integer.compare(a1.getAyatNumber(), a2.getAyatNumber());
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }
}
