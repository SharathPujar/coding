package com.example.coding.graphs.exercises;

/**
 * Shortest Path in Binary Matrix
 *
 * <p>Given an {@code n x n} binary matrix {@code grid}, return the length of the shortest
 * clear path in the matrix. If there is no clear path, return {@code -1}.
 * A clear path in a binary matrix is a path from the top-left cell {@code (0, 0)} to the
 * bottom-right cell {@code (n - 1, n - 1)} such that:
 * <ul>
 *   <li>All visited cells of the path are {@code 0}.</li>
 *   <li>All adjacent cells of the path are 8-directionally connected.</li>
 * </ul>
 * The length of a clear path is the number of visited cells of this path.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 100</li>
 *   <li>{@code grid[i][j]} is {@code 0} or {@code 1}.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: grid = [[0,1],[1,0]] -&gt; Output: 2</li>
 *   <li>Input: grid = [[0,0,0],[1,1,0],[1,1,0]] -&gt; Output: 4</li>
 * </ul>
 *
 * <p>Technique: Unweighted Shortest Path using Breadth-First Search (BFS).
 * (Graphs.md: "# Shortest Paths")
 */
public class ShortestPathInBinaryMatrix {

    public static int shortestPathBinaryMatrix(int[][] grid) {
        // TODO: Use BFS over 8-directional neighbors to find the shortest clear path.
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
        int actual = shortestPathBinaryMatrix(copyGrid(grid));
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("2x2 diagonal path", new int[][]{{0, 1}, {1, 0}}, 2);
        runTest("3x3 path around obstacles", new int[][]{
            {0, 0, 0},
            {1, 1, 0},
            {1, 1, 0}
        }, 4);
        runTest("Blocked start cell", new int[][]{
            {1, 0, 0},
            {1, 1, 0},
            {1, 1, 0}
        }, -1);
        runTest("1x1 open grid", new int[][]{{0}}, 1);
        runTest("Blocked destination cell", new int[][]{{0, 0}, {0, 1}}, -1);
    }
}
