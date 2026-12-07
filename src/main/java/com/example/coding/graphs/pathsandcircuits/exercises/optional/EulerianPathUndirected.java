package com.example.coding.graphs.pathsandcircuits.exercises.optional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Eulerian Path in an Undirected Graph.
 *
 * <p>Problem: Given an undirected graph with {@code n} vertices (labeled {@code 0} to {@code n - 1})
 * and a list of undirected edges {@code edges} (where {@code edges[i] = [u, v]}), return a valid
 * Eulerian path as an ordered list of vertex indices that traverses every edge in the graph
 * exactly once. If no Eulerian path exists, return an empty list.
 *
 * <p>Note: An undirected graph has an Eulerian path if and only if all vertices with non-zero
 * degree belong to a single connected component AND either 0 or 2 vertices have an odd degree.
 * (If there are 0 edges, any single-vertex path such as {@code [0]} is valid when {@code n > 0},
 * or {@code []} when {@code n == 0}.)
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>Self-loops and parallel edges may be present.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 4, edges = [[0, 1], [1, 2], [2, 3], [3, 0], [0, 2]]
 * Output: [0, 1, 2, 0, 3, 2]  (any valid Eulerian path traversing all 5 edges once)
 * Explanation: Vertex degrees are deg(0)=3, deg(1)=2, deg(2)=3, deg(3)=2 in one connected
 *              component; having 2 odd-degree vertices (0 and 2) guarantees a path between them.
 *              Walking 0->1->2->0->3->2 uses [0,1], [1,2], [0,2], [3,0], [2,3] once each.
 *
 * Input:  n = 4, edges = [[0, 1], [0, 2], [0, 3], [1, 2]]
 * Output: [0, 1, 2, 0, 3]  (2 odd-degree vertices: 0 and 3)
 * Explanation: Vertex degrees are deg(0)=3, deg(1)=2, deg(2)=2, deg(3)=1 in one connected
 *              component, so a path must start/end at the 2 odd vertices (0 and 3).
 *              The sequence 0->1->2->0->3 traverses [0,1], [1,2], [0,2], and [0,3] once each.
 *
 * Input:  n = 4, edges = [[0, 1], [2, 3]]
 * Output: []  (disconnected components with edges -> no Eulerian path)
 * Explanation: Edges [0,1] and [2,3] lie in two disconnected components (and give 4 odd-degree
 *              vertices, deg=1 each), so no single walk can traverse every edge; returns [].
 * </pre>
 *
 * <p>Technique practised: Undirected Eulerian Path existence check (odd-degree vertex count and
 * connectivity) and Hierholzer's stack-based edge-removal algorithm (from {@code PathsAndCircuits.md},
 * section "Eulerian Path -> Implementation").
 */
public class EulerianPathUndirected {

    /**
     * Finds an Eulerian path in the given undirected graph, or returns an empty list if none exists.
     *
     * @param n     number of vertices labeled {@code 0} to {@code n - 1}
     * @param edges undirected edges {@code [u, v]}
     * @return vertex sequence of an Eulerian path, or empty list if none exists
     */
    public static List<Integer> findEulerianPath(int n, int[][] edges) {
        // TODO: Implement odd-degree & connectivity check + Hierholzer's algorithm.
        return new ArrayList<>();
    }

    private static void verify(String name, int n, int[][] edges, boolean expectExists, List<Integer> actual) {
        boolean pass;
        String expectedDesc;
        if (!expectExists) {
            expectedDesc = "[] (no Eulerian path)";
            pass = actual != null && actual.isEmpty();
        } else if (edges.length == 0) {
            expectedDesc = n == 0 ? "[]" : "single vertex [v]";
            pass = actual != null && (n == 0 ? actual.isEmpty() : (actual.size() == 1 && actual.get(0) >= 0 && actual.get(0) < n));
        } else {
            expectedDesc = "valid path of length " + (edges.length + 1);
            pass = isValidEulerianPath(n, edges, actual);
        }
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name + " | expected: " + expectedDesc + " | actual: " + actual);
    }

    private static boolean isValidEulerianPath(int n, int[][] edges, List<Integer> path) {
        if (path == null || path.size() != edges.length + 1) {
            return false;
        }
        for (int v : path) {
            if (v < 0 || v >= n) {
                return false;
            }
        }
        Map<String, Integer> remaining = new HashMap<>();
        for (int[] e : edges) {
            String key = edgeKey(e[0], e[1]);
            remaining.put(key, remaining.getOrDefault(key, 0) + 1);
        }
        for (int i = 0; i < path.size() - 1; i++) {
            String key = edgeKey(path.get(i), path.get(i + 1));
            int count = remaining.getOrDefault(key, 0);
            if (count == 0) {
                return false;
            }
            remaining.put(key, count - 1);
        }
        for (int count : remaining.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static String edgeKey(int u, int v) {
        int a = Math.min(u, v);
        int b = Math.max(u, v);
        return a + ":" + b;
    }

    public static void main(String[] args) {
        // 1. Triangle (Eulerian circuit, 0 odd vertices)
        int[][] e1 = {{0, 1}, {1, 2}, {2, 0}};
        verify("triangle_circuit", 3, e1, true, findEulerianPath(3, e1));

        // 2. House / envelope base (2 odd vertices: 0 and 2)
        int[][] e2 = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        verify("two_odd_vertices", 4, e2, true, findEulerianPath(4, e2));

        // 3. Four odd-degree vertices (K4) -> impossible
        int[][] e3 = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}};
        verify("k4_four_odd_vertices", 4, e3, false, findEulerianPath(4, e3));

        // 4. Disconnected components both containing edges -> impossible
        int[][] e4 = {{0, 1}, {2, 3}};
        verify("disconnected_edges", 4, e4, false, findEulerianPath(4, e4));

        // 5. Eulerian circuit with an isolated vertex -> valid (isolated vertex has degree 0)
        int[][] e5 = {{0, 1}, {1, 2}, {2, 0}};
        verify("circuit_with_isolated_vertex", 4, e5, true, findEulerianPath(4, e5));

        // 6. Parallel edges and self-loop
        int[][] e6 = {{0, 0}, {0, 1}, {0, 1}};
        verify("self_loop_and_parallel_edges", 2, e6, true, findEulerianPath(2, e6));

        // 7. Edge case: no edges, single vertex
        int[][] e7 = {};
        verify("no_edges_single_vertex", 1, e7, true, findEulerianPath(1, e7));
    }
}
