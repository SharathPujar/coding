package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.Arrays;

/**
 * House Robber
 *
 * You are a professional robber planning to rob houses along a street. Each house has a
 * certain amount of money stashed (nums[i]). Adjacent houses have security systems
 * connected, so the police will be alerted if two adjacent houses are broken into on the same
 * night. Return the maximum amount of money you can rob tonight without alerting the police.
 *
 * Constraints:
 * - 0 <= nums.length <= 100
 * - 0 <= nums[i] <= 400
 *
 * Examples:
 * Input: nums = [1, 2, 3, 1]
 * Output: 4
 * Explanation: Evaluating right-to-left gives dp[3] = 1, dp[2] = 3, dp[1] = 3, and
 * dp[0] = max(1 + 3, 3) = 4, achieved by robbing indices 0 and 2 (1 + 3 = 4).
 *
 * Input: nums = [2, 7, 9, 3, 1]
 * Output: 12
 * Explanation: Evaluating right-to-left gives dp[4] = 1, dp[3] = 3, dp[2] = 10, dp[1] = 10,
 * and dp[0] = max(2 + 10, 10) = 12 by robbing indices 0, 2, and 4 (2 + 9 + 1 = 12).
 *
 * Technique: Right-to-left looping with backward dependencies (dp[i] depends on
 * future states dp[i+1] and dp[i+2]) — see DynamicProgramming.md section
 * "Observations -> 2. Order of looping in dynamic programming -> When to Loop Right to Left".
 */
public class P09_HouseRobber {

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
