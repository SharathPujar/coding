package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Coin Change — Canonical Greedy Denomination Selection.
 *
 * <p>Given a canonical set of positive coin denominations {@code coins} (in any order, unlimited
 * supply of each coin) and a non-negative target {@code amount}, return the minimum number of
 * coins needed to make {@code amount} using the greedy strategy: at each step, repeatedly take the
 * largest coin denomination that does not exceed the remaining amount. Return {@code -1} if the
 * remaining amount cannot be reduced to {@code 0}.
 *
 * <p>Note: Greedy coin change is optimal for canonical coin systems such as {@code {1, 5, 10, 20}}
 * or US currency {@code {1, 5, 10, 25}}, though it is not optimal for arbitrary coin systems.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= coins.length <= 100}</li>
 *   <li>{@code 1 <= coins[i] <= 10^6}</li>
 *   <li>{@code 0 <= amount <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *       Input: {@code coins = [1, 5, 10, 20]}, {@code amount = 36}<br>
 *       Output: {@code 4}<br>
 *       Explanation: Sort descending {@code [20, 10, 5, 1]}. Greedily take {@code 20} (rem 16),
 *       {@code 10} (rem 6), {@code 5} (rem 1), and {@code 1} (rem 0), using 4 coins total.
 *   </li>
 *   <li>
 *       Input: {@code coins = [25, 10, 5, 1]}, {@code amount = 63}<br>
 *       Output: {@code 6}<br>
 *       Explanation: Take two {@code 25}s (63 -&gt; 38 -&gt; 13), one {@code 10} (13 -&gt; 3,
 *       skipping {@code 5}), and three {@code 1}s (3 -&gt; 0), giving 2 + 1 + 3 = 6 coins.
 *   </li>
 * </ul>
 *
 * <p>Technique: Greedy Largest-Denomination Selection — "Example 2: The Coin Change Problem
 * (Canonical Greedy Case)" in GreedyAlgorithms.md.
 */
public class CanonicalCoinChange {

    /**
     * Returns the number of coins selected greedily to form {@code amount}, or {@code -1} if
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
