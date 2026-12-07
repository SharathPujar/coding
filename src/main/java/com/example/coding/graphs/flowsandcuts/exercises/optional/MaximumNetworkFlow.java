package com.example.coding.graphs.flowsandcuts.exercises.optional;

/**
 * Problem: Maximum Network Flow
 *
 * <p>You are given a directed network of {@code n} servers labeled {@code 0} to {@code n - 1},
 * a list of directed communication links {@code edges}, a {@code source} server, and a
 * {@code sink} server. Each link {@code edges[i] = [u, v, capacity]} can carry at most
 * {@code capacity} units of data per second from {@code u} to {@code v}. Multiple parallel
 * links between the same pair of servers may exist; their capacities add up.
 *
 * <p>Return the maximum total data throughput (maximum flow) that can be routed from
 * {@code source} to {@code sink}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 2 <= n <= 200}</li>
 *   <li>{@code 0 <= source, sink < n}, {@code source != sink}</li>
 *   <li>{@code 0 <= u, v < n}, {@code capacity >= 0}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Example 1:
 *   n = 6, source = 0, sink = 5
 *   edges = [[0,1,16], [0,2,13], [1,2,10], [1,3,12], [2,1,4],
 *            [2,4,14], [3,2,9], [3,5,20], [4,3,7], [4,5,4]]
 *   Output: 23
 *   Explanation: Route 12 units along 0 -> 1 -> 3 -> 5, 4 units along 0 -> 2 -> 4 -> 5,
 *     and 7 units along 0 -> 2 -> 4 -> 3 -> 5 for 12 + 4 + 7 = 23 total flow. This saturates
 *     the s-t cut ({0, 1, 2, 4}, {3, 5}) with edges [1, 3] (12), [4, 3] (7), and [4, 5] (4).
 *
 * Example 2:
 *   n = 3, source = 0, sink = 2
 *   edges = [[0,1,5], [0,1,3], [1,2,7]]
 *   Output: 7
 *   Explanation: The two parallel edges from 0 to 1 combine to a capacity of 5 + 3 = 8,
 *     but the single outgoing link [1, 2] has capacity 7, bottlenecking max flow at min(8, 7) = 7.
 * </pre>
 *
 * <p>Technique: Ford-Fulkerson Algorithm (Edmonds-Karp BFS augmenting paths and residual graph)
 * / Network Traffic Routing (FlowsAndCuts.md: "Ford-Fulkerson Algorithm", "Applications").
 */
public class MaximumNetworkFlow {

    /**
     * Computes the maximum flow from {@code source} to {@code sink}.
     *
     * @param n      number of vertices labeled 0..n-1
     * @param edges  directed edges [u, v, capacity]
     * @param source source vertex
     * @param sink   sink vertex
     * @return maximum flow from source to sink
     */
    public static int maxFlow(int n, int[][] edges, int source, int sink) {
        // TODO: Implement Edmonds-Karp / Ford-Fulkerson using a residual capacity matrix and BFS.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("CLRS 6-node network", 23, maxFlow(
                6,
                new int[][]{
                        {0, 1, 16}, {0, 2, 13}, {1, 2, 10}, {1, 3, 12}, {2, 1, 4},
                        {2, 4, 14}, {3, 2, 9}, {3, 5, 20}, {4, 3, 7}, {4, 5, 4}
                },
                0, 5
        ));

        check("Parallel edges with bottleneck", 7, maxFlow(
                3,
                new int[][]{{0, 1, 5}, {0, 1, 3}, {1, 2, 7}},
                0, 2
        ));

        check("Disconnected source and sink", 0, maxFlow(
                4,
                new int[][]{{0, 1, 5}, {2, 3, 5}},
                0, 3
        ));

        check("Single direct edge", 42, maxFlow(
                2,
                new int[][]{{0, 1, 42}},
                0, 1
        ));

        check("Zero capacity link blocks flow", 0, maxFlow(
                3,
                new int[][]{{0, 1, 0}, {1, 2, 5}},
                0, 2
        ));
    }
}
