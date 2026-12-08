package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Matrix Block Sum
 *
 * Given an m x n matrix mat and an integer k, return a matrix
 * answer where each answer[i][j] is the sum of all elements mat[r][c]
 * for i - k <= r <= i + k, j - k <= c <= j + k, and (r, c) is a valid
 * position in the matrix.
 *
 * Constraints:
 * - 1 <= m, n <= 100
 * - 1 <= mat[i][j] <= 100
 * - 0 <= k <= 100
 *
 * Examples:
 * - Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 1
 * Output: [[12, 21, 16], [27, 45, 33], [24, 39, 28]]
 * Explanation: Each answer[i][j] sums the clamped block [max(0, i-1)..min(2, i+1)] x [max(0, j-1)..min(2, j+1)]: e.g., answer[0][0] sums rows 0..1, cols 0..1 (1+2+4+5 = 12) and answer[1][1] sums all 9 cells (45).
 * - Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 2
 * Output: [[45, 45, 45], [45, 45, 45], [45, 45, 45]]
 * Explanation: Since k = 2 covers at least 2 cells in every direction on a 3x3 grid, the clamped window for every cell spans all rows 0..2 and cols 0..2, summing to 1+2+...+9 = 45.
 *
 * Technique: 2D Cumulative (Prefix) Sum
 * (Classic.md - "Cumulative Sum").
 */
public class P08_MatrixBlockSum {

    public static int[][] matrixBlockSum(int[][] mat, int k) {
        // TODO: Build a 2D prefix sum matrix and query clamped block bounds
        return new int[0][0];
    }

    public static void main(String[] args) {
        runTest("3x3 matrix with k=1",
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                1,
                new int[][]{{12, 21, 16}, {27, 45, 33}, {24, 39, 28}});
        runTest("3x3 matrix with k=2",
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                2,
                new int[][]{{45, 45, 45}, {45, 45, 45}, {45, 45, 45}});
        runTest("1x1 matrix with k=0",
                new int[][]{{5}},
                0,
                new int[][]{{5}});
        runTest("2x2 matrix with k=0",
                new int[][]{{1, 2}, {3, 4}},
                0,
                new int[][]{{1, 2}, {3, 4}});
    }

    private static void runTest(String name, int[][] mat, int k, int[][] expected) {
        int[][] actual = matrixBlockSum(mat, k);
        String status = Arrays.deepEquals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | k=%d | expected=%s | actual=%s%n",
                status, name, k, Arrays.deepToString(expected), Arrays.deepToString(actual));
    }
}
