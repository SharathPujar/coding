package com.example.coding.graphs.exercises;

/**
 * Number of Islands
 *
 * <p>Given an {@code m x n} 2D binary grid {@code grid} which represents a map of
 * {@code '1'}s (land) and {@code '0'}s (water), return the number of islands.
 * An island is surrounded by water and is formed by connecting adjacent lands
 * horizontally or vertically. You may assume all four edges of the grid are
 * surrounded by water.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= m, n &lt;= 300</li>
 *   <li>{@code grid[i][j]} is {@code '0'} or {@code '1'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: grid = [['1','1','0'],['1','1','0'],['0','0','1']] -&gt; Output: 2</li>
 *   <li>Input: grid = [['0','0'],['0','0']] -&gt; Output: 0</li>
 * </ul>
 *
 * <p>Technique: Graph Traversal (DFS / BFS connected components on an implicit grid graph).
 * (Graphs.md: "# Traversal")
 */
public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        // TODO: Traverse each unvisited land cell using DFS or BFS to count islands.
        return 0;
    }

    private static char[][] copyGrid(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    private static void runTest(String name, char[][] grid, int expected) {
        int actual = numIslands(copyGrid(grid));
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Single large island", new char[][]{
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
        runTest("Single cell land", new char[][]{{'1'}}, 1);
        runTest("Empty grid", new char[0][0], 0);
    }
}
