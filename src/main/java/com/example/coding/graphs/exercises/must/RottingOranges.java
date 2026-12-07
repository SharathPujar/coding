package com.example.coding.graphs.exercises.must;

/**
 * Rotting Oranges
 *
 * <p>You are given an {@code m x n} {@code grid} where each cell can have one of three values:
 * <ul>
 *   <li>{@code 0}: an empty cell</li>
 *   <li>{@code 1}: a fresh orange</li>
 *   <li>{@code 2}: a rotten orange</li>
 * </ul>
 * Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
 * Return the minimum number of minutes that must elapse until no cell has a fresh orange.
 * If this is impossible, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= m, n &lt;= 10</li>
 *   <li>{@code grid[i][j]} is {@code 0}, {@code 1}, or {@code 2}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
 * Output: 4
 * Explanation: Starting from rotten orange (0,0), rot spreads 1 step per minute: min 1 -> (0,1),(1,0);
 * min 2 -> (0,2),(1,1); min 3 -> (2,1); min 4 -> (2,2), rotting all oranges in 4 minutes.
 *
 * Input: grid = [[2,1,1],[0,1,1],[1,0,1]]
 * Output: -1
 * Explanation: The fresh orange at bottom-left (2,0) is surrounded by empty cells at (1,0)
 * and (2,1), so rot from (0,0) can never reach it.
 * </pre>
 *
 * <p>Technique: Multi-source BFS level-order graph traversal.
 * (Graphs.md: "# Traversal")
 */
public class RottingOranges {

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
