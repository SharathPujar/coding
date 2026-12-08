package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.optional;

/**
 * Best Time to Buy and Sell Stock IV.
 *
 * Given an integer k and an array prices where prices[i] is the price
 * of a stock on day i, return the maximum profit you can achieve by completing at most
 * k transactions (one buy and one sell). You may not engage in multiple transactions
 * simultaneously (you must sell the stock before buying again).
 *
 * Constraints:
 * - 0 <= k <= 100
 * - 0 <= prices.length <= 1000
 * - 0 <= prices[i] <= 1000
 *
 * Examples:
 * Input: k = 2, prices = [2, 4, 1]
 * Output: 2
 * Explanation: Buy on day 0 (price = 2) and sell on day 1 (price = 4) for profit 4 - 2 = 2.
 * Day 2 (price = 1) offers no further profit, so 1 transaction is optimal.
 *
 * Input: k = 2, prices = [3, 2, 6, 5, 0, 3]
 * Output: 7
 * Explanation: Buy on day 1 (price = 2) and sell on day 2 (price = 6) for profit 4,
 * then buy on day 4 (price = 0) and sell on day 5 (price = 3) for profit 3 (4 + 3 = 7).
 *
 * Technique practised: 2D DP over transaction count and day index with maxDiff
 * optimization and greedy k >= n / 2 fast path (MultiDimensions.md -
 * "Best Time to Buy and Sell Stock IV").
 */
public class P03_BestTimeToBuyAndSellStockIV {

    /**
     * Returns the maximum profit achievable with at most k buy/sell transactions.
     *
     * @param k      maximum number of transactions allowed
     * @param prices daily stock prices
     * @return maximum profit
     */
    public static int maxProfit(int k, int[] prices) {
        // TODO: Implement 2D DP dp[i][j] for at most i transactions up to day j (with k >= n/2 greedy check).
        return 0;
    }

    public static void main(String[] args) {
        check("single profit", 2, new int[] {2, 4, 1}, 2);
        check("two transactions", 2, new int[] {3, 2, 6, 5, 0, 3}, 7);
        check("zero transactions", 0, new int[] {1, 5, 3, 8}, 0);
        check("empty prices", 2, new int[] {}, 0);
        check("single day", 2, new int[] {5}, 0);
        check("decreasing prices", 2, new int[] {7, 6, 4, 3, 1}, 0);
        check("unlimited transactions fast path", 100, new int[] {1, 2, 3, 4, 5}, 4);
    }

    private static void check(String name, int k, int[] prices, int expected) {
        int actual = maxProfit(k, prices);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
