package com.example.coding.graphs.datastructures.unionfind.exercises;

import java.util.Arrays;

/**
 * Graph Valid Tree.
 *
 * <p>Problem: You have a graph of {@code n} nodes labeled from {@code 0} to {@code n - 1}.
 * You are given an integer {@code n} and a list of undirected {@code edges} where
 * {@code edges[i] = [ai, bi]}. Return {@code true} if the edges of the given graph make up
 * a valid tree (acyclic and fully connected), and {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 2000}</li>
 *   <li>{@code 0 <= edges.length <= 5000}</li>
 *   <li>{@code 0 <= ai, bi < n}, {@code ai != bi}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]} -&gt; {@code true}</li>
 *   <li>{@code n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]} -&gt; {@code false}</li>
 * </ul>
 *
 * <p>Technique: Usages &gt; Cycle Detection in Graphs.
 */
public class GraphValidTree {

    /**
     * Checks whether the given undirected graph forms a valid tree.
     *
     * @param n     number of nodes
     * @param edges undirected edges
     * @return {@code true} if acyclic and single connected component; {@code false} otherwise
     */
    public static boolean validTree(int n, int[][] edges) {
        // TODO: Verify edge count == n - 1 and use Union-Find to detect cycles and connectivity.
        return false;
    }

    public static void main(String[] args) {
        check("Valid tree", 5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 4}}, true);
        check("Contains cycle", 5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}}, false);
        check("Disconnected with cycle", 4, new int[][]{{0, 1}, {1, 2}, {2, 0}}, false);
        check("Disconnected forest", 4, new int[][]{{0, 1}, {2, 3}}, false);
        check("Single node tree", 1, new int[][]{}, true);
    }

    private static void check(String name, int n, int[][] edges, boolean expected) {
        boolean actual = validTree(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, edges=%s): expected=%b, actual=%b%n",
                status, name, n, Arrays.deepToString(edges), expected, actual);
    }
}
