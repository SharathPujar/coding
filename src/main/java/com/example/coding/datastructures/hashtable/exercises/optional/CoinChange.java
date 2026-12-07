package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Coin Change (Memoized Recursion).
 *
 * <p>Given an integer array {@code coins} representing coins of different denominations and an
 * integer {@code amount} representing a total amount of money, return the fewest number of coins
 * needed to make up that amount. If that amount cannot be made up by any combination of the coins,
 * return {@code -1}. You may assume you have an infinite number of each kind of coin.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= coins.length &lt;= 12</li>
 *   <li>1 &lt;= coins[i] &lt;= 2^31 - 1</li>
 *   <li>0 &lt;= amount &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: coins = [1, 2, 5], amount = 11
 * Output: 3
 * Explanation: 11 can be formed with 3 coins via 5 + 5 + 1 = 11; at most 10 is reachable
 * with 2 coins (5 + 5), so 3 is the minimum.
 *
 * Input: coins = [2], amount = 3
 * Output: -1
 * Explanation: Only coins of value 2 exist, so every combination sums to an even number
 * and cannot equal 3.
 * </pre>
 *
 * <p>Technique: 9. HashMap as Cache (HashTable.md).
 */
public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        // TODO: Use a HashMap<Integer, Integer> memo cache mapping remaining amount -> min coins.
        return -1;
    }

    public static void main(String[] args) {
        check("standard coins", coinChange(new int[] {1, 2, 5}, 11), 3);
        check("impossible amount", coinChange(new int[] {2}, 3), -1);
        check("zero amount", coinChange(new int[] {1}, 0), 0);
        check("greedy fails", coinChange(new int[] {1, 3, 4}, 6), 2);
        check("larger amount (requires memoization)", coinChange(new int[] {1, 2, 5}, 100), 20);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
