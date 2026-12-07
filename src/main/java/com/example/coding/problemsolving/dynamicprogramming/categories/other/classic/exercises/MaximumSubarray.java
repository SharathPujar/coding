package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises;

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
 *   <li>Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4] -&gt; Output: 6 (subarray [4, -1, 2, 1])</li>
 *   <li>Input: nums = [5, 4, -1, 7, 8] -&gt; Output: 23 (subarray [5, 4, -1, 7, 8])</li>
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
