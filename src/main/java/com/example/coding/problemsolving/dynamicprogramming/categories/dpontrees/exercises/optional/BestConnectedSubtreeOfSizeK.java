package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

/**
 * Best Connected Subtree of Size K (Tree Knapsack).
 *
 * <p>Given an undirected tree with {@code n} nodes labeled {@code 0} to {@code n - 1},
 * an integer array {@code values} where {@code values[i]} is the value of node {@code i}
 * (values may be negative), {@code n - 1} edges, and an integer {@code k}
 * ({@code 1 <= k <= n}), return the maximum total value of a connected subset of
 * exactly {@code k} nodes in the tree.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= k &lt;= n &lt;= 500</li>
 *   <li>-10^4 &lt;= values[i] &lt;= 10^4</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 5, values = [1, 2, 3, 4, 5], edges = [[0,1],[0,2],[1,3],[1,4]], k = 3
 * Output: 11
 * Explanation: Picking nodes {1, 3, 4} (edges [1,3] and [1,4]) forms a connected 3-node subtree with sum 2 + 4 + 5 = 11.
 *              Any connected 3-node set containing root 0 (e.g., {0, 1, 4} = 8 or {0, 1, 2} = 6) has a smaller sum.
 *
 * Input:  n = 4, values = [-10, 5, 6, 7], edges = [[0,1],[0,2],[0,3]], k = 2
 * Output: -3
 * Explanation: Leaves 1, 2, and 3 are only connected through center node 0, so any 2-node connected set must include node 0.
 *              Pairing node 0 (-10) with the largest leaf, node 3 (7), gives the maximum sum -10 + 7 = -3.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 7 - Extra dimension in the state (count or position)
 * (see {@code DPOnTrees.md}, section "Pattern 7: Extra dimension in the state (count or position)").</p>
 */
public class BestConnectedSubtreeOfSizeK {

    public static int maxConnectedSubtreeSum(int n, int[] values, int[][] edges, int k) {
        // TODO: Compute dp[v][j] = max value of a connected j-node set inside v's subtree containing v, merging children like 0/1 knapsack.
        return 0;
    }

    private static void runTest(String name, int n, int[] values, int[][] edges, int k, int expected) {
        int actual = maxConnectedSubtreeSum(n, values, edges, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Best subtree not at root",
                5, new int[]{1, 2, 3, 4, 5}, new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}}, 3, 11);
        runTest("Single negative node",
                1, new int[]{-5}, new int[][]{}, 1, -5);
        runTest("Star with negative center, k = 2",
                4, new int[]{-10, 5, 6, 7}, new int[][]{{0, 1}, {0, 2}, {0, 3}}, 2, -3);
        runTest("Star with negative center, k = 1",
                4, new int[]{-10, 5, 6, 7}, new int[][]{{0, 1}, {0, 2}, {0, 3}}, 1, 7);
        runTest("Mixed signs, k = 4",
                6, new int[]{3, -2, 4, 5, -1, 6}, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 4}, {2, 5}}, 4, 12);
        runTest("Mixed signs, k = 5",
                6, new int[]{3, -2, 4, 5, -1, 6}, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 4}, {2, 5}}, 5, 16);
    }
}
