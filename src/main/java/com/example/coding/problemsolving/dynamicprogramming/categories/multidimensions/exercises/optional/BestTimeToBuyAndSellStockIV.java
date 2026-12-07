package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.optional;

/**
 * Best Time to Buy and Sell Stock IV.
 *
 * <p>Given an integer {@code k} and an array {@code prices} where {@code prices[i]} is the price
 * of a stock on day {@code i}, return the maximum profit you can achieve by completing at most
 * {@code k} transactions (one buy and one sell). You may not engage in multiple transactions
 * simultaneously (you must sell the stock before buying again).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= k <= 100}</li>
 *   <li>{@code 0 <= prices.length <= 1000}</li>
 *   <li>{@code 0 <= prices[i] <= 1000}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: k = 2, prices = [2, 4, 1]
 * Output: 2
 * Explanation: Buy on day 0 (price = 2) and sell on day 1 (price = 4) for profit 4 - 2 = 2.
 *              Day 2 (price = 1) offers no further profit, so 1 transaction is optimal.
 *
 * Input: k = 2, prices = [3, 2, 6, 5, 0, 3]
 * Output: 7
 * Explanation: Buy on day 1 (price = 2) and sell on day 2 (price = 6) for profit 4,
 *              then buy on day 4 (price = 0) and sell on day 5 (price = 3) for profit 3 (4 + 3 = 7).
 * </pre>
 *
 * <p>Technique practised: 2D DP over transaction count and day index with {@code maxDiff}
 * optimization and greedy {@code k >= n / 2} fast path (MultiDimensions.md -
 * "Best Time to Buy and Sell Stock IV").
 */
public class BestTimeToBuyAndSellStockIV {

    /**
     * Returns the maximum profit achievable with at most {@code k} buy/sell transactions.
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
