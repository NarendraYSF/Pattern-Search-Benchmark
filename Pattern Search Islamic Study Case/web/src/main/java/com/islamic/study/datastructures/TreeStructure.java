package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrasi struktur data TREE dalam konteks Al-Quran
 * Binary Search Tree untuk pencarian cepat ayat
 * Hierarchy: Quran -> Juz -> Surah -> Ayat
 */
public class TreeStructure {

    private TreeNode root;
    private int size;

    /**
     * Tree Node class
     */
    private static class TreeNode {
        Ayat data;
        TreeNode left;
        TreeNode right;
        int key; // key untuk sorting (surah * 1000 + ayat)

        TreeNode(Ayat data) {
            this.data = data;
            this.key = data.getSurahNumber() * 1000 + data.getAyatNumber();
            this.left = null;
            this.right = null;
        }
    }

    public TreeStructure() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Insert ayat ke BST
     * Time Complexity: O(log n) average, O(n) worst case
     */
    public void insert(Ayat ayat) {
        root = insertRec(root, ayat);
        size++;
    }

    private TreeNode insertRec(TreeNode root, Ayat ayat) {
        if (root == null) {
            return new TreeNode(ayat);
        }

        int key = ayat.getSurahNumber() * 1000 + ayat.getAyatNumber();
        
        if (key < root.key) {
            root.left = insertRec(root.left, ayat);
        } else if (key > root.key) {
            root.right = insertRec(root.right, ayat);
        }

        return root;
    }

    /**
     * Search ayat by surah and ayat number
     * Time Complexity: O(log n) average
     */
    public Ayat search(int surahNumber, int ayatNumber) {
        int key = surahNumber * 1000 + ayatNumber;
        return searchRec(root, key);
    }

    private Ayat searchRec(TreeNode root, int key) {
        if (root == null) {
            return null;
        }

        if (key == root.key) {
            return root.data;
        }

        if (key < root.key) {
            return searchRec(root.left, key);
        }

        return searchRec(root.right, key);
    }

    /**
     * In-order traversal (sorted order)
     * Time Complexity: O(n)
     */
    public List<Ayat> inOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(TreeNode root, List<Ayat> result) {
        if (root != null) {
            inOrderRec(root.left, result);
            result.add(root.data);
            inOrderRec(root.right, result);
        }
    }

    /**
     * Pre-order traversal
     * Time Complexity: O(n)
     */
    public List<Ayat> preOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        preOrderRec(root, result);
        return result;
    }

    private void preOrderRec(TreeNode root, List<Ayat> result) {
        if (root != null) {
            result.add(root.data);
            preOrderRec(root.left, result);
            preOrderRec(root.right, result);
        }
    }

    /**
     * Post-order traversal
     * Time Complexity: O(n)
     */
    public List<Ayat> postOrderTraversal() {
        List<Ayat> result = new ArrayList<>();
        postOrderRec(root, result);
        return result;
    }

    private void postOrderRec(TreeNode root, List<Ayat> result) {
        if (root != null) {
            postOrderRec(root.left, result);
            postOrderRec(root.right, result);
            result.add(root.data);
        }
    }

    /**
     * Find minimum (leftmost node)
     */
    public Ayat findMin() {
        if (root == null) return null;
        TreeNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    /**
     * Find maximum (rightmost node)
     */
    public Ayat findMax() {
        if (root == null) return null;
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /**
     * Get height of tree
     */
    public int getHeight() {
        return getHeightRec(root);
    }

    private int getHeightRec(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(getHeightRec(root.left), getHeightRec(root.right));
    }

    /**
     * Search by Juz (returns all ayats in that Juz)
     */
    public List<Ayat> searchByJuz(int juzNumber) {
        List<Ayat> results = new ArrayList<>();
        searchByJuzRec(root, juzNumber, results);
        return results;
    }

    private void searchByJuzRec(TreeNode root, int juzNumber, List<Ayat> results) {
        if (root != null) {
            searchByJuzRec(root.left, juzNumber, results);
            if (root.data.getJuzNumber() == juzNumber) {
                results.add(root.data);
            }
            searchByJuzRec(root.right, juzNumber, results);
        }
    }

    // Utility methods
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        return String.format(
            "Binary Search Tree Analysis:\n" +
            "- Type: BST (Binary Search Tree)\n" +
            "- Total Nodes: %d\n" +
            "- Height: %d\n" +
            "- Min Element: %s\n" +
            "- Max Element: %s\n" +
            "- Insert: O(log n) avg, O(n) worst\n" +
            "- Search: O(log n) avg, O(n) worst\n" +
            "- Delete: O(log n) avg\n" +
            "- Traversal: O(n)\n" +
            "- Use Case: Fast search, Sorted retrieval",
            size(), getHeight(),
            findMin() != null ? findMin().getReference() : "N/A",
            findMax() != null ? findMax().getReference() : "N/A"
        );
    }
}
