package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

import java.util.Arrays;

/**
 * Minimum Spanning Tree (Kruskal's / Prim's Algorithm).
 *
 * <p>Given {@code n} vertices labeled {@code 0} to {@code n - 1} and an array of undirected
 * weighted edges {@code edges[i] = [u, v, weight]}, compute the total weight of the Minimum
 * Spanning Tree (MST) connecting all vertices. Return {@code -1} if the graph is disconnected
 * (no spanning tree exists), and {@code 0} if {@code n <= 1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>{@code 0 <= weight <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *       Input: {@code n = 4, edges = [[0,1,10], [0,2,6], [0,3,5], [1,3,15], [2,3,4]]}<br>
 *       Output: {@code 19}<br>
 *       Explanation: Sort edges by weight: {@code [2,3,4], [0,3,5], [0,2,6], [0,1,10], [1,3,15]}.
 *       Pick {@code [2,3,4]} and {@code [0,3,5]}, skip {@code [0,2,6]} (0 and 2 already connected),
 *       and pick {@code [0,1,10]} to connect all 4 vertices with weight 4 + 5 + 10 = 19.
 *   </li>
 *   <li>
 *       Input: {@code n = 4, edges = [[0,1,2], [2,3,3]]}<br>
 *       Output: {@code -1}<br>
 *       Explanation: Adding both edges forms two separate components {@code {0, 1}} and
 *       {@code {2, 3}}. Only 2 edges (&lt; n - 1 = 3) are available, so the graph is disconnected.
 *   </li>
 * </ul>
 *
 * <p>Technique: Kruskal's / Prim's MST — "2. Graph Algorithms (Minimum Spanning Trees &amp; Paths)"
 * in GreedyAlgorithms.md.
 */
public class MinimumSpanningTree {

    /**
     * Computes the total weight of a Minimum Spanning Tree for the given undirected graph.
     *
     * @param n     number of vertices (0 to n - 1)
     * @param edges undirected edges as [u, v, weight]
     * @return MST total weight, or -1 if the graph is not connected
     */
    public static int minSpanningTreeWeight(int n, int[][] edges) {
        // TODO: Implement Kruskal's (sort edges + Union-Find) or Prim's (min-heap) algorithm.
        return 0;
    }

    private static void check(String name, int n, int[][] edges, int expected) {
        int actual = minSpanningTreeWeight(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("4-node graph", 4,
                new int[][]{{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}}, 19);
        check("triangle", 3,
                new int[][]{{0, 1, 5}, {1, 2, 3}, {0, 2, 1}}, 4);
        check("disconnected graph", 4,
                new int[][]{{0, 1, 2}, {2, 3, 3}}, -1);
        check("parallel edges and self-loop", 2,
                new int[][]{{0, 0, 1}, {0, 1, 7}, {0, 1, 3}}, 3);
        check("single vertex", 1, new int[][]{}, 0);
    }
}
