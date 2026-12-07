package com.example.coding.graphs.traversal.exercises.must;

/**
 * Shortest Path in Binary Matrix
 *
 * <p>Given an {@code n x n} binary matrix {@code grid}, return the length of the shortest clear path
 * in the matrix from the top-left cell {@code (0, 0)} to the bottom-right cell
 * {@code (n - 1, n - 1)}. If there is no clear path, return {@code -1}.
 *
 * <p>A clear path is a path where:
 * <ul>
 *   <li>All visited cells of the path are {@code 0}.</li>
 *   <li>All adjacent cells of the path are 8-directionally connected (they are different and share
 *       an edge or a corner).</li>
 *   <li>The length of a clear path is the number of visited cells of this path.</li>
 * </ul>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 100}</li>
 *   <li>{@code grid[r][c]} is {@code 0} or {@code 1}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: grid = [[0,1],[1,0]]
 * Output: 2
 * Explanation: Cells (0,1) and (1,0) are blocked (1), so the only clear path steps diagonally
 * from (0,0) -> (1,1), visiting 2 cells.
 *
 * Input: grid = [[0,0,0],[1,1,0],[1,1,0]]
 * Output: 4
 * Explanation: The shortest 8-directional path of 0s is (0,0) -> (0,1) -> (1,2) -> (2,2)
 * (moving diagonally from (0,1) to (1,2)), visiting 4 cells.
 * </pre>
 *
 * <p>Technique: Breadth First Search (Traversal.md - "Breadth First Search" / "Applications: shortest path in graphs with unweighted edges").
 */
public class ShortestPathInBinaryMatrix {

    /**
     * Finds the shortest 8-directional clear path length from (0, 0) to (n - 1, n - 1).
     *
     * @param grid n x n binary matrix
     * @return shortest clear path length, or -1 if unreachable
     */
    public static int shortestPathBinaryMatrix(int[][] grid) {
        // TODO: Implement using BFS starting from (0, 0) with 8-directional neighbors.
        return -1;
    }

    public static void main(String[] args) {
        runTest("2x2 diagonal path", new int[][]{
                {0, 1},
                {1, 0}
        }, 2);

        runTest("3x3 path around obstacle", new int[][]{
                {0, 0, 0},
                {1, 1, 0},
                {1, 1, 0}
        }, 4);

        runTest("Blocked start", new int[][]{
                {1, 0, 0},
                {1, 1, 0},
                {1, 1, 0}
        }, -1);

        runTest("Blocked destination", new int[][]{
                {0, 0},
                {0, 1}
        }, -1);

        runTest("1x1 open grid", new int[][]{
                {0}
        }, 1);

        runTest("Wall across middle", new int[][]{
                {0, 0, 0},
                {1, 1, 1},
                {0, 0, 0}
        }, -1);
    }

    private static void runTest(String name, int[][] grid, int expected) {
        int actual = shortestPathBinaryMatrix(grid);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
