package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Longest Increasing Subsequence II
 *
 * You are given an integer array nums and an integer k. Find the length of the
 * longest strictly increasing subsequence of nums such that for every adjacent pair of
 * elements (x, y) in the subsequence (x before y), 0 < y - x <= k.
 *
 * For each value v = nums[i], querying max(dp[max(1, v - k) .. v - 1]) and
 * updating dp[v] in a Segment Tree reduces the DP transition from O(n^2) to
 * O(n log M).
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - 1 <= nums[i], k <= 10^5
 *
 * Examples:
 * -
 * Input: nums = [4, 2, 1, 4, 3, 4, 5, 8, 15], k = 3
 * Output: 5
 * Explanation: The subsequence [1, 3, 4, 5, 8] (indices 2, 4, 5, 6, 7) has adjacent steps
 * 2, 1, 1, 3 <= 3 and length 5; 15 cannot follow 8 because 15 - 8 = 7 > 3.
 *
 * -
 * Input: nums = [7, 4, 5, 1, 8, 12, 4, 7], k = 5
 * Output: 4
 * Explanation: The subsequence [4, 5, 8, 12] (indices 1, 2, 4, 5) has adjacent steps
 * 1, 3, 4 <= 5 and length 4 (note 1 -> 8 is invalid since 8 - 1 = 7 > 5).
 *
 * Technique practised: Sparse Table / Segment Tree in DP (Optimizations.md, Section 9).
 */
public class P09_LongestIncreasingSubsequenceII {

    /**
     * Returns the length of the longest strictly increasing subsequence with adjacent difference at most k.
     *
     * @param nums input integer array
     * @param k maximum allowed step between adjacent subsequence elements
     * @return length of the longest valid subsequence
     */
    public static int lengthOfLIS(int[] nums, int k) {
        // TODO: Implement DP over value ranges accelerated with a Segment Tree (RMQ).
        return 0;
    }

    private static void check(String name, int[] nums, int k, int expected) {
        int actual = lengthOfLIS(nums, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", new int[] {4, 2, 1, 4, 3, 4, 5, 8, 15}, 3, 5);
        check("example 2", new int[] {7, 4, 5, 1, 8, 12, 4, 7}, 5, 4);
        check("gap too large", new int[] {1, 5}, 1, 1);
        check("consecutive increasing", new int[] {1, 2, 3, 4}, 1, 4);
        check("strictly decreasing", new int[] {5, 4, 3, 2, 1}, 2, 1);
        check("single element", new int[] {42}, 10, 1);
    }
}
