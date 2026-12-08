package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

/**
 * Climbing Stairs
 *
 * You are climbing a staircase. It takes n steps to reach the top. Each time you can
 * either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
 *
 * Constraints:
 * - 1 <= n <= 45
 *
 * Examples:
 * Input: n = 2
 * Output: 2
 * Explanation: Two distinct ways climb to step 2: (1 + 1) and (2), so dp[2] = 2.
 *
 * Input: n = 3
 * Output: 3
 * Explanation: From dp[1] = 1 and dp[2] = 2, dp[3] = dp[2] + dp[1] = 3 ways:
 * (1 + 1 + 1), (1 + 2), and (2 + 1).
 *
 * Technique: Left-to-right looping with forward dependencies (dp[i] depends on
 * dp[i-1] and dp[i-2]) — see DynamicProgramming.md section
 * "Observations -> 2. Order of looping in dynamic programming -> When to Loop Left to Right".
 */
public class P07_ClimbingStairs {

    public static int climbStairs(int n) {
        // TODO: Implement climbing stairs using left-to-right DP
        return 0;
    }

    public static void main(String[] args) {
        check(1, 1);
        check(2, 2);
        check(3, 3);
        check(4, 5);
        check(5, 8);
        check(10, 89);
    }

    private static void check(int n, int expected) {
        int actual = climbStairs(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | n=%d | expected=%d, actual=%d%n",
                status, n, expected, actual);
    }
}
