package com.example.coding.graphs.directedgraphs.exercises.must;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Find Eventual Safe States
 *
 * <p>There is a directed graph of {@code n} nodes with each node labeled from {@code 0} to
 * {@code n - 1}. The graph is represented by a 0-indexed 2D integer array {@code graph} where
 * {@code graph[i]} is an array of nodes adjacent to node {@code i}, meaning there is a directed
 * edge from node {@code i} to each node in {@code graph[i]}.
 *
 * <p>A node is a <em>terminal node</em> if there are no outgoing edges. A node is a
 * <em>safe node</em> if every possible path starting from that node leads to a terminal node
 * (or another safe node) — equivalently, no path starting from it can enter a cycle.
 *
 * <p>Return a list containing all the safe nodes of the graph, sorted in ascending order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= graph.length <= 10^4}</li>
 *   <li>{@code 0 <= graph[i].length <= n}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  graph = [[1, 2], [2, 3], [5], [0], [5], [], []]
 * Output: [2, 4, 5, 6]
 * Explanation: Nodes 5 and 6 are terminal. Paths from 2 and 4 only reach 5.
 *              Nodes 0, 1, 3 can enter the cycle 0 -> 1 -> 3 -> 0.
 *
 * Input:  graph = [[1, 2, 3, 4], [1, 2], [3, 4], [0, 4], []]
 * Output: [4]
 * Explanation: Only node 4 is terminal. Node 1 has self-loop 1 -> 1, while nodes 0, 2, and 3
 *              can reach the cycle 0 -> 2 -> 3 -> 0 (or 0 -> 3 -> 0), leaving only [4] safe.
 * </pre>
 *
 * <p>Technique: Cycle Detection in Directed Graphs (3-state DFS / {@code visited} + {@code inStack}
 * or reverse-graph Kahn's topological sort) — see {@code DirectedGraphs.md} section
 * "Topological Sort -> Cycle detection".
 */
public class FindEventualSafeStates {

    public static List<Integer> eventualSafeNodes(int[][] graph) {
        // TODO: Identify all nodes that cannot reach any directed cycle.
        return new ArrayList<>();
    }

    private static void checkCase(String name, int[][] graph, List<Integer> expected) {
        List<Integer> actual = eventualSafeNodes(graph);
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%s, actual=%s (graph=%s)%n",
                status, name, expected, actual, Arrays.deepToString(graph));
    }

    public static void main(String[] args) {
        checkCase("example with cycle and terminals",
                new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}},
                List.of(2, 4, 5, 6));
        checkCase("self loop and shared cycle",
                new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}},
                List.of(4));
        checkCase("all safe DAG",
                new int[][]{{}, {0, 2, 3, 4}, {3}, {4}, {}},
                List.of(0, 1, 2, 3, 4));
        checkCase("single node self-loop",
                new int[][]{{0}},
                List.of());
        checkCase("single terminal node",
                new int[][]{{}},
                List.of(0));
        checkCase("disconnected cycle and terminal",
                new int[][]{{1}, {0}, {}},
                List.of(2));
    }
}
