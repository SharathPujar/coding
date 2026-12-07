package com.example.coding.graphs.shortestpaths.exercises;

/**
 * Negative Weight Cycle Detection in a Directed Graph.
 *
 * <p>Given a directed weighted graph with {@code n} vertices labeled {@code 0} to {@code n - 1}
 * and a list of directed edges {@code edges} where {@code edges[i] = [u, v, weight]} (weights may
 * be negative, zero, or positive), determine whether the graph contains any negative-weight cycle.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 500}</li>
 *   <li>{@code 0 <= edges.length <= 5000}</li>
 *   <li>{@code -10^5 <= weight <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * n = 3, edges = [[0,1,1],[1,2,-2],[2,0,-1]] -> true  (cycle weight 1 - 2 - 1 = -2)
 * n = 3, edges = [[0,1,4],[0,2,5],[1,2,-3]]  -> false (no cycle)
 * </pre>
 *
 * <p>Technique: Bellman-Ford (V-1 relaxations followed by Vth relaxation check) — see
 * {@code ShortestPaths.md}, section "Bellman-Ford" ("Negative cycle").
 */
public class NegativeCycleDetection {

    public static boolean hasNegativeCycle(int n, int[][] edges) {
        // TODO: Implement using Bellman-Ford (check all components for a Vth-round relaxation)
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("simple 3-node negative cycle", true,
                hasNegativeCycle(3, new int[][]{{0, 1, 1}, {1, 2, -2}, {2, 0, -1}}));

        check("negative edges without cycle", false,
                hasNegativeCycle(3, new int[][]{{0, 1, 4}, {0, 2, 5}, {1, 2, -3}}));

        check("zero-weight cycle is not negative", false,
                hasNegativeCycle(3, new int[][]{{0, 1, 2}, {1, 2, -1}, {2, 0, -1}}));

        check("disconnected component with negative cycle", true,
                hasNegativeCycle(4, new int[][]{{0, 1, 3}, {2, 3, -2}, {3, 2, -2}}));

        check("negative self-loop", true,
                hasNegativeCycle(2, new int[][]{{0, 1, 5}, {1, 1, -1}}));

        check("empty edges", false,
                hasNegativeCycle(3, new int[][]{}));
    }
}
