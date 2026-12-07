package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises;

/**
 * Perfect Squares
 *
 * <p>Given a non-negative integer {@code n}, return the least number of perfect square numbers
 * ({@code 1, 4, 9, 16, ...}) that sum to {@code n}. Each perfect square may be reused any number
 * of times.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * n = 12 -> 3  (4 + 4 + 4)
 * n = 13 -> 2  (4 + 9)
 * </pre>
 *
 * <p>Technique: Coin Change (Minimum Coins) where squares {@code k * k} act as coin denominations
 * (see {@code Knapsack.md} section "Coin Change (Minimum Coins)").
 */
public class PerfectSquares {

    public static int numSquares(int n) {
        // TODO: implement using minimum coins DP with perfect squares <= n
        return 0;
    }

    public static void main(String[] args) {
        runTest("Non-greedy 12 (4+4+4)", 12, 3);
        runTest("Two squares 13 (4+9)", 13, 2);
        runTest("Minimum positive 1", 1, 1);
        runTest("Exact square 16", 16, 1);
        runTest("Four squares needed 7 (4+1+1+1)", 7, 4);
        runTest("Zero edge case", 0, 0);
    }

    private static void runTest(String name, int n, int expected) {
        int actual = numSquares(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | n=%d | expected=%d, actual=%d%n",
                status, name, n, expected, actual);
    }
}
