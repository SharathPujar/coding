package com.example.coding.graphs.exercises.optional;

/**
 * Strongly Connected Components
 *
 * Given a directed graph with n vertices labeled 0 to n - 1
 * and a list of directed edges edges where edges[i] = [u, v] represents
 * a directed edge from u to v, return the number of strongly connected
 * components (SCCs) in the graph.
 * A strongly connected component is a maximal subset of vertices in which every vertex
 * is reachable from every other vertex in the subset.
 *
 * Constraints:
 * - 0 <= n <= 10^5
 * - 0 <= edges.length <= 2 * 10^5
 * - 0 <= u, v < n
 *
 * Examples:
 * Input: n = 5, edges = [[1,0],[0,2],[2,1],[0,3],[3,4]]
 * Output: 3 ({0,1,2}, {3}, {4})
 * Explanation: Vertices {0, 1, 2} form a directed cycle (0 -> 2 -> 1 -> 0) in one SCC,
 * while 0 -> 3 -> 4 has no return paths, leaving {3} and {4} as separate SCCs (3 total).
 *
 * Input: n = 4, edges = [[0,1],[1,2],[2,3],[3,0]]
 * Output: 1
 * Explanation: The edges form a single directed cycle 0 -> 1 -> 2 -> 3 -> 0 visiting all 4
 * vertices, so all vertices are mutually reachable in 1 SCC.
 *
 * Technique: Strongly Connected Components (Kosaraju's two-pass DFS or Tarjan's algorithm).
 * (Graphs.md: "# Strong Connectivity")
 */
public class P05_StronglyConnectedComponents {

    public static int countStronglyConnectedComponents(int n, int[][] edges) {
        // TODO: Implement Kosaraju's or Tarjan's algorithm to count SCCs.
        return 0;
    }

    private static void runTest(String name, int n, int[][] edges, int expected) {
        int actual = countStronglyConnectedComponents(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Three SCCs", 5, new int[][]{{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}, 3);
        runTest("Single cycle SCC", 4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}}, 1);
        runTest("DAG (each vertex is an SCC)", 4, new int[][]{{0, 1}, {1, 2}, {2, 3}}, 4);
        runTest("Two cycles linked one-way", 4, new int[][]{{0, 1}, {1, 0}, {1, 2}, {2, 3}, {3, 2}}, 2);
        runTest("Isolated vertices", 3, new int[][]{}, 3);
        runTest("Empty graph", 0, new int[][]{}, 0);
    }
}
