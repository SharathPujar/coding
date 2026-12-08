package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

/**
 * Fibonacci Number
 *
 * The Fibonacci numbers, commonly denoted F(n), form a sequence such that each number is
 * the sum of the two preceding ones, starting from 0 and 1. Given n,
 * calculate F(n) where F(0) = 0, F(1) = 1, and
 * F(n) = F(n - 1) + F(n - 2) for n > 1.
 *
 * Practice allocating a DP array of size n + 1 so dp[0] holds the base case and
 * dp[i] aligns directly with F(i).
 *
 * Constraints:
 * - 0 <= n <= 30
 *
 * Examples:
 * Input: n = 2
 * Output: 1
 * Explanation: Given dp[0] = 0 and dp[1] = 1, dp[2] = dp[1] + dp[0] = 1 + 0 = 1.
 *
 * Input: n = 4
 * Output: 3
 * Explanation: Computing forward from dp[0] = 0, dp[1] = 1 gives dp[2] = 1, dp[3] = 2,
 * and dp[4] = dp[3] + dp[2] = 2 + 1 = 3.
 *
 * Technique: DP array sizing n + 1 (base case handling & indexing alignment) — see
 * DynamicProgramming.md section "Observations -> 1. DP size - why n+1?".
 */
public class P06_FibonacciNumber {

    public static int fib(int n) {
        // TODO: Implement Fibonacci using an n+1 sized DP array
        return 0;
    }

    public static void main(String[] args) {
        check(0, 0);
        check(1, 1);
        check(2, 1);
        check(4, 3);
        check(10, 55);
        check(15, 610);
    }

    private static void check(int n, int expected) {
        int actual = fib(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | n=%d | expected=%d, actual=%d%n",
                status, n, expected, actual);
    }
}
