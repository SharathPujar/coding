package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Count Unreachable Pairs of Nodes in an Undirected Graph.
 *
 * Problem: Given an integer n representing n nodes labeled 0 to n - 1,
 * and a 2D array edges where edges[i] = [ai, bi] denotes an undirected edge between
 * nodes ai and bi, return the number of pairs of different nodes that are unreachable
 * from each other.
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - 0 <= edges.length <= 2 * 10^5
 * - 0 <= ai, bi < n, ai != bi
 *
 * Examples:
 * Input: n = 3, edges = [[0,1],[0,2],[1,2]]
 * Output: 0
 * Explanation: All 3 nodes belong to a single connected component {0,1,2}, so every pair is reachable.
 *
 * Input: n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
 * Output: 14
 * Explanation: The graph splits into components {0,2,4,5} (size 4), {1,6} (size 2), and {3} (size 1),
 * yielding 4*2 + 4*1 + 2*1 = 14 unreachable pairs.
 *
 * Technique: Concept — Disjoint Set initialization, path compression (findRep),
 * and unionBySize to track component sizes.
 */
public class P01_CountUnreachablePairs {

    /**
     * Returns the number of unordered node pairs that cannot reach each other.
     *
     * @param n     number of nodes
     * @param edges undirected edges
     * @return count of unreachable pairs
     */
    public static long countPairs(int n, int[][] edges) {
        // TODO: Initialize DSU with unionBySize and compute unreachable pairs across components.
        return 0L;
    }

    public static void main(String[] args) {
        check("Fully connected", 3, new int[][]{{0, 1}, {0, 2}, {1, 2}}, 0L);
        check("Multiple components", 7, new int[][]{{0, 2}, {0, 5}, {2, 4}, {1, 6}, {5, 4}}, 14L);
        check("No edges", 4, new int[][]{}, 6L);
        check("Single node", 1, new int[][]{}, 0L);
        check("Two pairs and one isolated", 5, new int[][]{{0, 1}, {2, 3}}, 8L);
    }

    private static void check(String name, int n, int[][] edges, long expected) {
        long actual = countPairs(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, edges=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(edges), expected, actual);
    }
}
