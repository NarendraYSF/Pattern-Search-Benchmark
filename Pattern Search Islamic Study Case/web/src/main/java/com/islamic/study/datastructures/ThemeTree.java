package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.*;

/**
 * Implementasi Tree untuk hierarchical theme organization
 * Use case: Organize themes in tree structure (parent-child relationships)
 * Example: 
 *   Faith
 *   ├── Tawhid
 *   │   ├── Oneness of Allah
 *   │   └── Divine Unity
 *   ├── Prayer
 *   └── Worship
 */
public class ThemeTree {
    
    public class ThemeNode {
        String theme;
        List<ThemeNode> children;
        List<Ayat> ayats;
        ThemeNode parent;

        public ThemeNode(String theme) {
            this.theme = theme;
            this.children = new ArrayList<>();
            this.ayats = new ArrayList<>();
            this.parent = null;
        }

        public void addChild(ThemeNode child) {
            child.parent = this;
            this.children.add(child);
        }

        public void addAyat(Ayat ayat) {
            this.ayats.add(ayat);
        }

        public int getTotalAyats() {
            int total = ayats.size();
            for (ThemeNode child : children) {
                total += child.getTotalAyats();
            }
            return total;
        }

        public int getDepth() {
            int depth = 0;
            ThemeNode current = this;
            while (current.parent != null) {
                depth++;
                current = current.parent;
            }
            return depth;
        }

        public List<Ayat> getAllAyats() {
            List<Ayat> all = new ArrayList<>(ayats);
            for (ThemeNode child : children) {
                all.addAll(child.getAllAyats());
            }
            return all;
        }

        @Override
        public String toString() {
            return String.format("%s (%d ayats direct, %d total)",
                    theme, ayats.size(), getTotalAyats());
        }
    }

    private ThemeNode root;

    public ThemeTree(String rootTheme) {
        this.root = new ThemeNode(rootTheme);
    }

    public ThemeNode getRoot() {
        return root;
    }

    /**
     * Depth-First Search untuk mencari node berdasarkan theme
     */
    public ThemeNode findNode(String theme) {
        return dfs(root, theme);
    }

    private ThemeNode dfs(ThemeNode node, String theme) {
        if (node.theme.equalsIgnoreCase(theme)) {
            return node;
        }

        for (ThemeNode child : node.children) {
            ThemeNode result = dfs(child, theme);
            if (result != null) {
                return result;
            }
        }
        return null;
    }

    /**
     * Breadth-First Search untuk traverse tree level by level
     */
    public List<ThemeNode> bfs() {
        List<ThemeNode> result = new ArrayList<>();
        Queue<ThemeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            ThemeNode current = queue.poll();
            result.add(current);
            queue.addAll(current.children);
        }
        return result;
    }

    /**
     * Get all themes at specific depth
     */
    public List<ThemeNode> getNodesAtDepth(int depth) {
        List<ThemeNode> result = new ArrayList<>();
        getNodesAtDepthHelper(root, depth, 0, result);
        return result;
    }

    private void getNodesAtDepthHelper(ThemeNode node, int targetDepth, 
                                       int currentDepth, List<ThemeNode> result) {
        if (currentDepth == targetDepth) {
            result.add(node);
            return;
        }

        for (ThemeNode child : node.children) {
            getNodesAtDepthHelper(child, targetDepth, currentDepth + 1, result);
        }
    }

    /**
     * Print tree structure
     */
    public void printTree() {
        printTreeHelper(root, "", true);
    }

    private void printTreeHelper(ThemeNode node, String prefix, boolean isLast) {
        System.out.println(prefix + (isLast ? "└── " : "├── ") + node);

        List<ThemeNode> children = node.children;
        for (int i = 0; i < children.size(); i++) {
            printTreeHelper(children.get(i), 
                          prefix + (isLast ? "    " : "│   "),
                          i == children.size() - 1);
        }
    }

    /**
     * Get tree height
     */
    public int getHeight() {
        return getHeightHelper(root);
    }

    private int getHeightHelper(ThemeNode node) {
        if (node.children.isEmpty()) {
            return 0;
        }

        int maxHeight = 0;
        for (ThemeNode child : node.children) {
            maxHeight = Math.max(maxHeight, getHeightHelper(child));
        }
        return 1 + maxHeight;
    }
}
