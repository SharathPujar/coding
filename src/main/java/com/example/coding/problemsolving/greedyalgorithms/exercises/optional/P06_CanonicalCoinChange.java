package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Coin Change — Canonical Greedy Denomination Selection.
 *
 * Given a canonical set of positive coin denominations coins (in any order, unlimited
 * supply of each coin) and a non-negative target amount, return the minimum number of
 * coins needed to make amount using the greedy strategy: at each step, repeatedly take the
 * largest coin denomination that does not exceed the remaining amount. Return -1 if the
 * remaining amount cannot be reduced to 0.
 *
 * Note: Greedy coin change is optimal for canonical coin systems such as {1, 5, 10, 20}
 * or US currency {1, 5, 10, 25}, though it is not optimal for arbitrary coin systems.
 *
 * Constraints:
 * - 0 <= coins.length <= 100
 * - 1 <= coins[i] <= 10^6
 * - 0 <= amount <= 10^9
 *
 * Examples:
 * -
 * Input: coins = [1, 5, 10, 20], amount = 36
 * Output: 4
 * Explanation: Sort descending [20, 10, 5, 1]. Greedily take 20 (rem 16),
 * 10 (rem 6), 5 (rem 1), and 1 (rem 0), using 4 coins total.
 *
 * -
 * Input: coins = [25, 10, 5, 1], amount = 63
 * Output: 6
 * Explanation: Take two 25s (63 -> 38 -> 13), one 10 (13 -> 3,
 * skipping 5), and three 1s (3 -> 0), giving 2 + 1 + 3 = 6 coins.
 *
 * Technique: Greedy Largest-Denomination Selection — "Example 2: The Coin Change Problem
 * (Canonical Greedy Case)" in GreedyAlgorithms.md.
 */
public class P06_CanonicalCoinChange {

    /**
     * Returns the number of coins selected greedily to form amount, or -1 if
     * exact change cannot be made.
     *
     * @param coins  available coin denominations
     * @param amount target amount
     * @return coin count, or -1 if impossible
     */
    public static int minCoinsGreedy(int[] coins, int amount) {
        // TODO: Sort denominations descending and greedily subtract the largest coin <= amount.
        return 0;
    }

    private static void check(String name, int[] coins, int amount, int expected) {
        int actual = minCoinsGreedy(coins, amount);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("notes example", new int[]{1, 5, 10, 20}, 36, 4);
        check("US coins unsorted", new int[]{10, 1, 25, 5}, 63, 6);
        check("zero amount", new int[]{1, 5, 10}, 0, 0);
        check("cannot make exact change", new int[]{5, 10}, 3, -1);
        check("empty coins with positive amount", new int[]{}, 5, -1);
    }
}
