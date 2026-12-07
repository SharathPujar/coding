package com.example.coding.graphs.strongconnectivity.exercises.optional;

/**
 * Problem: Check if a Directed Graph is Strongly Connected
 *
 * <p>Given {@code n} vertices labeled {@code 0} to {@code n - 1} and a list of directed
 * {@code edges} where {@code edges[i] = [u, v]} represents a directed edge from {@code u} to
 * {@code v}, determine whether the graph is strongly connected. A directed graph is strongly
 * connected if there is a directed path from every vertex to every other vertex in the graph.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>{@code 0 <= u, v < n}</li>
 * </ul></p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 4, edges = [[0, 1], [1, 2], [2, 3], [3, 0]]
 * Output: true
 * Explanation: The edges form a directed cycle 0 -> 1 -> 2 -> 3 -> 0 covering all
 *              4 vertices, so there is a directed path between every pair of vertices.
 *
 * Input:  n = 3, edges = [[0, 1], [1, 2]]
 * Output: false
 * Explanation: The edges form a one-way chain 0 -> 1 -> 2; vertex 2 cannot reach 0 or 1
 *              (and 1 cannot reach 0), so the graph is not strongly connected.
 * </pre></p>
 *
 * <p>Technique: Strong Connectivity definition and Kosaraju's Algorithm (see StrongConnectivity.md:
 * "Strong Connectivity" and "Kosaraju's Algorithm").</p>
 */
public class IsStronglyConnected {

    /**
     * Returns {@code true} if the directed graph with {@code n} vertices and {@code edges}
     * is strongly connected, or {@code false} otherwise.
     */
    public static boolean isStronglyConnected(int n, int[][] edges) {
        // TODO: Implement strong connectivity check (e.g., Kosaraju's two-pass DFS or reachability on G and G^T).
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single vertex", true, isStronglyConnected(1, new int[][] {}));
        check("two vertices one-way", false, isStronglyConnected(2, new int[][] {{0, 1}}));
        check("two vertices cycle", true, isStronglyConnected(2, new int[][] {{0, 1}, {1, 0}}));
        check("four vertices cycle", true, isStronglyConnected(4, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 0}}));
        check("two disconnected cycles", false, isStronglyConnected(4, new int[][] {{0, 1}, {1, 0}, {2, 3}, {3, 2}}));
        check("two SCCs linked one-way", false, isStronglyConnected(5, new int[][] {{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 3}}));
        check("figure-eight overlapping cycles", true, isStronglyConnected(5, new int[][] {{0, 1}, {1, 2}, {2, 0}, {0, 3}, {3, 4}, {4, 0}}));
        check("isolated vertex among cycle", false, isStronglyConnected(3, new int[][] {{0, 1}, {1, 0}}));
    }
}
