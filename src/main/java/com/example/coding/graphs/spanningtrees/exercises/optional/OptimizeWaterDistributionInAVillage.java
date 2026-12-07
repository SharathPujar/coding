package com.example.coding.graphs.spanningtrees.exercises.optional;

/**
 * Optimize Water Distribution in a Village (LeetCode 1168).
 *
 * <p>There are {@code n} houses in a village. We want to supply water for all the houses by
 * building wells and laying pipes.
 *
 * <p>For each house {@code i} (1-indexed from {@code 1} to {@code n}), we can either build a well
 * inside it directly with cost {@code wells[i - 1]}, or pipe in water from another well to it.
 * The costs to lay pipes between houses are given by the array {@code pipes}, where each
 * {@code pipes[j] = [house1j, house2j, costj]} represents the cost to connect {@code house1j} and
 * {@code house2j} together using a pipe (connections are bidirectional).
 *
 * <p>Return the minimum total cost to supply water to all houses.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^4}</li>
 *   <li>{@code wells.length == n}, {@code 0 <= wells[i] <= 10^5}</li>
 *   <li>{@code 0 <= pipes.length <= 10^4}</li>
 *   <li>{@code 1 <= house1j, house2j <= n}, {@code 0 <= costj <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 3, wells = [1,2,2], pipes = [[1,2,1],[2,3,1]]
 * Output: 3
 * Explanation: Build a well in house 1 (cost 1) and lay pipes 1-2 (cost 1) and 2-3 (cost 1)
 *              instead of wells at houses 2 and 3 (cost 2 each), giving total cost 1 + 1 + 1 = 3.
 *
 * Input: n = 2, wells = [1,1], pipes = [[1,2,1],[1,2,2]]
 * Output: 2
 * Explanation: With virtual node 0, the cheapest edges all have cost 1: either two wells
 *              (0,1)+(0,2) = 1 + 1 = 2, or one well and pipe [1,2,1] = 1 + 1 = 2 (pipe [1,2,2] costs more).
 * </pre>
 *
 * <p>Technique: Kruskal's Algorithm with a virtual source node (see {@code SpanningTrees.md} ->
 * "Kruskal’s Algorithm").
 */
public class OptimizeWaterDistributionInAVillage {

    /**
     * Finds the minimum total cost to supply water to all {@code n} houses.
     *
     * @param n number of houses labeled {@code 1..n}
     * @param wells {@code wells[i]} is the cost to build a well at house {@code i + 1}
     * @param pipes bidirectional pipe edges {@code [house1, house2, cost]}
     * @return minimum total cost to supply water to every house
     */
    public static int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        // TODO: Add virtual node 0 connected to each house i with weight wells[i - 1], then run Kruskal's MST.
        return 0;
    }

    public static void main(String[] args) {
        verify("Example 1", 3,
                minCostToSupplyWater(3, new int[]{1, 2, 2}, new int[][]{{1, 2, 1}, {2, 3, 1}}));
        verify("Example 2", 2,
                minCostToSupplyWater(2, new int[]{1, 1}, new int[][]{{1, 2, 1}, {1, 2, 2}}));
        verify("Single house", 5,
                minCostToSupplyWater(1, new int[]{5}, new int[][]{}));
        verify("Expensive pipe skipped for wells", 10,
                minCostToSupplyWater(4, new int[]{3, 4, 5, 2}, new int[][]{{1, 2, 10}, {3, 4, 1}}));
        verify("No pipes", 13,
                minCostToSupplyWater(3, new int[]{4, 7, 2}, new int[][]{}));
    }

    private static void verify(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }
}
