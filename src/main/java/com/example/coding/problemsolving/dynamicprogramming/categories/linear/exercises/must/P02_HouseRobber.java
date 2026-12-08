package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises.must;

import java.util.Arrays;

/**
 * House Robber
 *
 * You are a professional robber planning to rob houses along a street. Each house has a certain
 * amount of money stashed, represented by a non-negative integer array nums. Adjacent
 * houses have security systems connected, so robbing two adjacent houses on the same night will
 * alert the police. Return the maximum amount of money you can rob without alerting the police.
 *
 * Constraints:
 * - 0 <= nums.length <= 100
 * - 0 <= nums[i] <= 400
 *
 * Examples:
 * -
 * Input: nums = [1, 2, 3, 1]
 * Output: 4
 * Explanation: Robbing non-adjacent houses at indices 0 and 2 yields 1 + 3 = 4, beating
 * indices 1 and 3 (2 + 1 = 3); intermediate best totals are [1, 2, 4, 4].
 *
 * -
 * Input: nums = [2, 7, 9, 3, 1]
 * Output: 12
 * Explanation: Robbing non-adjacent houses at indices 0, 2, and 4 yields 2 + 9 + 1 = 12,
 * beating alternatives like indices 1 and 3 (7 + 3 = 10); intermediate bests are [2, 7, 11, 11, 12].
 *
 * Technique: Linear Recurrence Relation / Sequential Dependency (Fibonacci-style take/skip state transition)
 * (see Linear.md -> "Characteristics" and "Examples -> Fibonacci Sequence").
 */
public class P02_HouseRobber {

    public static int rob(int[] nums) {
        // TODO: Implement using linear DP (dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i])).
        return 0;
    }

    private static void check(String name, int[] nums, int expected) {
        int actual = rob(nums);
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s %s: expected=%d, actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        check("Empty street", new int[]{}, 0);
        check("Single house", new int[]{5}, 5);
        check("Two houses", new int[]{2, 7}, 7);
        check("Example 1", new int[]{1, 2, 3, 1}, 4);
        check("Example 2", new int[]{2, 7, 9, 3, 1}, 12);
        check("Skip two adjacent houses", new int[]{2, 1, 1, 2}, 4);
        check("All zeros", new int[]{0, 0, 0}, 0);
    }
}
