package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Connecting Cities With Minimum Cost.
 *
 * <p>Problem: There are {@code n} cities labeled from {@code 1} to {@code n}. You are given
 * {@code connections} where {@code connections[i] = [xi, yi, costi]} indicates that the cost
 * of connecting city {@code xi} and city {@code yi} (bidirectional) is {@code costi}.
 * Return the minimum cost to connect all {@code n} cities such that there is at least one path
 * between every pair of cities, or {@code -1} if it is impossible.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= connections.length <= 10^4}</li>
 *   <li>{@code 1 <= xi, yi <= n}, {@code 0 <= costi <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 3, connections = [[1,2,5],[1,3,6],[2,3,1]]
 * Output: 6
 * Explanation: Pick cheapest edges [2,3,1] (cost 1) and [1,2,5] (cost 5) to connect all 3 cities;
 * [1,3,6] is skipped as 1 and 3 are already connected, giving total cost 1 + 5 = 6.
 *
 * Input: n = 4, connections = [[1,2,3],[3,4,4]]
 * Output: -1
 * Explanation: The edges only form components {1,2} and {3,4}; with no edge between them,
 * all 4 cities cannot be connected.
 * </pre>
 *
 * <p>Technique: Usages &gt; Kruskal's Minimum Spanning Tree (MST) Algorithm.
 */
public class ConnectingCitiesWithMinimumCost {

    /**
     * Returns the minimum spanning tree cost to connect all n cities, or -1 if impossible.
     *
     * @param n           number of cities labeled 1..n
     * @param connections weighted undirected connections {@code [u, v, cost]}
     * @return minimum total cost or {@code -1}
     */
    public static int minimumCost(int n, int[][] connections) {
        // TODO: Sort connections by cost and apply Kruskal's algorithm using Union-Find.
        return 0;
    }

    public static void main(String[] args) {
        check("Three cities MST", 3, new int[][]{{1, 2, 5}, {1, 3, 6}, {2, 3, 1}}, 6);
        check("Disconnected cities", 4, new int[][]{{1, 2, 3}, {3, 4, 4}}, -1);
        check("Single city", 1, new int[][]{}, 0);
        check("Parallel edges", 3, new int[][]{{1, 2, 10}, {1, 2, 2}, {2, 3, 3}, {1, 3, 8}}, 5);
        check("Four cities MST", 4, new int[][]{{1, 2, 1}, {2, 3, 2}, {3, 4, 3}, {1, 4, 10}, {1, 3, 5}}, 6);
    }

    private static void check(String name, int n, int[][] connections, int expected) {
        int actual = minimumCost(n, connections);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, connections=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(connections), expected, actual);
    }
}
