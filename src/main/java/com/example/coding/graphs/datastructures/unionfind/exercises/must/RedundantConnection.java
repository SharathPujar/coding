package com.example.coding.graphs.datastructures.unionfind.exercises.must;

import java.util.Arrays;

/**
 * Redundant Connection.
 *
 * <p>Problem: In this problem, a tree is an undirected graph that is connected and has no cycles.
 * You are given a graph that started as a tree with {@code n} nodes labeled from {@code 1} to {@code n},
 * with one additional edge added. The resulting graph has {@code n} edges {@code edges[i] = [ai, bi]}.
 * Return an edge that can be removed so that the resulting graph is a tree of {@code n} nodes.
 * If there are multiple answers, return the edge that occurs last in the input.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 3 <= n <= 1000}</li>
 *   <li>{@code edges.length == n}</li>
 *   <li>{@code 1 <= ai < bi <= n}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: edges = [[1,2],[1,3],[2,3]]
 * Output: [2,3]
 * Explanation: Edges [1,2] and [1,3] connect {1,2,3}; when [2,3] is processed, 2 and 3 already
 * share a component, so [2,3] is the redundant edge closing the cycle.
 *
 * Input: edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
 * Output: [1,4]
 * Explanation: Edges [1,2], [2,3], and [3,4] connect {1,2,3,4}; [1,4] finds 1 and 4 already
 * connected (forming cycle 1-2-3-4-1), so [1,4] is returned.
 * </pre>
 *
 * <p>Technique: Usages &gt; Cycle Detection in Graphs.
 */
public class RedundantConnection {

    /**
     * Finds the last edge in the input that creates a cycle.
     *
     * @param edges undirected edges of size n
     * @return the redundant edge {@code [u, v]}
     */
    public static int[] findRedundantConnection(int[][] edges) {
        // TODO: Process edges in order; if both endpoints share a representative, return that edge.
        return new int[0];
    }

    public static void main(String[] args) {
        check("Triangle", new int[][]{{1, 2}, {1, 3}, {2, 3}}, new int[]{2, 3});
        check("Cycle with extra branch", new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}, new int[]{1, 4});
        check("Minimal cycle last edge", new int[][]{{1, 2}, {2, 3}, {3, 1}}, new int[]{3, 1});
        check("Cycle closed at end", new int[][]{{1, 2}, {1, 3}, {3, 4}, {2, 4}}, new int[]{2, 4});
    }

    private static void check(String name, int[][] edges, int[] expected) {
        int[] actual = findRedundantConnection(edges);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (edges=%s): expected=%s, actual=%s%n",
                status, name, Arrays.deepToString(edges), Arrays.toString(expected), Arrays.toString(actual));
    }
}
