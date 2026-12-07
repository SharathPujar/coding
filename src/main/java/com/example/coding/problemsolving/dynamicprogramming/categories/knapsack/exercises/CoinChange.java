package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises;

import java.util.Arrays;

/**
 * Coin Change (Minimum Coins)
 *
 * <p>Given an integer array {@code coins} representing coin denominations (unlimited supply of
 * each) and an integer {@code amount}, return the fewest number of coins needed to make up that
 * amount. If that amount cannot be made up by any combination of the coins, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= coins.length <= 12}</li>
 *   <li>{@code 1 <= coins[i] <= 2^31 - 1}</li>
 *   <li>{@code 0 <= amount <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * coins = [1, 2, 5], amount = 11 -> 3  (5 + 5 + 1)
 * coins = [2], amount = 3 -> -1
 * </pre>
 *
 * <p>Technique: Coin Change (Minimum Coins) (see {@code Knapsack.md} section
 * "Coin Change (Minimum Coins)").
 */
public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        // TODO: implement using unbounded min-cost 1D DP (ascending amount loop)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard denominations", new int[]{1, 2, 5}, 11, 3);
        runTest("Impossible amount", new int[]{2}, 3, -1);
        runTest("Zero amount", new int[]{1}, 0, 0);
        runTest("Greedy trap", new int[]{1, 3, 4}, 6, 2);
        runTest("Unsorted coins", new int[]{2, 5, 10, 1}, 27, 4);
        runTest("Empty coins, positive amount", new int[]{}, 5, -1);
        runTest("Empty coins, zero amount", new int[]{}, 0, 0);
    }

    private static void runTest(String name, int[] coins, int amount, int expected) {
        int actual = coinChange(coins, amount);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | coins=%s, amount=%d | expected=%d, actual=%d%n",
                status, name, Arrays.toString(coins), amount, expected, actual);
    }
}
