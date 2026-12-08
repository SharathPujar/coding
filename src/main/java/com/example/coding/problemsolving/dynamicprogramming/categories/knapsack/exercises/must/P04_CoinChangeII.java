package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.must;

import java.util.Arrays;

/**
 * Coin Change II (Number of Ways)
 *
 * Given an integer array coins representing coins of different denominations (unlimited
 * supply) and an integer amount, return the number of combinations that make up that
 * amount. Order does not matter (1 + 2 and 2 + 1 count as one combination).
 *
 * Constraints:
 * - 0 <= coins.length <= 300
 * - 1 <= coins[i] <= 5000
 * - 0 <= amount <= 5000
 *
 * Examples:
 * Input: amount = 5, coins = [1, 2, 5]
 * Output: 4
 * Explanation: The 4 unordered combinations summing to 5 are [5], [2, 2, 1], [2, 1, 1, 1], and [1, 1, 1, 1, 1].
 *
 * Input: amount = 3, coins = [2]
 * Output: 0
 * Explanation: Only multiples of 2 can be formed using coin 2, so there are 0 ways to make 3.
 *
 * Technique: Coin Change II (Number of Ways) with coins as the outer loop and ascending
 * amount as the inner loop (see Knapsack.md section "Coin Change II (Number of Ways)").
 */
public class P04_CoinChangeII {

    public static int change(int amount, int[] coins) {
        // TODO: implement using unbounded combinations DP (coins outer, amount ascending inner)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Notes example", 5, new int[]{1, 2, 5}, 4);
        runTest("Impossible amount", 3, new int[]{2}, 0);
        runTest("Single exact coin", 10, new int[]{10}, 1);
        runTest("Zero amount with coins", 0, new int[]{1, 2, 5}, 1);
        runTest("Zero amount, empty coins", 0, new int[]{}, 1);
        runTest("Positive amount, empty coins", 4, new int[]{}, 0);
    }

    private static void runTest(String name, int amount, int[] coins, int expected) {
        int actual = change(amount, coins);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | amount=%d, coins=%s | expected=%d, actual=%d%n",
                status, name, amount, Arrays.toString(coins), expected, actual);
    }
}
