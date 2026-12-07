package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Continuous Subarray Sum
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return {@code true} if
 * {@code nums} has a good subarray or {@code false} otherwise. A good subarray is a contiguous
 * subarray where its length is at least two, and the sum of the elements of the subarray is a
 * multiple of {@code k} (note that {@code 0} is always a multiple of {@code k}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 10^5</li>
 *   <li>0 &lt;= nums[i] &lt;= 10^9</li>
 *   <li>1 &lt;= k &lt;= 2^31 - 1</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [23, 2, 4, 6, 7], k = 6<br>
 *       Output: true<br>
 *       Explanation: Subarray [2, 4] (indices 1..2, length 2) sums to 6 (1 * 6); prefix sums mod 6 are 5 at index 0 and 5 again at index 2 (distance 2 &gt;= 2).</li>
 *   <li>Input: nums = [23, 2, 6, 4, 7], k = 13<br>
 *       Output: false<br>
 *       Explanation: Prefix sums mod 13 are [10, 12, 5, 9, 3], all non-zero and distinct, so no contiguous subarray of length at least 2 sums to a multiple of 13.</li>
 * </ul>
 *
 * <p>Technique: Prefix Sum modulo k + HashMap storing earliest index
 * (Classic.md - "HashMap (sub-array)").
 */
public class ContinuousSubarraySum {

    public static boolean checkSubarraySum(int[] nums, int k) {
        // TODO: Store earliest index of (prefixSum % k) in a HashMap and check distance >= 2
        return false;
    }

    public static void main(String[] args) {
        runTest("Adjacent pair sums to k", new int[]{23, 2, 4, 6, 7}, 6, true);
        runTest("Entire array is multiple of k", new int[]{23, 2, 6, 4, 7}, 6, true);
        runTest("No valid subarray", new int[]{23, 2, 6, 4, 7}, 13, false);
        runTest("Two consecutive zeros", new int[]{5, 0, 0, 0}, 3, true);
        runTest("Single element divisible by k", new int[]{6}, 6, false);
        runTest("Length 2 non-multiple", new int[]{1, 0}, 2, false);
    }

    private static void runTest(String name, int[] nums, int k, boolean expected) {
        boolean actual = checkSubarraySum(nums, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | nums=%s, k=%d | expected=%b | actual=%b%n",
                status, name, Arrays.toString(nums), k, expected, actual);
    }
}
