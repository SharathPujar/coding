package com.example.coding.graphs.exercises.optional;

/**
 * Network Delay Time
 *
 * You are given a network of n nodes, labeled from 1 to n,
 * and a list of travel times as directed weighted edges times[i] = (u, v, w),
 * where u is the source node, v is the target node, and w is
 * the time it takes for a signal to travel from u to v.
 * We send a signal from a given node k. Return the minimum time it takes for
 * all n nodes to receive the signal. If it is impossible for all n nodes
 * to receive the signal, return -1.
 *
 * Constraints:
 * - 1 <= k <= n <= 100
 * - 1 <= times.length <= 6000
 * - 0 <= w <= 100
 *
 * Examples:
 * Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
 * Output: 2
 * Explanation: Starting from node 2 (time 0), the signal reaches nodes 1 and 3 in 1 unit
 * and node 4 via 2 -> 3 -> 4 in 2 units; the maximum arrival time is 2.
 *
 * Input: times = [[1,2,1]], n = 2, k = 2
 * Output: -1
 * Explanation: The only edge goes from 1 to 2, so a signal starting at node 2 has no
 * outgoing edges and can never reach node 1.
 *
 * Technique: Single-source Shortest Path in a weighted directed graph (Dijkstra's algorithm).
 * (Graphs.md: "# Shortest Paths")
 */
public class P04_NetworkDelayTime {

    public static int networkDelayTime(int[][] times, int n, int k) {
        // TODO: Implement Dijkstra's algorithm with a min-heap (PriorityQueue).
        return -1;
    }

    private static void runTest(String name, int[][] times, int n, int k, int expected) {
        int actual = networkDelayTime(times, n, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("4-node broadcast", new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2, 2);
        runTest("2-node reachable", new int[][]{{1, 2, 1}}, 2, 1, 1);
        runTest("Unreachable node", new int[][]{{1, 2, 1}}, 2, 2, -1);
        runTest("Single node", new int[][]{}, 1, 1, 0);
        runTest("Shorter indirect path", new int[][]{{1, 2, 1}, {2, 3, 2}, {1, 3, 10}}, 3, 1, 3);
    }
}
