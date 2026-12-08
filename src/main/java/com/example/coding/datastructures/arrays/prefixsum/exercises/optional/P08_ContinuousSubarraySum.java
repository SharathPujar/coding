package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Continuous Subarray Sum (LeetCode 523).
 *
 * Given an integer array nums and an integer k, return
 * true if nums has a good subarray, or false otherwise.
 * A good subarray is a contiguous subarray where:
 * - Its length is at least two, and
 * - The sum of its elements is a multiple of k (note that 0
 * is always a multiple of k).
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - 0 <= nums[i] <= 10^9
 * - 1 <= k <= 2^31 - 1
 *
 * Examples:
 * Input: nums = [23, 2, 4, 6, 7], k = 6
 * Output: true
 * Explanation: Subarray [2, 4] (indices 1..2) has length 2 and sum 2 + 4 = 6, which is a multiple of 6.
 *
 * Input: nums = [23, 2, 6, 4, 7], k = 13
 * Output: false
 * Explanation: Prefix sums mod 13 are 10, 12, 5, 9, 3 (all distinct and non-zero), so no subarray of length >= 2 sums to a multiple of 13.
 *
 * Technique: Prefix Sum Modulo Remainder + Earliest-Index HashMap
 * (PrefixSum.md section: "Basic > With HashMaps > Subarray sums divisible by k").
 */
public class P08_ContinuousSubarraySum {

    /**
     * Checks whether there is a subarray of length >= 2 whose sum is a multiple of k.
     *
     * @param nums the input integer array
     * @param k    the positive integer divisor
     * @return true if a valid subarray exists, false otherwise
     */
    public static boolean checkSubarraySum(int[] nums, int k) {
        // TODO: Map each prefix remainder to its earliest index (seeded with 0 -> -1) and check i - prev >= 2.
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("subarray [2,4] sums to 6", true, checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6));
        check("entire array sums to 42", true, checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 6));
        check("no multiple of 13", false, checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 13));
        check("two zeros always valid", true, checkSubarraySum(new int[]{0, 0}, 7));
        check("single element multiple too short", false, checkSubarraySum(new int[]{5}, 5));
        check("element followed by zero", true, checkSubarraySum(new int[]{5, 0}, 5));
    }
}
