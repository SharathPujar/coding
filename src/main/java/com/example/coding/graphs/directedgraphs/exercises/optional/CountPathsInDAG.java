package com.example.coding.graphs.directedgraphs.exercises.optional;

import java.util.Arrays;

/**
 * Count Paths in a DAG
 *
 * <p>Given a Directed Acyclic Graph (DAG) with {@code n} vertices labeled from {@code 0} to
 * {@code n - 1} and a list of directed edges {@code edges} where {@code edges[i] = [u, v]}
 * represents a directed edge from {@code u} to {@code v}, return the total number of distinct
 * directed paths from {@code source} to {@code destination}.
 *
 * <p>Note: If {@code source == destination}, there is {@code 1} path (the empty path of 0 edges).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= source, destination < n}</li>
 *   <li>The input graph is guaranteed to be a DAG.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 4, edges = [[0, 1], [0, 2], [1, 3], [2, 3]], source = 0, destination = 3
 * Output: 2
 * Explanation: Paths are 0 -> 1 -> 3 and 0 -> 2 -> 3.
 *
 * Input:  n = 3, edges = [[0, 1]], source = 0, destination = 2
 * Output: 0
 * Explanation: Only edge 0 -> 1 exists, so node 2 is unreachable from source 0 (0 paths).
 * </pre>
 *
 * <p>Technique: Dynamic Programming over Topological Order in a DAG — see {@code DirectedGraphs.md}
 * section "Dynamic Programming" ({@code numberOfPaths}).
 */
public class CountPathsInDAG {

    public static long countPaths(int n, int[][] edges, int source, int destination) {
        // TODO: Compute topological order and propagate path counts from source to destination.
        return 0L;
    }

    private static void checkCase(String name, int n, int[][] edges,
                                  int source, int destination, long expected) {
        long actual = countPaths(n, edges, source, destination);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d (n=%d, src=%d, dst=%d, edges=%s)%n",
                status, name, expected, actual, n, source, destination, Arrays.deepToString(edges));
    }

    public static void main(String[] args) {
        checkCase("diamond DAG", 4,
                new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}, 0, 3, 2L);
        checkCase("layered DAG", 6,
                new int[][]{{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 3}, {2, 4}, {3, 5}, {4, 5}}, 0, 5, 5L);
        checkCase("unreachable destination", 3,
                new int[][]{{0, 1}}, 0, 2, 0L);
        checkCase("source equals destination", 3,
                new int[][]{{0, 1}, {1, 2}}, 1, 1, 1L);
        checkCase("single vertex", 1,
                new int[][]{}, 0, 0, 1L);
        checkCase("dense forward DAG", 5,
                new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 4}, {2, 4}, {3, 4}, {1, 2}, {2, 3}}, 0, 4, 6L);
    }
}
