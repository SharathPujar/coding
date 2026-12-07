package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Number of Islands II.
 *
 * <p>Problem: You are given an empty 2D binary grid of size {@code m x n}. Initially all cells are
 * water ({@code 0}). Given a list of {@code positions} where {@code positions[i] = [r, c]} turns
 * cell {@code (r, c)} into land ({@code 1}), return a list of integers where the {@code i}-th element
 * is the number of islands after the {@code i}-th {@code addLand} operation. Adding land to a cell
 * that is already land leaves the island count unchanged.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= m, n <= 10^4}</li>
 *   <li>{@code 1 <= m * n <= 10^4}</li>
 *   <li>{@code 0 <= positions.length <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: m = 3, n = 3, positions = [[0,0],[0,1],[1,2],[2,1]]
 * Output: [1, 1, 2, 3]
 * Explanation: (0,0) creates 1 island; (0,1) merges with (0,0) keeping 1; (1,2) and (2,1) each
 * have no 4-directional land neighbors, raising the count to 2 and then 3.
 *
 * Input: m = 3, n = 3, positions = [[0,1],[1,0],[1,2],[2,1],[1,1]]
 * Output: [1, 2, 3, 4, 1]
 * Explanation: The first four cells are isolated from each other (counts 1, 2, 3, 4); adding (1,1)
 * bridges all four 4-directional neighbors and merges them into 1 island.
 * </pre>
 *
 * <p>Technique: Usages &gt; Dynamic Connectivity.
 */
public class NumberOfIslandsII {

    /**
     * Tracks the island count incrementally after each land addition.
     *
     * @param m         grid rows
     * @param n         grid columns
     * @param positions sequence of {@code [row, col]} land additions
     * @return list of island counts after each addition
     */
    public static List<Integer> numIslands2(int m, int n, int[][] positions) {
        // TODO: Maintain dynamic components in DSU, unioning newly added land with 4-directional land neighbors.
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        check("Sequential additions", 3, 3,
                new int[][]{{0, 0}, {0, 1}, {1, 2}, {2, 1}},
                List.of(1, 1, 2, 3));
        check("Bridge merges four islands", 3, 3,
                new int[][]{{0, 1}, {1, 0}, {1, 2}, {2, 1}, {1, 1}},
                List.of(1, 2, 3, 4, 1));
        check("Duplicate land position", 2, 2,
                new int[][]{{0, 0}, {0, 0}, {1, 1}},
                List.of(1, 1, 2));
        check("No land added", 1, 1,
                new int[][]{},
                List.of());
    }

    private static void check(String name, int m, int n, int[][] positions, List<Integer> expected) {
        List<Integer> actual = numIslands2(m, n, positions);
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (m=%d, n=%d, pos=%s): expected=%s, actual=%s%n",
                status, name, m, n, Arrays.deepToString(positions), expected, actual);
    }
}
