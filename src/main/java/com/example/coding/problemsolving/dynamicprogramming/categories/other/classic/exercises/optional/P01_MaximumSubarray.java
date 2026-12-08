package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Subarray
 *
 * Given an integer array nums, find the contiguous subarray (containing at least one
 * number) which has the largest sum and return its sum.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * - Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6
 * Explanation: Kadane's running max sums ending at each index are [-2, 1, -2, 4, 3, 5, 6, 1, 5], peaking at 6 for subarray [4, -1, 2, 1] (indices 3..6).
 * - Input: nums = [5, 4, -1, 7, 8]
 * Output: 23
 * Explanation: Running max sums are [5, 9, 8, 15, 23]; because the prefix stays positive throughout, the entire array [5, 4, -1, 7, 8] gives the maximum sum 23.
 *
 * Technique: Kadane's algorithm (Classic.md - "Kadane's algorithm").
 */
public class P01_MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        // TODO: Implement using Kadane's algorithm
        return 0;
    }

    public static void main(String[] args) {
        runTest("Mixed positives and negatives", new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        runTest("Single element", new int[]{1}, 1);
        runTest("Mostly positive array", new int[]{5, 4, -1, 7, 8}, 23);
        runTest("All negative elements", new int[]{-3, -2, -5, -1}, -1);
        runTest("Contains zero with negatives", new int[]{-2, 0, -1}, 0);
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = maxSubArray(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }
}
