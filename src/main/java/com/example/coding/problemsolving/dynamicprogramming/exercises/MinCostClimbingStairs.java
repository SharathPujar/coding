package com.example.coding.problemsolving.dynamicprogramming.exercises;

import java.util.Arrays;

/**
 * Min Cost Climbing Stairs
 *
 * <p>You are given an integer array {@code cost} where {@code cost[i]} is the cost of the
 * {@code i}-th step on a staircase. Once you pay the cost, you can either climb one or two steps.
 * You can either start from the step with index {@code 0}, or the step with index {@code 1}.
 * Return the minimum cost to reach the top of the floor (past the last step, at index
 * {@code cost.length}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>2 &lt;= cost.length &lt;= 1000</li>
 *   <li>0 &lt;= cost[i] &lt;= 999</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: cost = [10, 15, 20] -&gt; Output: 15</li>
 *   <li>Input: cost = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1] -&gt; Output: 6</li>
 * </ul>
 *
 * <p>Technique: Optimization problems (determining the minimum solution) — see
 * {@code DynamicProgramming.md} section "Categories -&gt; Optimization problems".
 */
public class MinCostClimbingStairs {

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
