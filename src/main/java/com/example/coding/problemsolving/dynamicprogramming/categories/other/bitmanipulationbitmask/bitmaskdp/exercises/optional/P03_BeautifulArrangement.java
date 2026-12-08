package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Beautiful Arrangement
 *
 * Suppose you have n integers labeled 1 through n. A permutation of those
 * n integers perm (1-indexed) is considered a beautiful arrangement if for
 * every i (1 <= i <= n), either:
 * - perm[i] is divisible by i, or
 * - i is divisible by perm[i].
 *
 * Given an integer n, return the number of beautiful arrangements you can construct.
 *
 * Constraints:
 * - 1 <= n <= 15
 *
 * Examples:
 * Input: n = 2
 * Output: 2
 * Explanation: Two valid permutations exist: [1, 2] (1 divides 1, 2 divides 2)
 * and [2, 1] (2 is divisible by index 1, and index 2 is divisible by 1).
 *
 * Input: n = 1
 * Output: 1
 * Explanation: The only permutation is [1], and 1 is divisible by index 1.
 *
 * Technique: Pattern A — DP over subsets / counting assignments (BitmaskDP.md — Section 3:
 * dp[mask] = number of valid placements of the subset mask into the first
 * Integer.bitCount(mask) positions).
 */
public class P03_BeautifulArrangement {

    /**
     * Counts the number of beautiful arrangements of 1..n.
     *
     * @param n number of integers
     * @return count of beautiful arrangements
     */
    public static int countArrangement(int n) {
        // TODO: implement using Pattern A bitmask DP over subsets
        return 0;
    }

    public static void main(String[] args) {
        check("n = 1", 1, countArrangement(1));
        check("n = 2", 2, countArrangement(2));
        check("n = 3", 3, countArrangement(3));
        check("n = 4", 8, countArrangement(4));
        check("n = 5", 10, countArrangement(5));
        check("n = 6", 36, countArrangement(6));
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
