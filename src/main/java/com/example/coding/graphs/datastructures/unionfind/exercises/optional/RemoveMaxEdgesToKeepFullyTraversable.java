package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Remove Max Number of Edges to Keep Graph Fully Traversable.
 *
 * <p>Problem: Alice and Bob have an undirected graph of {@code n} nodes labeled {@code 1} to {@code n}
 * and {@code edges} where {@code edges[i] = [type, u, v]}:
 * <ul>
 *   <li>{@code type = 1}: Can be traversed by Alice only.</li>
 *   <li>{@code type = 2}: Can be traversed by Bob only.</li>
 *   <li>{@code type = 3}: Can be traversed by both Alice and Bob.</li>
 * </ul>
 * Return the maximum number of edges you can remove so that after removing them, the graph can still
 * be fully traversed by both Alice and Bob, or {@code -1} if Alice and Bob cannot both fully traverse it.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^5}</li>
 *   <li>{@code 0 <= edges.length <= min(10^5, 3 * n * (n - 1) / 2)}</li>
 *   <li>{@code 1 <= type <= 3}, {@code 1 <= u < v <= n}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
 * Output: 2
 * Explanation: Keep shared edges [3,1,2] and [3,2,3] (connecting {1,2,3} for both), plus [1,2,4]
 * for Alice and [2,3,4] for Bob; the remaining 2 edges [1,1,3] and [1,1,2] are redundant.
 *
 * Input: n = 4, edges = [[3,2,3],[1,1,2],[2,3,4]]
 * Output: -1
 * Explanation: Alice cannot reach node 4 (only {1,2,3} is connected) and Bob cannot reach node 1
 * (only {2,3,4} is connected), so full traversal by both is impossible.
 * </pre>
 *
 * <p>Technique: Usages &gt; Network Connectivity Problems.
 */
public class RemoveMaxEdgesToKeepFullyTraversable {

    /**
     * Computes the maximum number of removable edges while keeping full connectivity for both Alice and Bob.
     *
     * @param n     number of nodes (1..n)
     * @param edges typed undirected edges {@code [type, u, v]}
     * @return maximum removable edges or {@code -1}
     */
    public static int maxNumEdgesToRemove(int n, int[][] edges) {
        // TODO: Maintain two DSUs (Alice & Bob); prioritize type-3 shared edges first, then type-1 and type-2.
        return 0;
    }

    public static void main(String[] args) {
        check("Two redundant edges", 4,
                new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 3}, {1, 2, 4}, {1, 1, 2}, {2, 3, 4}}, 2);
        check("All edges needed", 4,
                new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 4}, {2, 1, 4}}, 0);
        check("Not fully traversable", 4,
                new int[][]{{3, 2, 3}, {1, 1, 2}, {2, 3, 4}}, -1);
        check("Single node", 1, new int[][]{}, 0);
    }

    private static void check(String name, int n, int[][] edges, int expected) {
        int actual = maxNumEdgesToRemove(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, edges=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(edges), expected, actual);
    }
}
