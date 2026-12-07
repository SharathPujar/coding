package com.example.coding.problemsolving.greedyalgorithms.exercises;

import java.util.Arrays;

/**
 * Dijkstra's Single-Source Shortest Path.
 *
 * <p>Given a directed weighted graph with {@code n} vertices labeled {@code 0} to {@code n - 1},
 * non-negative weighted edges {@code edges[i] = [u, v, weight]}, and a source vertex {@code src},
 * return an array {@code dist} of length {@code n} where {@code dist[i]} is the shortest path
 * distance from {@code src} to {@code i}, or {@code -1} if {@code i} is unreachable from {@code src}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>{@code 0 <= weight <= 10^4}</li>
 *   <li>{@code 0 <= src < n}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code n = 5, edges = [[0,1,10],[0,2,3],[1,3,2],[2,1,4],[2,3,8],[2,4,2],[3,4,5]], src = 0}
 *       -&gt; {@code [0, 7, 3, 9, 5]}</li>
 *   <li>{@code n = 4, edges = [[0,1,5],[1,2,2]], src = 0} -&gt; {@code [0, 5, 7, -1]}</li>
 * </ul>
 *
 * <p>Technique: Dijkstra's Greedy Shortest Path — "2. Graph Algorithms (Minimum Spanning Trees
 * &amp; Paths)" in GreedyAlgorithms.md.
 */
public class DijkstraShortestPath {

    /**
     * Computes shortest path distances from {@code src} to all vertices in a non-negative graph.
     *
     * @param n     number of vertices (0 to n - 1)
     * @param edges directed edges as [u, v, weight]
     * @param src   source vertex
     * @return array of shortest distances (-1 for unreachable vertices)
     */
    public static int[] shortestPaths(int n, int[][] edges, int src) {
        // TODO: Build adjacency list and run Dijkstra's algorithm with a PriorityQueue.
        return new int[n];
    }

    private static void check(String name, int n, int[][] edges, int src, int[] expected) {
        int[] actual = shortestPaths(n, edges, src);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("5-node directed graph", 5,
                new int[][]{{0, 1, 10}, {0, 2, 3}, {1, 3, 2}, {2, 1, 4}, {2, 3, 8}, {2, 4, 2}, {3, 4, 5}},
                0, new int[]{0, 7, 3, 9, 5});
        check("unreachable vertex", 4,
                new int[][]{{0, 1, 5}, {1, 2, 2}},
                0, new int[]{0, 5, 7, -1});
        check("zero-weight edge and cycle", 3,
                new int[][]{{0, 1, 0}, {1, 2, 4}, {2, 0, 1}},
                0, new int[]{0, 0, 4});
        check("single vertex", 1, new int[][]{}, 0, new int[]{0});
    }
}
