package com.example.coding.graphs.traversal.exercises.must;

/**
 * Number of Islands
 *
 * <p>Given an {@code m x n} 2D binary grid {@code grid} which represents a map of {@code '1'}s
 * (land) and {@code '0'}s (water), return the number of islands. An island is surrounded by water
 * and is formed by connecting adjacent lands horizontally or vertically. You may assume all four
 * edges of the grid are surrounded by water.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= m, n <= 300}</li>
 *   <li>{@code grid[i][j]} is {@code '0'} or {@code '1'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: grid = [
 *   ['1','1','1','1','0'],
 *   ['1','1','0','1','0'],
 *   ['1','1','0','0','0'],
 *   ['0','0','0','0','0']
 * ]
 * Output: 1
 * Explanation: All nine '1' cells across rows 0-2, cols 0-3 connect horizontally or vertically
 * (e.g., (1,3) connects up to (0,3) and left along row 0 to cols 0-1), forming 1 island.
 *
 * Input: grid = [
 *   ['1','1','0','0','0'],
 *   ['1','1','0','0','0'],
 *   ['0','0','1','0','0'],
 *   ['0','0','0','1','1']
 * ]
 * Output: 3
 * Explanation: There are 3 separate 4-connected components: the 2x2 block at (0,0)-(1,1),
 * the single cell at (2,2) (diagonals do not connect), and the pair at (3,3)-(3,4).
 * </pre>
 *
 * <p>Technique: Depth First Search (Traversal.md - "Depth First Search" / "Applications: Connectivity check").
 */
public class NumberOfIslands {

    /**
     * Counts the number of connected islands in the given binary grid.
     *
     * @param grid 2D character matrix of '1' (land) and '0' (water)
     * @return total number of islands
     */
    public static int numIslands(char[][] grid) {
        // TODO: Implement using DFS to mark connected land cells visited.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Single island", new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        }, 1);

        runTest("Three islands", new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }, 3);

        runTest("All water", new char[][]{
                {'0', '0'},
                {'0', '0'}
        }, 0);

        runTest("Single land cell", new char[][]{
                {'1'}
        }, 1);

        runTest("Diagonal lands not connected", new char[][]{
                {'1', '0', '1'},
                {'0', '1', '0'},
                {'1', '0', '1'}
        }, 5);

        runTest("Empty grid", new char[0][0], 0);
    }

    private static void runTest(String name, char[][] grid, int expected) {
        int actual = numIslands(grid);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
