package com.example.coding.graphs.exercises.must;

/**
 * Rotting Oranges
 *
 * You are given an m x n grid where each cell can have one of three values:
 * - 0: an empty cell
 * - 1: a fresh orange
 * - 2: a rotten orange
 * Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
 * Return the minimum number of minutes that must elapse until no cell has a fresh orange.
 * If this is impossible, return -1.
 *
 * Constraints:
 * - 1 <= m, n <= 10
 * - grid[i][j] is 0, 1, or 2.
 *
 * Examples:
 * Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
 * Output: 4
 * Explanation: Starting from rotten orange (0,0), rot spreads 1 step per minute: min 1 -> (0,1),(1,0);
 * min 2 -> (0,2),(1,1); min 3 -> (2,1); min 4 -> (2,2), rotting all oranges in 4 minutes.
 *
 * Input: grid = [[2,1,1],[0,1,1],[1,0,1]]
 * Output: -1
 * Explanation: The fresh orange at bottom-left (2,0) is surrounded by empty cells at (1,0)
 * and (2,1), so rot from (0,0) can never reach it.
 *
 * Technique: Multi-source BFS level-order graph traversal.
 * (Graphs.md: "# Traversal")
 */
public class P02_RottingOranges {

    public static int orangesRotting(int[][] grid) {
        // TODO: Enqueue all initially rotten oranges and run multi-source BFS.
        return -1;
    }

    private static int[][] copyGrid(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    private static void runTest(String name, int[][] grid, int expected) {
        int actual = orangesRotting(copyGrid(grid));
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Standard spread", new int[][]{
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        }, 4);
        runTest("Unreachable fresh orange", new int[][]{
            {2, 1, 1},
            {0, 1, 1},
            {1, 0, 1}
        }, -1);
        runTest("No fresh oranges", new int[][]{{0, 2}}, 0);
        runTest("Empty cell only", new int[][]{{0}}, 0);
        runTest("Fresh orange with no rotten", new int[][]{{1}}, -1);
        runTest("Two simultaneous rotten sources", new int[][]{{2, 1, 1, 1, 2}}, 2);
    }
}
