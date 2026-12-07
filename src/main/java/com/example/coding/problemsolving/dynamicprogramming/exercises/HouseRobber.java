package com.example.coding.problemsolving.dynamicprogramming.exercises;

import java.util.Arrays;

/**
 * House Robber
 *
 * <p>You are a professional robber planning to rob houses along a street. Each house has a
 * certain amount of money stashed ({@code nums[i]}). Adjacent houses have security systems
 * connected, so the police will be alerted if two adjacent houses are broken into on the same
 * night. Return the maximum amount of money you can rob tonight without alerting the police.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums.length &lt;= 100</li>
 *   <li>0 &lt;= nums[i] &lt;= 400</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [1, 2, 3, 1] -&gt; Output: 4 (rob house 0 and house 2)</li>
 *   <li>Input: nums = [2, 7, 9, 3, 1] -&gt; Output: 12 (2 + 9 + 1)</li>
 * </ul>
 *
 * <p>Technique: Right-to-left looping with backward dependencies ({@code dp[i]} depends on
 * future states {@code dp[i+1]} and {@code dp[i+2]}) — see {@code DynamicProgramming.md} section
 * "Observations -&gt; 2. Order of looping in dynamic programming -&gt; When to Loop Right to Left".
 */
public class HouseRobber {

    public static int rob(int[] nums) {
        // TODO: Implement house robber using right-to-left DP
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 1}, 4);
        check(new int[]{2, 7, 9, 3, 1}, 12);
        check(new int[]{}, 0);
        check(new int[]{5}, 5);
        check(new int[]{2, 1, 1, 2}, 4);
    }

    private static void check(int[] nums, int expected) {
        int actual = rob(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | nums=%s | expected=%d, actual=%d%n",
                status, Arrays.toString(nums), expected, actual);
    }
}
