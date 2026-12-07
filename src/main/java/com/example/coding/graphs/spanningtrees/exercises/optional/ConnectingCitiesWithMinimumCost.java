package com.example.coding.graphs.spanningtrees.exercises.optional;

/**
 * Connecting Cities With Minimum Cost (LeetCode 1135).
 *
 * <p>There are {@code n} cities labeled from {@code 1} to {@code n}. You are given
 * {@code connections}, where {@code connections[i] = [xi, yi, costi]} indicates that the cost of
 * connecting city {@code xi} and city {@code yi} (bidirectional connection) is {@code costi}.
 *
 * <p>Return the minimum cost to connect all the {@code n} cities such that there is at least one
 * path between every pair of cities. If it is impossible to connect all the {@code n} cities,
 * return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code 0 <= connections.length <= 10^4}</li>
 *   <li>{@code 1 <= xi, yi <= n}</li>
 *   <li>{@code 0 <= costi <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 3, connections = [[1,2,5],[1,3,6],[2,3,1]]
 * Output: 6
 * Explanation: Sort edges by cost: (2,3,1), (1,2,5), (1,3,6). Pick (2,3) (cost 1) and (1,2)
 *              (cost 5) for total cost 1 + 5 = 6; (1,3) is skipped since all 3 cities are connected.
 *
 * Input: n = 4, connections = [[1,2,3],[3,4,4]]
 * Output: -1
 * Explanation: Edges connect {1,2} and {3,4} into two separate components, leaving only 2 edges
 *              when n - 1 = 3 edges are needed to connect all 4 cities.
 * </pre>
 *
 * <p>Technique: Kruskal's Algorithm (see {@code SpanningTrees.md} -> "Kruskal’s Algorithm").
 */
public class ConnectingCitiesWithMinimumCost {

    /**
     * Computes the minimum cost to connect all {@code n} cities, or {@code -1} if impossible.
     *
     * @param n number of cities labeled {@code 1..n}
     * @param connections bidirectional weighted edges {@code [u, v, cost]}
     * @return minimum spanning tree total cost, or {@code -1} if disconnected
     */
    public static int minimumCost(int n, int[][] connections) {
        // TODO: Sort edges by cost and apply Kruskal's algorithm with Disjoint Set Union (Union-Find).
        return 0;
    }

    public static void main(String[] args) {
        verify("Example 1 (3 cities)", 6, minimumCost(3, new int[][]{{1, 2, 5}, {1, 3, 6}, {2, 3, 1}}));
        verify("Example 2 (disconnected)", -1, minimumCost(4, new int[][]{{1, 2, 3}, {3, 4, 4}}));
        verify("Single city", 0, minimumCost(1, new int[][]{}));
        verify("Two cities no edges", -1, minimumCost(2, new int[][]{}));
        verify("Parallel edges and self-loop", 7,
                minimumCost(3, new int[][]{{1, 1, 2}, {1, 2, 10}, {1, 2, 3}, {2, 3, 4}, {1, 3, 8}}));
        verify("Zero-cost edges", 5,
                minimumCost(4, new int[][]{{1, 2, 0}, {2, 3, 0}, {3, 4, 5}, {1, 4, 10}}));
    }

    private static void verify(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }
}
