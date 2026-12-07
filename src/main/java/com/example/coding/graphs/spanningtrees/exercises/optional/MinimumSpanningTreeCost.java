package com.example.coding.graphs.spanningtrees.exercises.optional;

/**
 * Minimum Spanning Tree Cost (Adjacency List / Prim's Algorithm).
 *
 * <p>Given an undirected weighted graph with {@code n} vertices labeled {@code 0} to {@code n - 1}
 * and a list of weighted edges {@code edges}, where {@code edges[i] = [u, v, w]} represents an
 * undirected edge between {@code u} and {@code v} of weight {@code w}, return the total weight of a
 * Minimum Spanning Tree (MST) of the graph. If the graph is not connected and no spanning tree
 * exists, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= edges.length <= 10^5}</li>
 *   <li>{@code 0 <= u, v < n}, {@code 0 <= w <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, edges = [[0,1,10],[0,2,6],[0,3,5],[1,3,15],[2,3,4]]
 * Output: 19
 * Explanation: Pick (2,3) weight 4 and (0,3) weight 5 to connect {0,2,3} (skipping (0,2)
 *              weight 6), then (0,1) weight 10 over (1,3) weight 15; total = 4 + 5 + 10 = 19.
 *
 * Input: n = 3, edges = [[0,1,5],[1,2,3],[0,2,1]]
 * Output: 4
 * Explanation: Pick the two cheapest edges (0,2) weight 1 and (1,2) weight 3 to span vertices
 *              {0,1,2} (skipping (0,1) weight 5), giving total weight 1 + 3 = 4.
 * </pre>
 *
 * <p>Technique: Prim's Algorithm using adjacency lists, {@code weight[]}, {@code visited[]}, and a
 * min-heap {@code PriorityQueue} (see {@code SpanningTrees.md} -> "Prim’s Algorithm").
 */
public class MinimumSpanningTreeCost {

    /**
     * Computes the total weight of the Minimum Spanning Tree, or {@code -1} if disconnected.
     *
     * @param n number of vertices {@code 0..n-1}
     * @param edges undirected weighted edges {@code [u, v, w]}
     * @return total weight of the MST, or {@code -1} if the graph is not connected
     */
    public static int spanningTreeCost(int n, int[][] edges) {
        // TODO: Build adjacency list and implement Prim's algorithm with a PriorityQueue.
        return 0;
    }

    public static void main(String[] args) {
        verify("Example 1 (4 vertices)", 19,
                spanningTreeCost(4, new int[][]{{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}}));
        verify("Example 2 (triangle)", 4,
                spanningTreeCost(3, new int[][]{{0, 1, 5}, {1, 2, 3}, {0, 2, 1}}));
        verify("Disconnected graph", -1,
                spanningTreeCost(4, new int[][]{{0, 1, 2}, {2, 3, 3}}));
        verify("Single vertex", 0,
                spanningTreeCost(1, new int[][]{}));
        verify("Parallel edges and self-loop", 5,
                spanningTreeCost(3, new int[][]{{0, 0, 1}, {0, 1, 7}, {0, 1, 2}, {1, 2, 3}, {0, 2, 6}}));
    }

    private static void verify(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }
}
