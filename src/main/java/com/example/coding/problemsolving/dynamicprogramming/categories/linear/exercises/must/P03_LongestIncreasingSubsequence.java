package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises.must;

import java.util.Arrays;

/**
 * Longest Increasing Subsequence (LIS)
 *
 * Given an integer array nums, return the length of the longest strictly increasing
 * subsequence. A subsequence is derived from the array by deleting zero or more elements without
 * changing the order of the remaining elements.
 *
 * Constraints:
 * - 0 <= nums.length <= 2500
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * -
 * Input: nums = [10, 9, 2, 5, 3, 7, 101, 18]
 * Output: 4
 * Explanation: Indices 2, 4, 5, and 6 form the strictly increasing subsequence [2, 3, 7, 101]
 * (or [2, 3, 7, 18]); LIS lengths ending at each index are dp = [1, 1, 1, 2, 2, 3, 4, 4].
 *
 * -
 * Input: nums = [0, 1, 0, 3, 2, 3]
 * Output: 4
 * Explanation: Skipping index 2 (0) and index 3 (3), indices 0, 1, 4, and 5 form
 * [0, 1, 2, 3] of length 4; LIS lengths ending at each index are dp = [1, 2, 1, 3, 3, 4].
 *
 * Technique: Longest Increasing Subsequence (LIS) prefix-scanning linear DP
 * (see Linear.md -> "Examples -> Longest Increasing Subsequence (LIS)").
 */
public class P03_LongestIncreasingSubsequence {

    public static int lengthOfLIS(int[] nums) {
        // TODO: Implement using linear DP where dp[i] is the LIS length ending at index i.
        return 0;
    }

    private static void check(String name, int[] nums, int expected) {
        int actual = lengthOfLIS(nums);
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s %s: expected=%d, actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        check("Empty array", new int[]{}, 0);
        check("Single element", new int[]{7}, 1);
        check("All equal", new int[]{7, 7, 7, 7}, 1);
        check("Strictly decreasing", new int[]{5, 4, 3, 2, 1}, 1);
        check("Notes example", new int[]{10, 9, 2, 5, 3, 7, 101, 18}, 4);
        check("Multiple peaks", new int[]{0, 1, 0, 3, 2, 3}, 4);
        check("Negative to positive increasing", new int[]{-2, -1, 0, 1, 2}, 5);
    }
}
