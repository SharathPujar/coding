package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

/**
 * Number of Ways to Reorder Array to Get Same BST (LeetCode 1569).
 *
 * <p>Given an array {@code nums} that represents a permutation of integers from
 * {@code 1} to {@code n}, we construct a binary search tree (BST) by inserting the
 * elements of {@code nums} in order into an initially empty BST. Return the number
 * of different ways to reorder {@code nums} so that the constructed BST is identical
 * to that formed from the original array {@code nums}, excluding the original ordering.
 * Since the answer may be very large, return it modulo {@code 10^9 + 7}.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 1000</li>
 *   <li>nums is a permutation of [1 .. nums.length].</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [2, 1, 3]
 * Output: 1
 * Explanation: The root must be 2, leaving left = [1] and right = [3]; there are C(2, 1) = 2 ways to interleave them ([2, 1, 3] and [2, 3, 1]).
 *              Excluding the original array leaves 2 - 1 = 1 reordering: [2, 3, 1].
 *
 * Input:  nums = [3, 4, 5, 1, 2]
 * Output: 5
 * Explanation: Root is 3, splitting into left = [1, 2] (1 valid order) and right = [4, 5] (1 valid order).
 *              Interleaving the two size-2 groups gives C(4, 2) * 1 * 1 = 6 total orderings; subtracting the original gives 6 - 1 = 5.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 5 - Counting by tree shape
 * (see {@code DPOnTrees.md}, section "Pattern 5: Counting by tree shape").</p>
 */
public class WaysToReorderArraySameBst {

    public static int numOfWays(int[] nums) {
        // TODO: Split into < root and > root preserving relative order, multiply C(|L|+|R|, |L|) * W(L) * W(R) mod 1e9+7, subtract 1.
        return 0;
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = numOfWays(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Three elements balanced", new int[]{2, 1, 3}, 1);
        runTest("Five elements", new int[]{3, 4, 5, 1, 2}, 5);
        runTest("Already sorted", new int[]{1, 2, 3}, 0);
        runTest("Single element", new int[]{1}, 0);
        runTest("Six elements", new int[]{3, 1, 2, 5, 4, 6}, 19);
        runTest("Perfect 7-node BST", new int[]{4, 2, 1, 3, 6, 5, 7}, 79);
    }
}
