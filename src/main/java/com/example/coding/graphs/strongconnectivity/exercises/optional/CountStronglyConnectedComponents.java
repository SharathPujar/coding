package com.example.coding.graphs.strongconnectivity.exercises.optional;

/**
 * Problem: Count Strongly Connected Components
 *
 * <p>Given {@code n} vertices labeled {@code 0} to {@code n - 1} and a list of directed
 * {@code edges} where {@code edges[i] = [u, v]} represents a directed edge from {@code u} to
 * {@code v}, return the number of strongly connected components (SCCs) in the graph. A strongly
 * connected component is a maximal subset of vertices in which every vertex is reachable from
 * every other vertex in the subset.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>{@code 0 <= u, v < n} (self-loops and parallel edges may be present)</li>
 * </ul></p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 5, edges = [[1, 0], [0, 2], [2, 1], [0, 3], [3, 4]]
 * Output: 3  (components: {0, 1, 2}, {3}, {4})
 * Explanation: Vertices 0, 1, and 2 form a cycle (0 -> 2 -> 1 -> 0), while edges
 *              0 -> 3 -> 4 are one-way only, giving 3 SCCs: {0, 1, 2}, {3}, and {4}.
 *
 * Input:  n = 3, edges = [[0, 1], [1, 2], [2, 0]]
 * Output: 1
 * Explanation: The edges form a single directed cycle 0 -> 1 -> 2 -> 0 visiting all
 *              3 vertices, so every vertex reaches every other and there is 1 SCC.
 * </pre></p>
 *
 * <p>Technique: Kosaraju's Algorithm — two DFS passes using finishing times and the reversed graph
 * (see StrongConnectivity.md: "Kosaraju's Algorithm" / "Implementation").</p>
 */
public class CountStronglyConnectedComponents {

    /**
     * Returns the number of strongly connected components in the directed graph.
     */
    public static int countComponents(int n, int[][] edges) {
        // TODO: Implement Kosaraju's algorithm (DFS finishing order, reverse graph, second DFS pass).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single vertex", 1, countComponents(1, new int[][] {}));
        check("all isolated vertices", 4, countComponents(4, new int[][] {}));
        check("single cycle", 1, countComponents(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
        check("classic three SCCs", 3, countComponents(5, new int[][] {{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}));
        check("directed chain (DAG)", 4, countComponents(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}));
        check("two cycles plus isolated node", 3, countComponents(6, new int[][] {{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 3}}));
        check("self-loops and duplicate edges", 2, countComponents(3, new int[][] {{0, 0}, {0, 1}, {1, 0}, {0, 1}}));
    }
}
