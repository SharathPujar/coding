package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Closest Subsequence Sum
 *
 * You are given an integer array nums and an integer goal. You want to choose
 * a subsequence of nums (possibly empty, with sum 0) such that the sum of its
 * elements is as close as possible to goal. Return the minimum possible value of
 * Math.abs(sum - goal).
 *
 * Constraints:
 * - 1 <= nums.length <= 40
 * - -10^7 <= nums[i] <= 10^7
 * - -10^9 <= goal <= 10^9
 *
 * Examples:
 * -
 * Input: nums = [5, -7, 3, 5], goal = 6
 * Output: 0
 * Explanation: Choosing the subsequence [5, -7, 3, 5] gives sum 5 + (-7) + 3 + 5 = 6,
 * matching goal = 6 with difference |6 - 6| = 0.
 *
 * -
 * Input: nums = [7, -9, 15, -2], goal = -5
 * Output: 1
 * Explanation: Choosing the subsequence [7, -9, -2] yields sum 7 + (-9) + (-2) = -4;
 * no subsequence sums to -5, so the minimum difference is |-4 - (-5)| = 1.
 *
 * Technique practised: Meet-in-the-Middle (Optimizations.md, Section 10).
 */
public class P10_ClosestSubsequenceSum {

    /**
     * Returns the minimum absolute difference between goal and any subsequence sum of nums.
     *
     * @param nums input array
     * @param goal target sum
     * @return minimum |sum - goal|
     */
    public static int minAbsDifference(int[] nums, int goal) {
        // TODO: Split nums into two halves, enumerate subset sums for each half, and combine via sorting/two-pointers.
        return 0;
    }

    private static void check(String name, int[] nums, int goal, int expected) {
        int actual = minAbsDifference(nums, goal);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("exact match", new int[] {5, -7, 3, 5}, 6, 0);
        check("off by one", new int[] {7, -9, 15, -2}, -5, 1);
        check("empty subsequence optimal", new int[] {1, 2, 3}, -7, 7);
        check("single element closer to zero", new int[] {10}, 4, 4);
        check("single element closer to element", new int[] {10}, 6, 4);
        check("empty array", new int[] {}, 5, 5);
    }
}
