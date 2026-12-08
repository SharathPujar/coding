package com.example.coding.graphs.shortestpaths.exercises.optional;

/**
 * Negative Weight Cycle Detection in a Directed Graph.
 *
 * Given a directed weighted graph with n vertices labeled 0 to n - 1
 * and a list of directed edges edges where edges[i] = [u, v, weight] (weights may
 * be negative, zero, or positive), determine whether the graph contains any negative-weight cycle.
 *
 * Constraints:
 * - 1 <= n <= 500
 * - 0 <= edges.length <= 5000
 * - -10^5 <= weight <= 10^5
 *
 * Examples:
 * Input: n = 3, edges = [[0,1,1],[1,2,-2],[2,0,-1]]
 * Output: true
 * Explanation: Directed cycle 0 -> 1 -> 2 -> 0 has total weight 1 + (-2) + (-1) = -2 (negative),
 * so Bellman-Ford still relaxes an edge on the Vth (3rd) round.
 *
 * Input: n = 3, edges = [[0,1,4],[0,2,5],[1,2,-3]]
 * Output: false
 * Explanation: Despite the negative edge 1 -> 2 (-3), the graph is a DAG (0 -> 1 -> 2, 0 -> 2)
 * with no cycles, so no edge relaxes on the 3rd round.
 *
 * Technique: Bellman-Ford (V-1 relaxations followed by Vth relaxation check) — see
 * ShortestPaths.md, section "Bellman-Ford" ("Negative cycle").
 */
public class P01_NegativeCycleDetection {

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
