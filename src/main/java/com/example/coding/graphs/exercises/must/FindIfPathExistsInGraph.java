package com.example.coding.graphs.exercises.must;

/**
 * Find if Path Exists in Graph
 *
 * <p>Given an undirected graph with {@code n} vertices labeled {@code 0} to {@code n - 1},
 * an array {@code edges} where each {@code edges[i] = [u, v]} denotes a bidirectional edge
 * between {@code u} and {@code v}, and two vertices {@code source} and {@code destination},
 * return {@code true} if there is a valid path from {@code source} to {@code destination},
 * or {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 2 * 10^5</li>
 *   <li>0 &lt;= edges.length &lt;= 2 * 10^5</li>
 *   <li>0 &lt;= u, v, source, destination &lt; n</li>
 *   <li>No duplicate edges and no self-edges.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
 * Output: true
 * Explanation: Vertex 0 connects directly to 2 via edge [2,0] (and also via 0 -> 1 -> 2),
 * so a valid path exists.
 *
 * Input: n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
 * Output: false
 * Explanation: The edges form two disconnected components: {0, 1, 2} and {3, 4, 5}.
 * Since 0 and 5 lie in different components, no path connects them.
 * </pre>
 *
 * <p>Technique: Undirected Adjacency List representation (adding both (u, v) and (v, u) edges)
 * combined with graph reachability. (Graphs.md: "# Representation")
 */
public class FindIfPathExistsInGraph {

    public static boolean validPath(int n, int[][] edges, int source, int destination) {
        // TODO: Build an undirected adjacency list (add both directions) and check reachability.
        return false;
    }

    private static void runTest(String name, int n, int[][] edges, int source, int destination, boolean expected) {
        boolean actual = validPath(n, edges, source, destination);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%s, actual=%s%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Triangle path", 3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 0, 2, true);
        runTest("Disconnected components", 6, new int[][]{{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}}, 0, 5, false);
        runTest("Single node", 1, new int[][]{}, 0, 0, true);
        runTest("Two isolated nodes", 2, new int[][]{}, 0, 1, false);
        runTest("Reverse-directed edge input", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}}, 0, 3, true);
    }
}
