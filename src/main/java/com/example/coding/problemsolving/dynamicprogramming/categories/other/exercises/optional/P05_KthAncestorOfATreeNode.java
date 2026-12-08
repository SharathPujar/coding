package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises.optional;

import java.util.Arrays;

/**
 * Kth Ancestor of a Tree Node
 *
 * You are given a tree with n nodes numbered 0 to n - 1 represented by a
 * parent array where parent[i] is the parent of node i and the root has
 * parent -1. Given queries where each query is [node, k], return an array
 * containing the k-th ancestor of node for each query, or -1 if no such
 * ancestor exists.
 *
 * Constraints:
 * - 1 <= n <= 5 * 10^4
 * - 1 <= queries.length <= 5 * 10^4
 * - 0 <= node < n, 1 <= k <= n
 *
 * Examples:
 * -
 * Input: n = 7, parent = [-1, 0, 0, 1, 1, 2, 2], queries = [[3, 1], [5, 2], [6, 3]]
 * Output: [1, 0, -1]
 * Explanation: For [3, 1], parent[3] = 1; for [5, 2], 5 -> 2 -> 0 gives 0; for [6, 3],
 * 6 -> 2 -> 0 reaches the root in 2 steps, so a 3rd ancestor does not exist (-1).
 *
 * Technique: Binary Lifting (Other.md: "Binary Lifting" - precomputing 2^j-th ancestors in
 * O(n log n) to answer each ancestor query in O(log n)).
 */
public class P05_KthAncestorOfATreeNode {

    /**
     * Answers a batch of [node, k] ancestor queries on the rooted tree described by
     * parent.
     *
     * @param n       number of nodes in the tree
     * @param parent  parent array where root has parent -1
     * @param queries array of {node, k} queries
     * @return array of k-th ancestor answers (-1 when non-existent)
     */
    public static int[] getKthAncestors(int n, int[] parent, int[][] queries) {
        // TODO: Implement binary lifting table up[j][v] = 2^j-th ancestor of v and answer each query.
        return new int[0];
    }

    private static void check(String name, int n, int[] parent, int[][] queries, int[] expected) {
        int[] actual = getKthAncestors(n, parent, queries);
        String status = Arrays.equals(expected, actual) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | expected=%s | actual=%s%n",
                status, name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("complete binary tree",
                7,
                new int[]{-1, 0, 0, 1, 1, 2, 2},
                new int[][]{{3, 1}, {5, 2}, {6, 3}},
                new int[]{1, 0, -1});
        check("linear chain",
                5,
                new int[]{-1, 0, 1, 2, 3},
                new int[][]{{4, 1}, {4, 2}, {4, 3}, {4, 4}, {4, 5}, {0, 1}},
                new int[]{3, 2, 1, 0, -1, -1});
        check("single node tree",
                1,
                new int[]{-1},
                new int[][]{{0, 1}, {0, 100}},
                new int[]{-1, -1});
        check("non-zero root",
                4,
                new int[]{2, 2, -1, 0},
                new int[][]{{3, 1}, {3, 2}, {3, 3}, {2, 1}},
                new int[]{0, 2, -1, -1});
    }
}
