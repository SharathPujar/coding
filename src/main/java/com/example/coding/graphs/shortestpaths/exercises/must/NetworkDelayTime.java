package com.example.coding.graphs.shortestpaths.exercises.must;

/**
 * Network Delay Time (LeetCode 743).
 *
 * <p>You are given a network of {@code n} nodes, labeled from {@code 1} to {@code n}. You are also
 * given {@code times}, a list of travel times as directed edges {@code times[i] = [u_i, v_i, w_i]},
 * where {@code u_i} is the source node, {@code v_i} is the target node, and {@code w_i} is the
 * non-negative time it takes for a signal to travel from source to target.
 *
 * <p>Return the minimum time it takes for all {@code n} nodes to receive a signal sent from node
 * {@code k}. If it is impossible for all {@code n} nodes to receive the signal, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= n <= 100}</li>
 *   <li>{@code 0 <= times.length <= 6000}</li>
 *   <li>{@code 0 <= w_i <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
 * Output: 2
 * Explanation: Signal starts at node 2 (time 0), reaches nodes 1 and 3 at time 1 (2->1, 2->3),
 *              and reaches node 4 at time 2 via 2 -> 3 -> 4. Max arrival time across all 4 nodes is 2.
 *
 * Input: times = [[1,2,1]], n = 2, k = 2
 * Output: -1
 * Explanation: Signal starts at node 2, which has no outgoing edges (the only edge is 1 -> 2).
 *              Node 1 is unreachable, so not all nodes receive the signal (-1).
 * </pre>
 *
 * <p>Technique: Dijkstra's single-source shortest path with a priority queue — see
 * {@code ShortestPaths.md}, section "Dijkstra's".
 */
public class NetworkDelayTime {

    public static int networkDelayTime(int[][] times, int n, int k) {
        // TODO: Implement using Dijkstra's algorithm starting from node k
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard 4-node network", 2,
                networkDelayTime(new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2));

        check("two nodes reachable", 1,
                networkDelayTime(new int[][]{{1, 2, 1}}, 2, 1));

        check("unreachable node returns -1", -1,
                networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2));

        check("single node delay is 0", 0,
                networkDelayTime(new int[][]{}, 1, 1));

        check("indirect shorter path overrides direct edge", 3,
                networkDelayTime(new int[][]{{1, 2, 1}, {2, 3, 2}, {1, 3, 10}}, 3, 1));
    }
}
