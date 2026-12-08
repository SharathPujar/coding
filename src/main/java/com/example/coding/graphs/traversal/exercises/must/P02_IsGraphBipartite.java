package com.example.coding.graphs.traversal.exercises.must;

/**
 * Is Graph Bipartite?
 *
 * There is an undirected graph with n nodes, where each node is numbered between
 * 0 and n - 1. You are given a 2D array graph, where graph[u] is an
 * array of nodes that node u is adjacent to. More formally, for each v in
 * graph[u], there is an undirected edge between node u and node v. The
 * graph has no self-edges, no parallel edges, and may not be connected.
 *
 * A graph is bipartite if the nodes can be partitioned into two independent sets A and
 * B such that every edge in the graph connects a node in set A and a node in set
 * B. Return true if and only if it is bipartite.
 *
 * Constraints:
 * - 0 <= graph.length <= 100
 * - 0 <= graph[u].length < graph.length
 * - 0 <= graph[u][i] < graph.length
 *
 * Examples:
 * Input: graph = [[1,3],[0,2],[1,3],[0,2]]
 * Output: true
 * Explanation: Coloring node 0 as A forces neighbors 1 and 3 to B, and their neighbor 2 to A;
 * every edge (0-1, 0-3, 1-2, 2-3) connects {0, 2} and {1, 3} with no conflict.
 *
 * Input: graph = [[1,2,3],[0,2],[0,1,3],[0,2]]
 * Output: false
 * Explanation: Nodes 0, 1, and 2 form an odd cycle (edges 0-1, 1-2, 0-2): coloring 0 as A
 * forces 1 and 2 to B, creating a conflict on edge 1-2.
 *
 * Technique: Depth First Search (Traversal.md - "Depth First Search" / "Applications: Bipartiteness check").
 */
public class P02_IsGraphBipartite {

    /**
     * Determines whether the given undirected graph is bipartite using 2-coloring.
     *
     * @param graph adjacency list representation of the undirected graph
     * @return true if the graph is bipartite, false otherwise
     */
    public static boolean isBipartite(int[][] graph) {
        // TODO: Implement using DFS 2-coloring across all connected components.
        return false;
    }

    public static void main(String[] args) {
        runTest("4-cycle (bipartite)", new int[][]{
                {1, 3}, {0, 2}, {1, 3}, {0, 2}
        }, true);

        runTest("4-cycle with chord (odd cycle)", new int[][]{
                {1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}
        }, false);

        runTest("Disconnected bipartite components", new int[][]{
                {}, {2}, {1}, {}
        }, true);

        runTest("Disconnected with odd cycle component", new int[][]{
                {1}, {0}, {3, 4}, {2, 4}, {2, 3}
        }, false);

        runTest("Single node", new int[][]{
                {}
        }, true);

        runTest("Empty graph", new int[0][], true);
    }

    private static void runTest(String name, int[][] graph, boolean expected) {
        boolean actual = isBipartite(graph);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%b, actual=%b%n", status, name, expected, actual);
    }
}
