package algorithms;

import java.util.*;

/**
 * Aho-Corasick Algorithm implementation for multiple pattern matching
 * Efficient for searching multiple patterns simultaneously
 * Time Complexity: O(n + m + z) where n=text length, m=total pattern length, z=matches
 */
public class AhoCorasickAlgorithm {
    
    private static final int ALPHABET_SIZE = 256;
    
    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        TrieNode failureLink = null;
        List<String> output = new ArrayList<>();
        
        public TrieNode() {}
    }
    
    private TrieNode root;
    
    public AhoCorasickAlgorithm() {
        this.root = new TrieNode();
    }
    
    /**
     * Build the trie with given patterns
     */
    public void buildTrie(String[] patterns) {
        // Build the basic trie
        for (String pattern : patterns) {
            TrieNode current = root;
            for (char c : pattern.toLowerCase().toCharArray()) {
                current = current.children.computeIfAbsent(c, k -> new TrieNode());
            }
            current.output.add(pattern);
        }
        
        // Build failure links using BFS
        buildFailureLinks();
    }
    
    /**
     * Build failure links for the trie using BFS
     */
    private void buildFailureLinks() {
        Queue<TrieNode> queue = new LinkedList<>();
        
        // Initialize first level failure links
        for (TrieNode child : root.children.values()) {
            child.failureLink = root;
            queue.offer(child);
        }
        
        // BFS to build remaining failure links
        while (!queue.isEmpty()) {
            TrieNode current = queue.poll();
            
            for (Map.Entry<Character, TrieNode> entry : current.children.entrySet()) {
                char c = entry.getKey();
                TrieNode child = entry.getValue();
                queue.offer(child);
                
                // Find failure link
                TrieNode failNode = current.failureLink;
                while (failNode != null && !failNode.children.containsKey(c)) {
                    failNode = failNode.failureLink;
                }
                
                if (failNode != null) {
                    child.failureLink = failNode.children.get(c);
                } else {
                    child.failureLink = root;
                }
                
                // Merge output
                if (child.failureLink != null) {
                    child.output.addAll(child.failureLink.output);
                }
            }
        }
    }
    
    /**
     * Search for all patterns in the text
     */
    public List<PatternMatch> search(String text) {
        List<PatternMatch> matches = new ArrayList<>();
        TrieNode current = root;
        
        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            
            // Follow failure links if needed
            while (current != root && !current.children.containsKey(c)) {
                current = current.failureLink;
            }
            
            // Move to next state
            if (current.children.containsKey(c)) {
                current = current.children.get(c);
            }
            
            // Report all matches at current position
            for (String pattern : current.output) {
                matches.add(new PatternMatch(pattern, i - pattern.length() + 1));
            }
        }
        
        return matches;
    }
    
    /**
     * Class to represent a pattern match
     */
    public static class PatternMatch {
        public String pattern;
        public int position;
        
        public PatternMatch(String pattern, int position) {
            this.pattern = pattern;
            this.position = position;
        }
        
        @Override
        public String toString() {
            return String.format("Pattern '%s' found at position %d", pattern, position);
        }
    }
}

