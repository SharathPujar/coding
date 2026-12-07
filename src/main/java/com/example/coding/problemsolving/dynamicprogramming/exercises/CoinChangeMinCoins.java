package com.example.coding.problemsolving.dynamicprogramming.exercises;

import java.util.Arrays;

/**
 * Coin Change (Minimum Coins)
 *
 * <p>Given an integer array {@code coins} representing coins of different denominations and an
 * integer {@code amount}, return the fewest number of coins needed to make up that amount. If that
 * amount of money cannot be made up by any combination of the coins, return {@code -1}. You may
 * assume that you have an infinite number of each kind of coin.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= coins.length &lt;= 12</li>
 *   <li>1 &lt;= coins[i] &lt;= 2^31 - 1</li>
 *   <li>0 &lt;= amount &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: coins = [1, 2, 5], amount = 11 -&gt; Output: 3 (5 + 5 + 1)</li>
 *   <li>Input: coins = [2], amount = 3 -&gt; Output: -1</li>
 * </ul>
 *
 * <p>Technique: Optimization problems (determining the minimum solution) — see
 * {@code DynamicProgramming.md} section "Categories -&gt; Optimization problems".
 */
public class CoinChangeMinCoins {

    public static int coinChange(int[] coins, int amount) {
        // TODO: Implement minimum coin change using dynamic programming
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 5}, 11, 3);
        check(new int[]{2}, 3, -1);
        check(new int[]{1}, 0, 0);
        check(new int[]{1}, 1, 1);
        check(new int[]{1, 3, 4}, 6, 2);
        check(new int[]{2, 5, 10, 1}, 27, 4);
    }

    private static void check(int[] coins, int amount, int expected) {
        int actual = coinChange(coins, amount);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | coins=%s, amount=%d | expected=%d, actual=%d%n",
                status, Arrays.toString(coins), amount, expected, actual);
    }
}
