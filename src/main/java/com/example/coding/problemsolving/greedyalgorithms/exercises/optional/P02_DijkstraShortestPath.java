package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

import java.util.Arrays;

/**
 * Dijkstra's Single-Source Shortest Path.
 *
 * Given a directed weighted graph with n vertices labeled 0 to n - 1,
 * non-negative weighted edges edges[i] = [u, v, weight], and a source vertex src,
 * return an array dist of length n where dist[i] is the shortest path
 * distance from src to i, or -1 if i is unreachable from src.
 *
 * Constraints:
 * - 1 <= n <= 10^4
 * - 0 <= edges.length <= 10^5
 * - 0 <= weight <= 10^4
 * - 0 <= src < n
 *
 * Examples:
 * -
 * Input: n = 5, edges = [[0,1,10],[0,2,3],[1,3,2],[2,1,4],[2,3,8],[2,4,2],[3,4,5]], src = 0
 * Output: [0, 7, 3, 9, 5]
 * Explanation: From 0, settle 2 at dist 3, which relaxes 1 to 3+4=7 (better than 10),
 * 3 to 3+8=11, and 4 to 3+2=5. Settling 4 leaves distances unchanged, then settling 1 at
 * dist 7 relaxes 3 to 7+2=9.
 *
 * -
 * Input: n = 4, edges = [[0,1,5],[1,2,2]], src = 0
 * Output: [0, 5, 7, -1]
 * Explanation: From 0, reach 1 via 0->1 (dist 5) and 2 via 0->1->2
 * (5+2=7). Vertex 3 has no path from 0, so its distance remains -1.
 *
 * Technique: Dijkstra's Greedy Shortest Path — "2. Graph Algorithms (Minimum Spanning Trees
 * & Paths)" in GreedyAlgorithms.md.
 */
public class P02_DijkstraShortestPath {

    /**
     * Computes shortest path distances from src to all vertices in a non-negative graph.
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
