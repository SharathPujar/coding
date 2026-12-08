package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.Arrays;

/**
 * Min Cost Climbing Stairs
 *
 * You are given an integer array cost where cost[i] is the cost of the
 * i-th step on a staircase. Once you pay the cost, you can either climb one or two steps.
 * You can either start from the step with index 0, or the step with index 1.
 * Return the minimum cost to reach the top of the floor (past the last step, at index
 * cost.length).
 *
 * Constraints:
 * - 2 <= cost.length <= 1000
 * - 0 <= cost[i] <= 999
 *
 * Examples:
 * Input: cost = [10, 15, 20]
 * Output: 15
 * Explanation: Starting at index 1 (cost 15) and jumping 2 steps directly reaches the top
 * (index 3) for total cost 15, beating starting at index 0 (10 + 15 = 25 or 10 + 20 = 30).
 *
 * Input: cost = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1]
 * Output: 6
 * Explanation: Stepping on indices 0 -> 2 -> 4 -> 6 -> 7 -> 9 -> top skips every 100-cost
 * step with jumps of 1 or 2, paying 1 + 1 + 1 + 1 + 1 + 1 = 6.
 *
 * Technique: Optimization problems (determining the minimum solution) — see
 * DynamicProgramming.md section "Categories -> Optimization problems".
 */
public class P01_MinCostClimbingStairs {

    public static int minCostClimbingStairs(int[] cost) {
        // TODO: Implement minimum cost climbing stairs using dynamic programming
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{10, 15, 20}, 15);
        check(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}, 6);
        check(new int[]{0, 0}, 0);
        check(new int[]{5, 10}, 5);
        check(new int[]{10, 15, 20, 25}, 30);
    }

    private static void check(int[] cost, int expected) {
        int actual = minCostClimbingStairs(cost);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | cost=%s | expected=%d, actual=%d%n",
                status, Arrays.toString(cost), expected, actual);
    }
}
