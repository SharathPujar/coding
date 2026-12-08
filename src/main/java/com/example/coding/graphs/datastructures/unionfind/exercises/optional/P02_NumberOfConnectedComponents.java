package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Number of Connected Components in an Undirected Graph.
 *
 * Problem: Given n nodes labeled from 0 to n - 1 and a list of
 * undirected edges where edges[i] = [ai, bi], return the number of connected
 * components in the graph.
 *
 * Constraints:
 * - 1 <= n <= 2000
 * - 0 <= edges.length <= 5000
 * - 0 <= ai, bi < n, ai != bi
 *
 * Examples:
 * Input: n = 5, edges = [[0,1],[1,2],[3,4]]
 * Output: 2
 * Explanation: Starting from 5 isolated nodes, [0,1] and [1,2] form component {0,1,2} and [3,4]
 * forms {3,4}, leaving 2 connected components.
 *
 * Input: n = 5, edges = [[0,1],[1,2],[2,3],[3,4]]
 * Output: 1
 * Explanation: Each edge links consecutive nodes 0-1-2-3-4, merging all 5 nodes into 1 component.
 *
 * Technique: Usages > Connected Components in a Graph.
 */
public class P02_NumberOfConnectedComponents {

    /**
     * Counts the number of connected components in the undirected graph.
     *
     * @param n     number of nodes
     * @param edges undirected edges
     * @return number of connected components
     */
    public static int countComponents(int n, int[][] edges) {
        // TODO: Union endpoints of each edge and track remaining disjoint sets.
        return 0;
    }

    public static void main(String[] args) {
        check("Two components", 5, new int[][]{{0, 1}, {1, 2}, {3, 4}}, 2);
        check("Single chain", 5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}, 1);
        check("No edges", 4, new int[][]{}, 4);
        check("Single node", 1, new int[][]{}, 1);
        check("Cycle plus isolated node", 4, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 2);
    }

    private static void check(String name, int n, int[][] edges, int expected) {
        int actual = countComponents(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, edges=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(edges), expected, actual);
    }
}
