package com.example.coding.graphs.exercises;

/**
 * Network Delay Time
 *
 * <p>You are given a network of {@code n} nodes, labeled from {@code 1} to {@code n},
 * and a list of travel times as directed weighted edges {@code times[i] = (u, v, w)},
 * where {@code u} is the source node, {@code v} is the target node, and {@code w} is
 * the time it takes for a signal to travel from {@code u} to {@code v}.
 * We send a signal from a given node {@code k}. Return the minimum time it takes for
 * all {@code n} nodes to receive the signal. If it is impossible for all {@code n} nodes
 * to receive the signal, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= k &lt;= n &lt;= 100</li>
 *   <li>1 &lt;= times.length &lt;= 6000</li>
 *   <li>0 &lt;= w &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 -&gt; Output: 2</li>
 *   <li>Input: times = [[1,2,1]], n = 2, k = 2 -&gt; Output: -1</li>
 * </ul>
 *
 * <p>Technique: Single-source Shortest Path in a weighted directed graph (Dijkstra's algorithm).
 * (Graphs.md: "# Shortest Paths")
 */
public class NetworkDelayTime {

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
