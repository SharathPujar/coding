package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises;

import java.util.Arrays;

/**
 * Matrix Block Sum
 *
 * <p>Given an {@code m x n} matrix {@code mat} and an integer {@code k}, return a matrix
 * {@code answer} where each {@code answer[i][j]} is the sum of all elements {@code mat[r][c]}
 * for {@code i - k <= r <= i + k}, {@code j - k <= c <= j + k}, and {@code (r, c)} is a valid
 * position in the matrix.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= m, n &lt;= 100</li>
 *   <li>1 &lt;= mat[i][j] &lt;= 100</li>
 *   <li>0 &lt;= k &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 1
 *       -&gt; Output: [[12, 21, 16], [27, 45, 33], [24, 39, 28]]</li>
 *   <li>Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 2
 *       -&gt; Output: [[45, 45, 45], [45, 45, 45], [45, 45, 45]]</li>
 * </ul>
 *
 * <p>Technique: 2D Cumulative (Prefix) Sum
 * (Classic.md - "Cumulative Sum").
 */
public class MatrixBlockSum {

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
