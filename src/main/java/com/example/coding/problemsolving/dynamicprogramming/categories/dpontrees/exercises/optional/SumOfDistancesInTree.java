package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.Arrays;

/**
 * Sum of Distances in Tree (LeetCode 834).
 *
 * <p>There is an undirected connected tree with {@code n} nodes labeled from {@code 0}
 * to {@code n - 1} and {@code n - 1} edges. Given {@code n} and the array {@code edges}
 * where {@code edges[i] = [a_i, b_i]} indicates an edge between nodes {@code a_i} and
 * {@code b_i}, return an array {@code answer} of length {@code n} where {@code answer[i]}
 * is the sum of the distances between the {@code i}-th node in the tree and all other nodes.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 3 * 10^4</li>
 *   <li>edges.length == n - 1</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]]
 * Output: [8, 12, 6, 10, 10, 10]
 * Explanation: Distances from node 0 to nodes [0..5] are [0, 1, 1, 2, 2, 2], summing to 8.
 *              Rerooting from 0 to 2 (subtree size 4) gives 8 - 4 + (6 - 4) = 6; similarly node 1 gives 12 and leaves 3, 4, 5 each give 10.
 *
 * Input:  n = 1, edges = []
 * Output: [0]
 * Explanation: With only a single node (node 0) and no other nodes, the sum of distances is [0].
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 6 - Subtree sums and rerooting
 * (see {@code DPOnTrees.md}, section "Pattern 6: Subtree sums and rerooting").</p>
 */
public class SumOfDistancesInTree {

    public static int[] sumOfDistancesInTree(int n, int[][] edges) {
        // TODO: Post-order DFS for subtree sizes and downward distance sums, then pre-order rerooting pass.
        return new int[n];
    }

    private static void runTest(String name, int n, int[][] edges, int[] expected) {
        int[] actual = sumOfDistancesInTree(n, edges);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Example 1", 6, new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}, {2, 5}}, new int[]{8, 12, 6, 10, 10, 10});
        runTest("Single node", 1, new int[][]{}, new int[]{0});
        runTest("Two nodes", 2, new int[][]{{1, 0}}, new int[]{1, 1});
        runTest("Line of 4 nodes", 4, new int[][]{{0, 1}, {1, 2}, {2, 3}}, new int[]{6, 4, 4, 6});
        runTest("Star graph of 5 nodes", 5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}}, new int[]{4, 7, 7, 7, 7});
    }
}
