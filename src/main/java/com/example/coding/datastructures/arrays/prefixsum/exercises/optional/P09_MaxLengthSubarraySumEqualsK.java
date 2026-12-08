package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Maximum Size Subarray Sum Equals k (LeetCode 325).
 *
 * Given an integer array nums and an integer k, return the
 * maximum length of a subarray that sums to k. If there is not one,
 * return 0 instead.
 *
 * Constraints:
 * - 1 <= nums.length <= 2 * 10^5
 * - -10^4 <= nums[i] <= 10^4
 * - -10^9 <= k <= 10^9
 *
 * Examples:
 * Input: nums = [1, -1, 5, -2, 3], k = 3
 * Output: 4
 * Explanation: Subarray [1, -1, 5, -2] (indices 0..3) sums to 3 and has length 4, beating shorter matches like [3] (length 1).
 *
 * Input: nums = [-2, -1, 2, 1], k = 1
 * Output: 2
 * Explanation: Subarray [-1, 2] (indices 1..2) sums to -1 + 2 = 1 and has length 2, longer than [1] (length 1).
 *
 * Technique: Prefix Sum + HashMap storing earliest occurrence index
 * (PrefixSum.md section: "Basic > With HashMaps > Maximum length Subarray sum equals k").
 */
public class P09_MaxLengthSubarraySumEqualsK {

    /**
     * Finds the maximum length of a contiguous subarray summing to k.
     *
     * @param nums the input integer array
     * @param k    the target sum
     * @return maximum subarray length with sum k, or 0 if none exists
     */
    public static int maxSubArrayLen(int[] nums, int k) {
        // TODO: Track running prefix sum (as long) and store first-seen index in a HashMap (0L -> -1).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", 4, maxSubArrayLen(new int[]{1, -1, 5, -2, 3}, 3));
        check("example 2", 2, maxSubArrayLen(new int[]{-2, -1, 2, 1}, 1));
        check("no matching subarray", 0, maxSubArrayLen(new int[]{1, 2, 3}, 10));
        check("entire array matches", 3, maxSubArrayLen(new int[]{2, -1, 2}, 3));
    }
}
