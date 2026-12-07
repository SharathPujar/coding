package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises;

import java.util.Arrays;

/**
 * House Robber
 *
 * <p>You are a professional robber planning to rob houses along a street. Each house has a certain
 * amount of money stashed, represented by a non-negative integer array {@code nums}. Adjacent
 * houses have security systems connected, so robbing two adjacent houses on the same night will
 * alert the police. Return the maximum amount of money you can rob without alerting the police.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 100}</li>
 *   <li>{@code 0 <= nums[i] <= 400}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code [1, 2, 3, 1]} -> Output: {@code 4} (rob house 0 and house 2: {@code 1 + 3})</li>
 *   <li>Input: {@code [2, 7, 9, 3, 1]} -> Output: {@code 12} (rob houses 0, 2, 4: {@code 2 + 9 + 1})</li>
 * </ul>
 *
 * <p>Technique: Linear Recurrence Relation / Sequential Dependency (Fibonacci-style take/skip state transition)
 * (see {@code Linear.md} -> "Characteristics" and "Examples -> Fibonacci Sequence").
 */
public class HouseRobber {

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
