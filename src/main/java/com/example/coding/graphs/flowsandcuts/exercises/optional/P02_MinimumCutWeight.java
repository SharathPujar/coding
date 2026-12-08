package com.example.coding.graphs.flowsandcuts.exercises.optional;

/**
 * Problem: Minimum Cut Weight
 *
 * You are given an undirected weighted graph with n vertices labeled 0 to
 * n - 1 and undirected edges edges[i] = [u, v, weight]. Removing an edge
 * (u, v) costs weight. Given two distinct vertices source and
 * sink, find the minimum total weight of edges that must be removed so that there is
 * no path between source and sink.
 *
 * Note: Multiple edges between the same pair of vertices may exist; removing all of them is
 * required to sever that connection.
 *
 * Constraints:
 * - 2 <= n <= 200
 * - 0 <= source, sink < n, source != sink
 * - 0 <= u, v < n, weight >= 0
 *
 * Examples:
 * Example 1:
 * n = 4, source = 0, sink = 3
 * edges = [[0,1,5], [0,2,3], [1,3,2], [2,3,4], [1,2,10]]
 * Output: 6
 * Explanation: Removing [1, 3] (weight 2) and [2, 3] (weight 4) partitions {0, 1, 2} from {3}
 * with total weight 2 + 4 = 6, which beats cutting [0, 1] and [0, 2] (5 + 3 = 8) or
 * any cut crossing the heavy [1, 2] edge (weight 10).
 *
 * Example 2:
 * n = 4, source = 0, sink = 3
 * edges = [[0,1,7], [2,3,9]]
 * Output: 0
 * Explanation: Source 0 lies in component {0, 1} and sink 3 lies in component {2, 3};
 * because there is already no path between 0 and 3, 0 edges need to be removed.
 *
 * Technique: Minimum Cut / Max-Flow Min-Cut Theorem (model each undirected edge as two
 * opposite directed edges of capacity weight)
 * (FlowsAndCuts.md: "Minimum Cut", "Ford-Fulkerson Algorithm").
 */
public class P02_MinimumCutWeight {

    /**
     * Computes the minimum total edge weight required to disconnect source from
     * sink in an undirected weighted graph.
     *
     * @param n      number of vertices labeled 0..n-1
     * @param edges  undirected edges [u, v, weight]
     * @param source source vertex
     * @param sink   sink vertex
     * @return minimum cut total weight
     */
    public static int minCutWeight(int n, int[][] edges, int source, int sink) {
        // TODO: Build bidirectional residual capacities and return the s-t max flow (min cut).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("Sink-side bottleneck cut", 6, minCutWeight(
                4,
                new int[][]{{0, 1, 5}, {0, 2, 3}, {1, 3, 2}, {2, 3, 4}, {1, 2, 10}},
                0, 3
        ));

        check("Asymmetric undirected network", 6, minCutWeight(
                4,
                new int[][]{{0, 1, 4}, {0, 2, 4}, {1, 2, 2}, {1, 3, 1}, {2, 3, 5}},
                0, 3
        ));

        check("Already disconnected", 0, minCutWeight(
                4,
                new int[][]{{0, 1, 7}, {2, 3, 9}},
                0, 3
        ));

        check("Parallel undirected edges", 7, minCutWeight(
                2,
                new int[][]{{0, 1, 3}, {0, 1, 4}},
                0, 1
        ));

        check("Single edge", 15, minCutWeight(
                2,
                new int[][]{{0, 1, 15}},
                0, 1
        ));
    }
}
