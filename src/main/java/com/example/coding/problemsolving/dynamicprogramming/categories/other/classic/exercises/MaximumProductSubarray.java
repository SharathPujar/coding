package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises;

import java.util.Arrays;

/**
 * Maximum Product Subarray
 *
 * <p>Given an integer array {@code nums}, find a contiguous non-empty subarray within the array
 * that has the largest product, and return the product.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 2 * 10^4</li>
 *   <li>-10 &lt;= nums[i] &lt;= 10</li>
 *   <li>The product of any prefix or suffix of {@code nums} is guaranteed to fit in a 32-bit integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [2, 3, -2, 4] -&gt; Output: 6 (subarray [2, 3])</li>
 *   <li>Input: nums = [-2, 0, -1] -&gt; Output: 0 (subarray [0])</li>
 * </ul>
 *
 * <p>Technique: Kadane's algorithm variant tracking both max and min products
 * (Classic.md - "Kadane's algorithm").
 */
public class MaximumProductSubarray {

    public static int maxProduct(int[] nums) {
        // TODO: Track running max and min product ending at each index
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard mixed array", new int[]{2, 3, -2, 4}, 6);
        runTest("Zero separates negatives", new int[]{-2, 0, -1}, 0);
        runTest("Two negatives yield positive", new int[]{-2, 3, -4}, 24);
        runTest("Single negative element", new int[]{-4}, -4);
        runTest("Zero followed by positive", new int[]{0, 2}, 2);
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = maxProduct(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }
}
