package com.example.coding.graphs.pathsandcircuits.exercises.optional;

/**
 * Hamiltonian Path in an Undirected Graph.
 *
 * Problem: Given an undirected graph with n vertices (labeled 0 to n - 1)
 * and a list of undirected edges edges (where edges[i] = [u, v]), determine whether
 * the graph contains a Hamiltonian path — a simple path that visits every vertex 0..n-1
 * exactly once.
 *
 * Constraints:
 * - 1 <= n <= 15
 * - 0 <= edges.length <= n * (n - 1) / 2
 *
 * Examples:
 * Input:  n = 4, edges = [[0, 1], [1, 2], [2, 3], [0, 2]]
 * Output: true  (e.g., path 0 -> 1 -> 2 -> 3 visits all 4 vertices once)
 * Explanation: Using edges [0,1], [1,2], and [2,3], the simple path 0 -> 1 -> 2 -> 3
 * visits all 4 vertices {0, 1, 2, 3} exactly once (1 -> 0 -> 2 -> 3 also works).
 *
 * Input:  n = 4, edges = [[0, 1], [0, 2], [0, 3]]
 * Output: false (star graph with 3 leaves cannot be traversed without revisiting vertex 0)
 * Explanation: Leaves 1, 2, and 3 only connect to center vertex 0 (deg=1 each). A path
 * can enter 0 from at most one leaf and exit to at most one other leaf, so
 * at least one of {1, 2, 3} cannot be visited without revisiting 0.
 *
 * Technique practised: Hamiltonian Path detection via backtracking / bitmask DP
 * (from PathsAndCircuits.md, section "Paths and Circuits" — Hamilton Path).
 */
public class P01_HamiltonianPath {

    /**
     * Returns true if the undirected graph contains a Hamiltonian path visiting all n vertices.
     *
     * @param n     number of vertices labeled 0 to n - 1
     * @param edges undirected edges [u, v]
     * @return true if a Hamiltonian path exists, false otherwise
     */
    public static boolean hasHamiltonianPath(int n, int[][] edges) {
        // TODO: Implement Hamiltonian path check using backtracking or bitmask DP (dp[mask][last]).
        return false;
    }

    private static void verify(String name, boolean expected, boolean actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name + " | expected: " + expected + " | actual: " + actual);
    }

    public static void main(String[] args) {
        // 1. Edge case: single vertex, no edges
        verify("single_vertex", true, hasHamiltonianPath(1, new int[][]{}));

        // 2. Two disconnected vertices
        verify("two_disconnected_vertices", false, hasHamiltonianPath(2, new int[][]{}));

        // 3. Simple path graph 0-1-2-3
        verify("simple_path", true, hasHamiltonianPath(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}));

        // 4. Star graph with 3 leaves (impossible without revisiting center)
        verify("star_graph", false, hasHamiltonianPath(4, new int[][]{{0, 1}, {0, 2}, {0, 3}}));

        // 5. Path exists only if not starting from an internal vertex (e.g., 1-0-2-3; starting at 0 fails)
        verify("non_zero_start_needed", true, hasHamiltonianPath(4, new int[][]{{0, 1}, {0, 2}, {2, 3}}));

        // 6. Disconnected graph with an isolated vertex (triangle 0-1-2 plus isolated 3)
        verify("disconnected_with_cycle", false, hasHamiltonianPath(4, new int[][]{{0, 1}, {1, 2}, {2, 0}}));

        // 7. Petersen-like or cycle with chord (5 vertices, Hamiltonian path exists)
        verify("cycle_with_chord", true, hasHamiltonianPath(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}, {1, 3}}));
    }
}
