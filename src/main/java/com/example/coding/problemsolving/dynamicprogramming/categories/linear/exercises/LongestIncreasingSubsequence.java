package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises;

import java.util.Arrays;

/**
 * Longest Increasing Subsequence (LIS)
 *
 * <p>Given an integer array {@code nums}, return the length of the longest strictly increasing
 * subsequence. A subsequence is derived from the array by deleting zero or more elements without
 * changing the order of the remaining elements.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 2500}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code [10, 9, 2, 5, 3, 7, 101, 18]} -> Output: {@code 4} ({@code [2, 3, 7, 101]})</li>
 *   <li>Input: {@code [0, 1, 0, 3, 2, 3]} -> Output: {@code 4} ({@code [0, 1, 2, 3]})</li>
 * </ul>
 *
 * <p>Technique: Longest Increasing Subsequence (LIS) prefix-scanning linear DP
 * (see {@code Linear.md} -> "Examples -> Longest Increasing Subsequence (LIS)").
 */
public class LongestIncreasingSubsequence {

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
