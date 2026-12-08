package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises.must;

/**
 * Climbing Stairs
 *
 * You are climbing a staircase. It takes n steps to reach the top. Each time you can
 * either climb 1 or 2 steps. Return the number of distinct ways you can climb to
 * the top.
 *
 * Constraints:
 * - 1 <= n <= 45
 *
 * Examples:
 * -
 * Input: n = 2
 * Output: 2
 * Explanation: From step 0 you can reach step 2 in two ways: 1 + 1 (two 1-step climbs)
 * or 2 (one 2-step climb), giving dp[2] = dp[1] + dp[0] = 1 + 1 = 2.
 *
 * -
 * Input: n = 3
 * Output: 3
 * Explanation: You can reach step 3 from step 2 (1+1+1, 2+1) or from step 1
 * (1+2), giving 3 distinct ways and dp[3] = dp[2] + dp[1] = 2 + 1 = 3.
 *
 * Technique: Linear Recurrence Relation / Fibonacci Sequence
 * (see Linear.md -> "Characteristics" and "Examples -> Fibonacci Sequence").
 */
public class P01_ClimbingStairs {

    public static int climbStairs(int n) {
        // TODO: Implement using linear DP (dp[i] = dp[i - 1] + dp[i - 2]).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        check("Single step (n=1)", 1, climbStairs(1));
        check("Two steps (n=2)", 2, climbStairs(2));
        check("Three steps (n=3)", 3, climbStairs(3));
        check("Five steps (n=5)", 8, climbStairs(5));
        check("Ten steps (n=10)", 89, climbStairs(10));
        check("Twenty steps (n=20)", 10946, climbStairs(20));
    }
}
