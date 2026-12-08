package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.must;

import java.util.Arrays;

/**
 * Target Sum
 *
 * Given an integer array nums (non-negative) and an integer target, build an
 * expression by placing either '+' or '-' before each integer in nums and
 * concatenating them. Return the number of different expressions that evaluate to target.
 *
 * Hint: Partitioning numbers into positive group P and negative group N gives
 * sum(P) - sum(N) = target and sum(P) + sum(N) = total, which reduces to counting
 * subsets with sum (total + target) / 2.
 *
 * Constraints:
 * - 1 <= nums.length <= 20
 * - 0 <= nums[i] <= 1000
 * - -1000 <= target <= 1000
 *
 * Examples:
 * Input: nums = [1, 1, 1, 1, 1], target = 3
 * Output: 5
 * Explanation: With total = 5, sum(P) = (5 + 3) / 2 = 4 requires four '+' signs and one '-' sign; there are C(5, 4) = 5 ways to place the '-'.
 *
 * Input: nums = [1], target = 1
 * Output: 1
 * Explanation: Only the single expression "+1" evaluates to 1 ("-1" gives -1).
 *
 * Technique: Subset Sum counting variation (see Knapsack.md section "Subset Sum").
 */
public class P02_TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {
        // TODO: implement by reducing to subset sum count with descending 1D DP
        return 0;
    }

    public static void main(String[] args) {
        runTest("Five ones targeting 3", new int[]{1, 1, 1, 1, 1}, 3, 5);
        runTest("Single element match", new int[]{1}, 1, 1);
        runTest("Single element miss", new int[]{1}, 2, 0);
        runTest("Leading zeros multiply ways", new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1}, 1, 256);
        runTest("Target zero", new int[]{1, 2, 1}, 0, 2);
        runTest("Unreachable negative target", new int[]{1, 2, 3}, -10, 0);
    }

    private static void runTest(String name, int[] nums, int target, int expected) {
        int actual = findTargetSumWays(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | nums=%s, target=%d | expected=%d, actual=%d%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }
}
