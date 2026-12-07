package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

import java.util.Arrays;

/**
 * Matrix Block Sum (LeetCode 1314).
 *
 * <p>Given an {@code m x n} matrix {@code mat} and an integer {@code k}, return
 * a matrix {@code answer} of the same dimensions where {@code answer[i][j]} is
 * the sum of all elements {@code mat[r][c]} such that:
 * <ul>
 *   <li>{@code i - k <= r <= i + k}</li>
 *   <li>{@code j - k <= c <= j + k}</li>
 *   <li>{@code (r, c)} is a valid cell within the matrix</li>
 * </ul>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= m, n <= 100}</li>
 *   <li>{@code 0 <= k <= 100}</li>
 *   <li>{@code -100 <= mat[i][j] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 1
 * Output: [[12, 21, 16], [27, 45, 33], [24, 39, 28]]
 * Explanation: Each cell sums its clamped k=1 window: e.g. (0, 0) sums 1+2+4+5 = 12, (1, 1) sums all 9 cells = 45, (2, 2) sums 5+6+8+9 = 28.
 *
 * Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], k = 2
 * Output: [[45, 45, 45], [45, 45, 45], [45, 45, 45]]
 * Explanation: With k = 2 on a 3x3 grid, the clamped window covers all rows [0..2] and cols [0..2] for every cell, each summing to 45.
 * </pre>
 *
 * <p>Technique: 2D Prefix Sum with clamped bounding rectangles
 * ({@code PrefixSum.md} section: "Basic > 2D Prefix Sum").
 */
public class MatrixBlockSum {

    /**
     * Computes the block sum matrix for radius {@code k}.
     *
     * @param mat the input m x n matrix
     * @param k   the block radius
     * @return m x n matrix of block sums
     */
    public static int[][] matrixBlockSum(int[][] mat, int k) {
        // TODO: Build a 2D prefix sum matrix and query clamped [r1..r2, c1..c2] blocks.
        return new int[0][0];
    }

    private static void check(String name, int[][] expected, int[][] actual) {
        boolean pass = Arrays.deepEquals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.deepToString(expected)
                + ", actual=" + Arrays.deepToString(actual));
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        check("k = 1",
                new int[][]{{12, 21, 16}, {27, 45, 33}, {24, 39, 28}},
                matrixBlockSum(mat, 1));
        check("k = 2 covers whole matrix",
                new int[][]{{45, 45, 45}, {45, 45, 45}, {45, 45, 45}},
                matrixBlockSum(mat, 2));
        check("k = 0 identity",
                new int[][]{{5, -2}, {3, 1}},
                matrixBlockSum(new int[][]{{5, -2}, {3, 1}}, 0));
        check("1x1 matrix",
                new int[][]{{7}},
                matrixBlockSum(new int[][]{{7}}, 5));
    }
}
