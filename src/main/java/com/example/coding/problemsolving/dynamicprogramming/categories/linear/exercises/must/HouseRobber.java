package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises.must;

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
 *   <li>
 *     Input: {@code nums = [1, 2, 3, 1]}<br>
 *     Output: {@code 4}<br>
 *     Explanation: Robbing non-adjacent houses at indices 0 and 2 yields {@code 1 + 3 = 4}, beating
 *     indices 1 and 3 ({@code 2 + 1 = 3}); intermediate best totals are {@code [1, 2, 4, 4]}.
 *   </li>
 *   <li>
 *     Input: {@code nums = [2, 7, 9, 3, 1]}<br>
 *     Output: {@code 12}<br>
 *     Explanation: Robbing non-adjacent houses at indices 0, 2, and 4 yields {@code 2 + 9 + 1 = 12},
 *     beating alternatives like indices 1 and 3 ({@code 7 + 3 = 10}); intermediate bests are {@code [2, 7, 11, 11, 12]}.
 *   </li>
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
