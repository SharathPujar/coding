package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Beautiful Arrangement
 *
 * <p>Suppose you have {@code n} integers labeled {@code 1} through {@code n}. A permutation of those
 * {@code n} integers {@code perm} (1-indexed) is considered a <em>beautiful arrangement</em> if for
 * every {@code i} ({@code 1 <= i <= n}), either:
 * <ul>
 *   <li>{@code perm[i]} is divisible by {@code i}, or</li>
 *   <li>{@code i} is divisible by {@code perm[i]}.</li>
 * </ul>
 *
 * <p>Given an integer {@code n}, return the number of beautiful arrangements you can construct.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 15}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 2
 * Output: 2
 * Explanation: Two valid permutations exist: [1, 2] (1 divides 1, 2 divides 2)
 *   and [2, 1] (2 is divisible by index 1, and index 2 is divisible by 1).
 *
 * Input: n = 1
 * Output: 1
 * Explanation: The only permutation is [1], and 1 is divisible by index 1.
 * </pre>
 *
 * <p>Technique: Pattern A — DP over subsets / counting assignments (BitmaskDP.md — Section 3:
 * {@code dp[mask]} = number of valid placements of the subset {@code mask} into the first
 * {@code Integer.bitCount(mask)} positions).
 */
public class BeautifulArrangement {

    /**
     * Counts the number of beautiful arrangements of {@code 1..n}.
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
