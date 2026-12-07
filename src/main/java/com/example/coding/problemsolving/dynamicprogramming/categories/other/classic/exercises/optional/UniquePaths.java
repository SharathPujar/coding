package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

/**
 * Unique Paths
 *
 * <p>There is a robot on an {@code m x n} grid. The robot is initially located at the top-left
 * corner {@code (0, 0)} and tries to move to the bottom-right corner {@code (m - 1, n - 1)}.
 * The robot can only move either down or right at any point in time. Return the number of possible
 * unique paths that the robot can take to reach the bottom-right corner.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= m, n &lt;= 100</li>
 *   <li>The answer will be less than or equal to 2 * 10^9.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: m = 3, n = 7<br>
 *       Output: 28<br>
 *       Explanation: Reaching (2, 6) from (0, 0) takes m - 1 = 2 down moves and n - 1 = 6 right moves (8 steps total), giving C(8, 2) = 28 unique paths.</li>
 *   <li>Input: m = 3, n = 2<br>
 *       Output: 3<br>
 *       Explanation: Reaching (2, 1) requires 2 down moves and 1 right move (C(3, 1) = 3 paths): Right-&gt;Down-&gt;Down, Down-&gt;Right-&gt;Down, and Down-&gt;Down-&gt;Right.</li>
 * </ul>
 *
 * <p>Technique: 2D Grid DP / Traversal
 * (Classic.md - "2D Grid Traversal - Just use DFS?").
 */
public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        // TODO: Compute number of unique paths using 2D/1D DP
        return 0;
    }

    public static void main(String[] args) {
        runTest("3x7 grid", 3, 7, 28);
        runTest("3x2 grid", 3, 2, 3);
        runTest("1x1 grid", 1, 1, 1);
        runTest("Single row 1x5", 1, 5, 1);
        runTest("3x3 grid", 3, 3, 6);
    }

    private static void runTest(String name, int m, int n, int expected) {
        int actual = uniquePaths(m, n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | m=%d, n=%d | expected=%d | actual=%d%n",
                status, name, m, n, expected, actual);
    }
}
