package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises;

import java.util.Arrays;

/**
 * Constrained Subsequence Sum
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the maximum sum of a
 * non-empty subsequence of that array such that for every two consecutive integers in the
 * subsequence, {@code nums[i]} and {@code nums[j]} with {@code i < j}, the condition
 * {@code j - i <= k} holds.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= k &lt;= nums.length &lt;= 10^5</li>
 *   <li>-10^4 &lt;= nums[i] &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [10, 2, -10, 5, 20], k = 2 -&gt; Output: 37</li>
 *   <li>Input: nums = [-1, -2, -3], k = 1 -&gt; Output: -1</li>
 * </ul>
 *
 * <p>Technique: DP with data structures and tricks (Other.md: "DP with data structures and tricks" -
 * sliding window maximum over DP states using a monotonic deque).
 */
public class ConstrainedSubsequenceSum {

    /**
     * Computes the maximum constrained subsequence sum with index gap at most {@code k}.
     *
     * @param nums input array
     * @param k    maximum allowed index distance between consecutive chosen elements
     * @return maximum subsequence sum
     */
    public static int constrainedSubsetSum(int[] nums, int k) {
        // TODO: Implement using 1D DP optimized with a monotonic decreasing deque of indices.
        return 0;
    }

    private static void check(String name, int[] nums, int k, int expected) {
        int actual = constrainedSubsetSum(nums, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s, k=%d | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), k, expected, actual);
    }

    public static void main(String[] args) {
        check("standard positive mix", new int[]{10, 2, -10, 5, 20}, 2, 37);
        check("all negative", new int[]{-1, -2, -3}, 1, -1);
        check("bridge negative elements", new int[]{10, -2, -10, -5, 20}, 2, 23);
        check("single element", new int[]{5}, 1, 5);
        check("skip multiple negatives", new int[]{1, -5, -5, 2}, 3, 3);
    }
}
