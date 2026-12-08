package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Longest Increasing Subsequence
 *
 * Given an integer array nums, return the length of the longest strictly increasing
 * subsequence.
 *
 * Constraints:
 * - 1 <= nums.length <= 2500
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * - Input: nums = [10, 9, 2, 5, 3, 7, 101, 18]
 * Output: 4
 * Explanation: LIS lengths ending at each index are [1, 1, 1, 2, 2, 3, 4, 4]; picking indices 2, 4, 5, 6 yields [2, 3, 7, 101] of length 4.
 * - Input: nums = [0, 1, 0, 3, 2, 3]
 * Output: 4
 * Explanation: LIS lengths ending at each index are [1, 2, 1, 3, 3, 4]; picking indices 0, 1, 4, 5 yields [0, 1, 2, 3] of length 4.
 *
 * Technique: Longest Increasing Subsequence DP / patience sorting
 * (Classic.md - "Longest Increasing Subsequence").
 */
public class P04_LongestIncreasingSubsequence {

    public static int lengthOfLIS(int[] nums) {
        // TODO: Implement Longest Increasing Subsequence (O(N^2) DP or O(N log N) binary search)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Classic example", new int[]{10, 9, 2, 5, 3, 7, 101, 18}, 4);
        runTest("Non-contiguous increase", new int[]{0, 1, 0, 3, 2, 3}, 4);
        runTest("All equal elements", new int[]{7, 7, 7, 7, 7}, 1);
        runTest("Single element", new int[]{5}, 1);
        runTest("Strictly decreasing", new int[]{5, 4, 3, 2, 1}, 1);
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = lengthOfLIS(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }
}
