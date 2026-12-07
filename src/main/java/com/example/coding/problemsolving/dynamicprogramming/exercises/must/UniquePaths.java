package com.example.coding.problemsolving.dynamicprogramming.exercises.must;

/**
 * Unique Paths
 *
 * <p>A robot is located at the top-left corner of an {@code m x n} grid. The robot can only move
 * either down or right at any point in time. Return the number of possible unique paths the robot
 * can take to reach the bottom-right corner.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= m, n &lt;= 100</li>
 *   <li>The answer fits in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: m = 3, n = 7
 * Output: 28
 * Explanation: Reaching (2, 6) from (0, 0) requires 2 Down and 6 Right moves (8 total); summing
 * dp[r][c] = dp[r-1][c] + dp[r][c-1] across the 3x7 grid yields C(8, 2) = 28 unique paths.
 *
 * Input: m = 3, n = 2
 * Output: 3
 * Explanation: Reaching (2, 1) takes 2 Down and 1 Right moves: Right-Down-Down, Down-Right-Down,
 * and Down-Down-Right (dp[2][1] = dp[1][1] + dp[2][0] = 2 + 1 = 3).
 * </pre>
 *
 * <p>Technique: Counting problems (calculating the number of possible solutions) — see
 * {@code DynamicProgramming.md} section "Categories -&gt; Counting problems".
 */
public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        // TODO: Implement unique paths counting using dynamic programming
        return 0;
    }

    public static void main(String[] args) {
        check(3, 7, 28);
        check(3, 2, 3);
        check(1, 1, 1);
        check(1, 5, 1);
        check(5, 1, 1);
        check(3, 3, 6);
    }

    private static void check(int m, int n, int expected) {
        int actual = uniquePaths(m, n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | m=%d, n=%d | expected=%d, actual=%d%n",
                status, m, n, expected, actual);
    }
}
