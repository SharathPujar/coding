package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises;

/**
 * Climbing Stairs
 *
 * <p>You are climbing a staircase. It takes {@code n} steps to reach the top. Each time you can
 * either climb {@code 1} or {@code 2} steps. Return the number of distinct ways you can climb to
 * the top.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 45}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code n = 2} -> Output: {@code 2} ({@code 1+1}, {@code 2})</li>
 *   <li>Input: {@code n = 3} -> Output: {@code 3} ({@code 1+1+1}, {@code 1+2}, {@code 2+1})</li>
 * </ul>
 *
 * <p>Technique: Linear Recurrence Relation / Fibonacci Sequence
 * (see {@code Linear.md} -> "Characteristics" and "Examples -> Fibonacci Sequence").
 */
public class ClimbingStairs {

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
