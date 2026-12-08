package com.example.coding.graphs.traversal.exercises.must;

/**
 * Shortest Path in Binary Matrix
 *
 * Given an n x n binary matrix grid, return the length of the shortest clear path
 * in the matrix from the top-left cell (0, 0) to the bottom-right cell
 * (n - 1, n - 1). If there is no clear path, return -1.
 *
 * A clear path is a path where:
 * - All visited cells of the path are 0.
 * - All adjacent cells of the path are 8-directionally connected (they are different and share
 * an edge or a corner).
 * - The length of a clear path is the number of visited cells of this path.
 *
 * Constraints:
 * - 1 <= n <= 100
 * - grid[r][c] is 0 or 1.
 *
 * Examples:
 * Input: grid = [[0,1],[1,0]]
 * Output: 2
 * Explanation: Cells (0,1) and (1,0) are blocked (1), so the only clear path steps diagonally
 * from (0,0) -> (1,1), visiting 2 cells.
 *
 * Input: grid = [[0,0,0],[1,1,0],[1,1,0]]
 * Output: 4
 * Explanation: The shortest 8-directional path of 0s is (0,0) -> (0,1) -> (1,2) -> (2,2)
 * (moving diagonally from (0,1) to (1,2)), visiting 4 cells.
 *
 * Technique: Breadth First Search (Traversal.md - "Breadth First Search" / "Applications: shortest path in graphs with unweighted edges").
 */
public class P03_ShortestPathInBinaryMatrix {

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
