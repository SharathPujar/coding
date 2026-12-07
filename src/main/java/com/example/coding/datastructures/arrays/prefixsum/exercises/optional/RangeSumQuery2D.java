package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

import java.util.Arrays;

/**
 * Range Sum Query 2D - Immutable (LeetCode 304 style).
 *
 * <p>Given a 2D integer {@code matrix} and a list of rectangular queries
 * {@code queries[i] = [row1, col1, row2, col2]}, return an array containing the
 * sum of elements inside the rectangle defined by upper-left corner
 * {@code (row1, col1)} and lower-right corner {@code (row2, col2)} inclusive.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= matrix.length, matrix[0].length <= 200}</li>
 *   <li>{@code -10^4 <= matrix[r][c] <= 10^4}</li>
 *   <li>{@code 0 <= row1 <= row2 < matrix.length}, {@code 0 <= col1 <= col2 < matrix[0].length}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: matrix = [[1, 2], [3, 4]], queries = [[0, 0, 0, 0], [0, 0, 1, 1], [1, 0, 1, 1]]
 * Output: [1, 10, 7]
 * Explanation: Submatrix sums are matrix[0][0] = 1 for [0,0,0,0], all 4 cells (1+2+3+4) = 10 for [0,0,1,1], and bottom row (3+4) = 7 for [1,0,1,1].
 * </pre>
 *
 * <p>Technique: 2D Prefix Sum with inclusion-exclusion
 * ({@code PrefixSum.md} section: "Basic > 2D Prefix Sum").
 */
public class RangeSumQuery2D {

    /**
     * Computes the sum of elements inside each 2D rectangular query.
     *
     * @param matrix  the 2D integer grid
     * @param queries array of [row1, col1, row2, col2] inclusive submatrix queries
     * @return array of submatrix sums
     */
    public static int[] rangeSum2D(int[][] matrix, int[][] queries) {
        // TODO: Build a 2D prefix sum table and compute each query using S(A) - S(B) - S(C) + S(D).
        return new int[0];
    }

    private static void check(String name, int[] expected, int[] actual) {
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        int[][] grid = {
            {3, 0, 1, 4, 2},
            {5, 6, 3, 2, 1},
            {1, 2, 0, 1, 5},
            {4, 1, 0, 1, 7},
            {1, 0, 3, 0, 5}
        };
        check("5x5 standard queries",
                new int[]{8, 11, 12},
                rangeSum2D(grid, new int[][]{{2, 1, 4, 3}, {1, 1, 2, 2}, {1, 2, 2, 4}}));
        check("1x1 negative matrix",
                new int[]{-4},
                rangeSum2D(new int[][]{{-4}}, new int[][]{{0, 0, 0, 0}}));
        check("2x2 full and partial",
                new int[]{1, 10, 7},
                rangeSum2D(new int[][]{{1, 2}, {3, 4}}, new int[][]{{0, 0, 0, 0}, {0, 0, 1, 1}, {1, 0, 1, 1}}));
    }
}
