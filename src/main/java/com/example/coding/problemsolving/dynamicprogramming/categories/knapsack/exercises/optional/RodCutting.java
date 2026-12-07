package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Rod Cutting
 *
 * <p>Given a rod of length {@code n = prices.length} and an array {@code prices} where
 * {@code prices[i]} is the price of a piece of length {@code i + 1}, determine the maximum
 * revenue obtainable by cutting up the rod and selling the pieces. Any piece length may be used
 * multiple times.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= prices.length <= 10^3}</li>
 *   <li>{@code prices[i] >= 0}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: prices = [1, 5, 8, 9, 10, 17, 17, 20]
 * Output: 22
 * Explanation: Cutting the length-8 rod into lengths 2 (prices[1] = 5) and 6 (prices[5] = 17) yields 5 + 17 = 22, beating uncut prices[7] = 20.
 *
 * Input: prices = [3, 5, 8, 9, 10, 17, 17, 20]
 * Output: 24
 * Explanation: Length-1 pieces give 3 per unit (higher than any longer piece's price-to-length ratio), so eight length-1 pieces yield 8 * 3 = 24.
 * </pre>
 *
 * <p>Technique: Unbounded Knapsack (see {@code Knapsack.md} section "Unbounded Knapsack").
 */
public class RodCutting {

    public static int maxRevenue(int[] prices) {
        // TODO: implement using unbounded knapsack DP over rod lengths 1..n
        return 0;
    }

    public static void main(String[] args) {
        runTest("Classic length 8 (2+6)", new int[]{1, 5, 8, 9, 10, 17, 17, 20}, 22);
        runTest("Unit cuts optimal", new int[]{3, 5, 8, 9, 10, 17, 17, 20}, 24);
        runTest("Equal split (2+2)", new int[]{2, 5, 7, 8}, 10);
        runTest("Empty rod", new int[]{}, 0);
        runTest("Single unit rod", new int[]{7}, 7);
    }

    private static void runTest(String name, int[] prices, int expected) {
        int actual = maxRevenue(prices);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | prices=%s | expected=%d, actual=%d%n",
                status, name, Arrays.toString(prices), expected, actual);
    }
}
