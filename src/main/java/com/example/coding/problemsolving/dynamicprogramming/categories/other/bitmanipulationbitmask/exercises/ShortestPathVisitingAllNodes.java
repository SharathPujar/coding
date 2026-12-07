package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises;

/**
 * Shortest Path Visiting All Nodes
 *
 * <p>You have an undirected, connected graph of {@code n} nodes labeled from {@code 0} to
 * {@code n - 1}. You are given an array {@code graph} where {@code graph[i]} is a list of all the
 * nodes connected with node {@code i} by an edge. Return the length of the shortest path that
 * visits every node. You may start and stop at any node, you may revisit nodes multiple times, and
 * you may reuse edges.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= graph.length <= 12}</li>
 *   <li>{@code graph} is connected and has no self-loops or parallel edges.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code graph = [[1, 2, 3], [0], [0], [0]]} -&gt; Output: {@code 4}
 *       (e.g. {@code 1 -> 0 -> 2 -> 0 -> 3})</li>
 *   <li>Input: {@code graph = [[1], [0, 2, 4], [1, 3, 4], [2], [1, 2]]} -&gt; Output: {@code 4}
 *       (e.g. {@code 0 -> 1 -> 4 -> 2 -> 3})</li>
 * </ul>
 *
 * <p>Technique practised: Bitmask State Graph Search (BFS / DP with {@code (mask, node)} state,
 * a TSP-style Bitmask DP variant)
 * (see {@code BitManipulationBitmask.md} - "Traveling Salesman Problem (TSP) - Bit Mask DP" and
 * "Problems List").
 */
public class ShortestPathVisitingAllNodes {

    public static int shortestPathLength(int[][] graph) {
        // TODO: Implement multi-source BFS or Bitmask DP over (visitedMask, currentNode).
        return 0;
    }

    private static void runTest(String name, int[][] graph, int expected) {
        int actual = shortestPathLength(graph);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | n=%d | expected=%d | actual=%d%n",
                status, name, graph.length, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Single node", new int[][]{{}}, 0);
        runTest("Two nodes", new int[][]{{1}, {0}}, 1);
        runTest("Triangle", new int[][]{{1, 2}, {0, 2}, {0, 1}}, 2);
        runTest("Star graph", new int[][]{{1, 2, 3}, {0}, {0}, {0}}, 4);
        runTest("5-node graph", new int[][]{{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}}, 4);
    }
}
