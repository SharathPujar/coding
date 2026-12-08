package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Number of Squareful Arrays
 *
 * An array is squareful if the sum of every pair of adjacent elements is a perfect
 * square. Given an integer array nums, return the number of distinct permutations of
 * nums that are squareful. Two permutations perm1 and perm2 are different
 * if there is some index i such that perm1[i] != perm2[i].
 *
 * Constraints:
 * - 1 <= nums.length <= 12
 * - 0 <= nums[i] <= 10^9
 *
 * Examples:
 * Input: nums = [1, 17, 8]
 * Output: 2
 * Explanation: Pair sums are 1 + 8 = 9 (3^2), 8 + 17 = 25 (5^2), and 1 + 17 = 18
 * (not a square), so 8 must be in the middle: [1, 8, 17] and [17, 8, 1].
 *
 * Input: nums = [2, 2, 2]
 * Output: 1
 * Explanation: Only 1 distinct permutation exists, [2, 2, 2], and both adjacent
 * pairs sum to 2 + 2 = 4 (2^2), so it is squareful.
 *
 * Technique: Pattern B — Subsets plus last element (BitmaskDP.md — Section 4:
 * dp[mask][last] = number of valid squareful paths over index subset mask ending at
 * index last, deduplicating identical values).
 */
public class P05_NumberOfSquarefulArrays {

    /**
     * Counts the number of distinct squareful permutations of nums.
     *
     * @param nums input integer array
     * @return number of distinct squareful permutations
     */
    public static int numSquarefulPerms(int[] nums) {
        // TODO: implement using Pattern B bitmask DP (dp[mask][last])
        return 0;
    }

    public static void main(String[] args) {
        check("example 1 [1,17,8]", 2, numSquarefulPerms(new int[] {1, 17, 8}));
        check("all equal [2,2,2]", 1, numSquarefulPerms(new int[] {2, 2, 2}));
        check("impossible [1,1]", 0, numSquarefulPerms(new int[] {1, 1}));
        check("all zeros [0,0,0]", 1, numSquarefulPerms(new int[] {0, 0, 0}));
        check("single element [5]", 1, numSquarefulPerms(new int[] {5}));
        check("mixed duplicates [2,2,7,9]", 2, numSquarefulPerms(new int[] {2, 2, 7, 9}));
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
