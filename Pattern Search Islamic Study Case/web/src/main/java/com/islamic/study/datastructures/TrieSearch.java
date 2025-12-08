package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.*;

/**
 * Implementasi Trie (Prefix Tree) untuk autocomplete dan prefix search
 * Use case: Autocomplete untuk search suggestions, fast prefix matching
 */
public class TrieSearch {
    
    private class TrieNode {
        Map<Character, TrieNode> children;
        List<Ayat> ayats; // Ayats yang mengandung word yang berakhir di node ini
        boolean isEndOfWord;

        TrieNode() {
            children = new HashMap<>();
            ayats = new ArrayList<>();
            isEndOfWord = false;
        }
    }

    private TrieNode root;

    public TrieSearch() {
        root = new TrieNode();
    }

    /**
     * Insert word ke trie dengan associated ayat
     */
    public void insert(String word, Ayat ayat) {
        TrieNode current = root;
        word = word.toLowerCase();

        for (char ch : word.toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }

        current.isEndOfWord = true;
        current.ayats.add(ayat);
    }

    /**
     * Search exact word (O(m) where m = word length)
     */
    public List<Ayat> search(String word) {
        TrieNode node = searchNode(word.toLowerCase());
        return node != null && node.isEndOfWord ? node.ayats : new ArrayList<>();
    }

    /**
     * Prefix search - mencari semua words dengan prefix tertentu
     */
    public List<String> getWordsWithPrefix(String prefix) {
        List<String> results = new ArrayList<>();
        TrieNode node = searchNode(prefix.toLowerCase());
        
        if (node != null) {
            collectWords(node, prefix.toLowerCase(), results);
        }
        return results;
    }

    /**
     * Autocomplete - suggest words berdasarkan prefix
     */
    public List<String> autocomplete(String prefix, int limit) {
        List<String> suggestions = getWordsWithPrefix(prefix);
        return suggestions.subList(0, Math.min(limit, suggestions.size()));
    }

    /**
     * Get ayats yang mengandung words dengan prefix tertentu
     */
    public List<Ayat> searchByPrefix(String prefix) {
        Set<Ayat> resultSet = new HashSet<>();
        TrieNode node = searchNode(prefix.toLowerCase());
        
        if (node != null) {
            collectAyats(node, resultSet);
        }
        return new ArrayList<>(resultSet);
    }

    /**
     * Helper: search node untuk prefix
     */
    private TrieNode searchNode(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return null;
            }
            current = current.children.get(ch);
        }
        return current;
    }

    /**
     * Helper: collect all words from node
     */
    private void collectWords(TrieNode node, String prefix, List<String> results) {
        if (node.isEndOfWord) {
            results.add(prefix);
        }

        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            collectWords(entry.getValue(), prefix + entry.getKey(), results);
        }
    }

    /**
     * Helper: collect all ayats from node and children
     */
    private void collectAyats(TrieNode node, Set<Ayat> results) {
        if (node.isEndOfWord) {
            results.addAll(node.ayats);
        }

        for (TrieNode child : node.children.values()) {
            collectAyats(child, results);
        }
    }

    /**
     * Build trie dari transliterasi ayat
     */
    public void buildFromAyat(Ayat ayat) {
        String[] words = ayat.getTransliteration().split("\\s+");
        for (String word : words) {
            // Clean word
            word = word.replaceAll("[^a-zA-Z']", "").toLowerCase();
            if (!word.isEmpty()) {
                insert(word, ayat);
            }
        }
    }

    /**
     * Get total words dalam trie
     */
    public int getWordCount() {
        return countWords(root);
    }

    private int countWords(TrieNode node) {
        int count = node.isEndOfWord ? 1 : 0;
        for (TrieNode child : node.children.values()) {
            count += countWords(child);
        }
        return count;
    }
}
