package com.islamic.study.datastructures;

import com.islamic.study.models.Ayat;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrasi struktur data MATRIX dalam konteks Al-Quran
 * Digunakan untuk:
 * - Similarity matrix (kesamaan antar ayat)
 * - Co-occurrence matrix (kata yang muncul bersamaan)
 * - Adjacency matrix untuk graph representation
 */
public class MatrixStructure {

    private int[][] matrix;
    private int rows;
    private int cols;
    private String matrixType; // "similarity", "cooccurrence", "adjacency"

    /**
     * Constructor untuk matrix
     */
    public MatrixStructure(int rows, int cols, String matrixType) {
        this.rows = rows;
        this.cols = cols;
        this.matrixType = matrixType;
        this.matrix = new int[rows][cols];
    }

    /**
     * Set value pada posisi tertentu
     * Time Complexity: O(1)
     */
    public void set(int row, int col, int value) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            matrix[row][col] = value;
        }
    }

    /**
     * Get value dari posisi tertentu
     * Time Complexity: O(1)
     */
    public int get(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return matrix[row][col];
        }
        return 0;
    }

    /**
     * Build similarity matrix dari list ayat
     * Mengukur kesamaan berdasarkan tema dan keywords
     */
    public static MatrixStructure buildSimilarityMatrix(List<Ayat> ayats) {
        int n = ayats.size();
        MatrixStructure matrix = new MatrixStructure(n, n, "similarity");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    matrix.set(i, j, 100); // Self similarity = 100%
                } else {
                    int similarity = calculateSimilarity(ayats.get(i), ayats.get(j));
                    matrix.set(i, j, similarity);
                }
            }
        }

        return matrix;
    }

    /**
     * Calculate similarity score between two ayats
     */
    private static int calculateSimilarity(Ayat a1, Ayat a2) {
        int score = 0;

        // Same Juz: +10
        if (a1.getJuzNumber() == a2.getJuzNumber()) {
            score += 10;
        }

        // Same Surah: +20
        if (a1.getSurahNumber() == a2.getSurahNumber()) {
            score += 20;
        }

        // Common themes: +5 each
        for (String theme : a1.getThemes()) {
            if (a2.getThemes().contains(theme)) {
                score += 5;
            }
        }

        // Common keywords: +3 each
        for (String keyword : a1.getKeywords()) {
            if (a2.getKeywords().contains(keyword)) {
                score += 3;
            }
        }

        return Math.min(score, 100); // Cap at 100%
    }

    /**
     * Build co-occurrence matrix untuk keywords
     */
    public static MatrixStructure buildCoOccurrenceMatrix(List<String> keywords, List<Ayat> ayats) {
        int n = keywords.size();
        MatrixStructure matrix = new MatrixStructure(n, n, "cooccurrence");

        for (Ayat ayat : ayats) {
            List<String> ayatKeywords = ayat.getKeywords();
            
            for (int i = 0; i < n; i++) {
                if (ayatKeywords.contains(keywords.get(i))) {
                    for (int j = 0; j < n; j++) {
                        if (ayatKeywords.contains(keywords.get(j))) {
                            int current = matrix.get(i, j);
                            matrix.set(i, j, current + 1);
                        }
                    }
                }
            }
        }

        return matrix;
    }

    /**
     * Find most similar ayats to given ayat
     */
    public List<SimilarityResult> findMostSimilar(int ayatIndex, List<Ayat> ayats, int topN) {
        if (!"similarity".equals(matrixType)) {
            return new ArrayList<>();
        }

        List<SimilarityResult> results = new ArrayList<>();
        
        for (int i = 0; i < cols; i++) {
            if (i != ayatIndex) {
                int similarity = get(ayatIndex, i);
                results.add(new SimilarityResult(ayats.get(i), similarity));
            }
        }

        results.sort((r1, r2) -> Integer.compare(r2.score, r1.score));
        return results.subList(0, Math.min(topN, results.size()));
    }

    /**
     * Similarity result class
     */
    public static class SimilarityResult {
        public Ayat ayat;
        public int score;

        public SimilarityResult(Ayat ayat, int score) {
            this.ayat = ayat;
            this.score = score;
        }
    }

    /**
     * Matrix transpose
     * Time Complexity: O(rows * cols)
     */
    public MatrixStructure transpose() {
        MatrixStructure transposed = new MatrixStructure(cols, rows, matrixType);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed.set(j, i, matrix[i][j]);
            }
        }
        return transposed;
    }

    /**
     * Matrix multiplication
     * Time Complexity: O(n^3)
     */
    public MatrixStructure multiply(MatrixStructure other) {
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Matrix dimensions incompatible");
        }

        MatrixStructure result = new MatrixStructure(this.rows, other.cols, "product");
        
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                int sum = 0;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.get(i, k) * other.get(k, j);
                }
                result.set(i, j, sum);
            }
        }

        return result;
    }

    /**
     * Get row sum
     */
    public int[] getRowSums() {
        int[] sums = new int[rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sums[i] += matrix[i][j];
            }
        }
        return sums;
    }

    /**
     * Get column sum
     */
    public int[] getColSums() {
        int[] sums = new int[cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sums[j] += matrix[i][j];
            }
        }
        return sums;
    }

    /**
     * Get matrix as 2D array
     */
    public int[][] getMatrix() {
        return matrix;
    }

    // Getters
    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public String getMatrixType() {
        return matrixType;
    }

    /**
     * Get analysis info
     */
    public String getAnalysis() {
        int nonZero = 0;
        int total = rows * cols;
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] != 0) {
                    nonZero++;
                }
            }
        }

        double sparsity = (total - nonZero) * 100.0 / total;

        return String.format(
            "Matrix Structure Analysis:\n" +
            "- Type: %s\n" +
            "- Dimensions: %d x %d\n" +
            "- Total Elements: %d\n" +
            "- Non-zero Elements: %d\n" +
            "- Sparsity: %.2f%%\n" +
            "- Memory: ~%d bytes\n" +
            "- Access: O(1)\n" +
            "- Multiply: O(n³)\n" +
            "- Transpose: O(n²)\n" +
            "- Use Case: Similarity analysis, Co-occurrence, Adjacency",
            matrixType, rows, cols, total, nonZero, sparsity,
            total * 4
        );
    }

    /**
     * Pretty print matrix (for small matrices)
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Matrix (").append(rows).append("x").append(cols).append("):\n");
        
        int displayRows = Math.min(rows, 10);
        int displayCols = Math.min(cols, 10);
        
        for (int i = 0; i < displayRows; i++) {
            for (int j = 0; j < displayCols; j++) {
                sb.append(String.format("%4d ", matrix[i][j]));
            }
            if (cols > displayCols) {
                sb.append("...");
            }
            sb.append("\n");
        }
        
        if (rows > displayRows) {
            sb.append("...\n");
        }
        
        return sb.toString();
    }
}
