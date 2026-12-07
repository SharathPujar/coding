package com.example.coding.graphs.strongconnectivity.exercises;

/**
 * Problem: Minimum Edges to Make a Directed Graph Strongly Connected
 *
 * <p>Given a directed network with {@code n} nodes labeled {@code 0} to {@code n - 1} and a list
 * of directed {@code edges} where {@code edges[i] = [u, v]} represents a link from {@code u} to
 * {@code v}, find the minimum number of new directed edges that must be added so that the entire
 * graph becomes strongly connected (every node can reach every other node).</p>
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
 * Input:  n = 3, edges = [[0, 1], [1, 2]]
 * Output: 1  (adding [2, 0] makes the graph a single cycle)
 *
 * Input:  n = 4, edges = [[0, 1], [0, 2], [0, 3]]
 * Output: 3  (adding [1, 0], [2, 0], [3, 0] connects all sinks back to the source)
 * </pre></p>
 *
 * <p>Technique: Kosaraju's Algorithm + condensation DAG analysis for network connectivity
 * (see StrongConnectivity.md: "Kosaraju's Algorithm" and "Applications").</p>
 */
public class MinimumEdgesToStronglyConnect {

    /**
     * Returns the minimum number of directed edges to add to make the graph strongly connected.
     */
    public static int minEdgesToAdd(int n, int[][] edges) {
        // TODO: Find SCCs with Kosaraju's algorithm, build the condensation DAG, and count source/sink SCCs.
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single vertex", 0, minEdgesToAdd(1, new int[][] {}));
        check("already strongly connected", 0, minEdgesToAdd(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
        check("directed chain", 1, minEdgesToAdd(3, new int[][] {{0, 1}, {1, 2}}));
        check("out-star from root", 3, minEdgesToAdd(4, new int[][] {{0, 1}, {0, 2}, {0, 3}}));
        check("four isolated vertices", 4, minEdgesToAdd(4, new int[][] {}));
        check("two linked cycles plus isolated", 2, minEdgesToAdd(5, new int[][] {{0, 1}, {1, 0}, {1, 2}, {2, 3}, {3, 2}}));
        check("diamond DAG", 1, minEdgesToAdd(4, new int[][] {{0, 1}, {0, 2}, {1, 3}, {2, 3}}));
    }
}
