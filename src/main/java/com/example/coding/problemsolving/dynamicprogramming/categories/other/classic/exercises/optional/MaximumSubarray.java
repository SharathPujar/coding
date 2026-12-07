package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Subarray
 *
 * <p>Given an integer array {@code nums}, find the contiguous subarray (containing at least one
 * number) which has the largest sum and return its sum.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 10^5</li>
 *   <li>-10^4 &lt;= nums[i] &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]<br>
 *       Output: 6<br>
 *       Explanation: Kadane's running max sums ending at each index are [-2, 1, -2, 4, 3, 5, 6, 1, 5], peaking at 6 for subarray [4, -1, 2, 1] (indices 3..6).</li>
 *   <li>Input: nums = [5, 4, -1, 7, 8]<br>
 *       Output: 23<br>
 *       Explanation: Running max sums are [5, 9, 8, 15, 23]; because the prefix stays positive throughout, the entire array [5, 4, -1, 7, 8] gives the maximum sum 23.</li>
 * </ul>
 *
 * <p>Technique: Kadane's algorithm (Classic.md - "Kadane's algorithm").
 */
public class MaximumSubarray {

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
