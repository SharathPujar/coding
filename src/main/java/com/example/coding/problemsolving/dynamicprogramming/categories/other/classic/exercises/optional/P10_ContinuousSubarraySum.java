package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Continuous Subarray Sum
 *
 * Given an integer array nums and an integer k, return true if
 * nums has a good subarray or false otherwise. A good subarray is a contiguous
 * subarray where its length is at least two, and the sum of the elements of the subarray is a
 * multiple of k (note that 0 is always a multiple of k).
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - 0 <= nums[i] <= 10^9
 * - 1 <= k <= 2^31 - 1
 *
 * Examples:
 * - Input: nums = [23, 2, 4, 6, 7], k = 6
 * Output: true
 * Explanation: Subarray [2, 4] (indices 1..2, length 2) sums to 6 (1 * 6); prefix sums mod 6 are 5 at index 0 and 5 again at index 2 (distance 2 >= 2).
 * - Input: nums = [23, 2, 6, 4, 7], k = 13
 * Output: false
 * Explanation: Prefix sums mod 13 are [10, 12, 5, 9, 3], all non-zero and distinct, so no contiguous subarray of length at least 2 sums to a multiple of 13.
 *
 * Technique: Prefix Sum modulo k + HashMap storing earliest index
 * (Classic.md - "HashMap (sub-array)").
 */
public class P10_ContinuousSubarraySum {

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
