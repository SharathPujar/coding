package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Remove Max Number of Edges to Keep Graph Fully Traversable.
 *
 * Problem: Alice and Bob have an undirected graph of n nodes labeled 1 to n
 * and edges where edges[i] = [type, u, v]:
 * - type = 1: Can be traversed by Alice only.
 * - type = 2: Can be traversed by Bob only.
 * - type = 3: Can be traversed by both Alice and Bob.
 * Return the maximum number of edges you can remove so that after removing them, the graph can still
 * be fully traversed by both Alice and Bob, or -1 if Alice and Bob cannot both fully traverse it.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= edges.length <= min(10^5, 3 * n * (n - 1) / 2)
 * - 1 <= type <= 3, 1 <= u < v <= n
 *
 * Examples:
 * Input: n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
 * Output: 2
 * Explanation: Keep shared edges [3,1,2] and [3,2,3] (connecting {1,2,3} for both), plus [1,2,4]
 * for Alice and [2,3,4] for Bob; the remaining 2 edges [1,1,3] and [1,1,2] are redundant.
 *
 * Input: n = 4, edges = [[3,2,3],[1,1,2],[2,3,4]]
 * Output: -1
 * Explanation: Alice cannot reach node 4 (only {1,2,3} is connected) and Bob cannot reach node 1
 * (only {2,3,4} is connected), so full traversal by both is impossible.
 *
 * Technique: Usages > Network Connectivity Problems.
 */
public class P09_RemoveMaxEdgesToKeepFullyTraversable {

    /**
     * Computes the maximum number of removable edges while keeping full connectivity for both Alice and Bob.
     *
     * @param n     number of nodes (1..n)
     * @param edges typed undirected edges [type, u, v]
     * @return maximum removable edges or -1
     */
    public static int maxNumEdgesToRemove(int n, int[][] edges) {
        // TODO: Maintain two DSUs (Alice & Bob); prioritize type-3 shared edges first, then type-1 and type-2.
        return 0;
    }

    public static void main(String[] args) {
        check("Two redundant edges", 4,
                new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 3}, {1, 2, 4}, {1, 1, 2}, {2, 3, 4}}, 2);
        check("All edges needed", 4,
                new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 4}, {2, 1, 4}}, 0);
        check("Not fully traversable", 4,
                new int[][]{{3, 2, 3}, {1, 1, 2}, {2, 3, 4}}, -1);
        check("Single node", 1, new int[][]{}, 0);
    }

    private static void check(String name, int n, int[][] edges, int expected) {
        int actual = maxNumEdgesToRemove(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, edges=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(edges), expected, actual);
    }
}
