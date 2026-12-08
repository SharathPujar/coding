package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.must;

import java.util.Arrays;

/**
 * Minimum Path Sum
 *
 * Given an m x n grid filled with non-negative numbers, find a path from top
 * left to bottom right, which minimizes the sum of all numbers along its path. You can only move
 * either down or right at any point in time.
 *
 * Constraints:
 * - 1 <= grid.length, grid[0].length <= 200
 * - 0 <= grid[i][j] <= 200
 *
 * Examples:
 * - Input: grid = [[1, 3, 1], [1, 5, 1], [4, 2, 1]]
 * Output: 7
 * Explanation: Minimum path sums per cell are [[1, 4, 5], [2, 7, 6], [6, 8, 7]]; the path 1 -> 3 -> 1 -> 1 -> 1 (right, right, down, down) minimizes the sum at 7.
 * - Input: grid = [[1, 2, 3], [4, 5, 6]]
 * Output: 12
 * Explanation: Minimum path sums per cell are [[1, 3, 6], [5, 8, 12]]; the path 1 -> 2 -> 3 -> 6 (right, right, down) gives the minimum sum 12.
 *
 * Technique: 2D Grid DP / Traversal
 * (Classic.md - "2D Grid Traversal - Just use DFS?").
 */
public class P02_MinimumPathSum {

    public static int minPathSum(int[][] grid) {
        // TODO: Compute minimum path sum using 2D/1D DP
        return 0;
    }

    public static void main(String[] args) {
        runTest("3x3 grid", new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}, 7);
        runTest("2x3 grid", new int[][]{{1, 2, 3}, {4, 5, 6}}, 12);
        runTest("1x1 grid", new int[][]{{5}}, 5);
        runTest("Single row", new int[][]{{1, 2, 3}}, 6);
        runTest("All zeros", new int[][]{{0, 0}, {0, 0}}, 0);
    }

    private static void runTest(String name, int[][] grid, int expected) {
        int actual = minPathSum(grid);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | grid=%s | expected=%d | actual=%d%n",
                status, name, Arrays.deepToString(grid), expected, actual);
    }
}
