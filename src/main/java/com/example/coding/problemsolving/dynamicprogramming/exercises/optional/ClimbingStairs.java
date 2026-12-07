package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

/**
 * Climbing Stairs
 *
 * <p>You are climbing a staircase. It takes {@code n} steps to reach the top. Each time you can
 * either climb {@code 1} or {@code 2} steps. In how many distinct ways can you climb to the top?
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 45</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 2
 * Output: 2
 * Explanation: Two distinct ways climb to step 2: (1 + 1) and (2), so dp[2] = 2.
 *
 * Input: n = 3
 * Output: 3
 * Explanation: From dp[1] = 1 and dp[2] = 2, dp[3] = dp[2] + dp[1] = 3 ways:
 * (1 + 1 + 1), (1 + 2), and (2 + 1).
 * </pre>
 *
 * <p>Technique: Left-to-right looping with forward dependencies ({@code dp[i]} depends on
 * {@code dp[i-1]} and {@code dp[i-2]}) — see {@code DynamicProgramming.md} section
 * "Observations -&gt; 2. Order of looping in dynamic programming -&gt; When to Loop Left to Right".
 */
public class ClimbingStairs {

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
