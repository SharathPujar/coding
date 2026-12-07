package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

import java.util.Arrays;

/**
 * Counting Bits
 *
 * <p>Given a non-negative integer {@code n}, return an integer array {@code ans} of length
 * {@code n + 1} such that for every {@code i} ({@code 0 <= i <= n}), {@code ans[i]} is the
 * number of {@code 1}-bits (popcount) in the binary representation of {@code i}.
 *
 * <p>Solve in {@code O(n)} time without calling {@code Integer.bitCount} by expressing the DP
 * recurrence using bitwise operations: {@code dp[i] = dp[i >> 1] + (i & 1)} or
 * {@code dp[i] = dp[i & (i - 1)] + 1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code n = 2}<br>
 *     Output: {@code [0, 1, 1]}<br>
 *     Explanation: Binary forms of 0..2 are {@code 0} (0 ones), {@code 1} (1 one), and {@code 10} (1 one),
 *     producing {@code [0, 1, 1]}.
 *   </li>
 *   <li>
 *     Input: {@code n = 5}<br>
 *     Output: {@code [0, 1, 1, 2, 1, 2]}<br>
 *     Explanation: Binary forms of 0..5 are {@code 0} (0), {@code 1} (1), {@code 10} (1), {@code 11} (2),
 *     {@code 100} (1), and {@code 101} (2), producing {@code [0, 1, 1, 2, 1, 2]}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Bitwise Manipulation in DP</b> (Optimizations.md, Section 15).
 */
public class CountingBits {

    /**
     * Returns an array of length {@code n + 1} containing the popcount of each integer {@code 0..n}.
     *
     * @param n non-negative upper bound
     * @return array of bit counts
     */
    public static int[] countBits(int n) {
        // TODO: Implement O(n) DP using bitwise transitions (i >> 1 and i & 1, or i & (i - 1)).
        return new int[0];
    }

    private static void check(String name, int n, int[] expected) {
        int[] actual = countBits(n);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("n=0", 0, new int[] {0});
        check("n=1", 1, new int[] {0, 1});
        check("n=2", 2, new int[] {0, 1, 1});
        check("n=5", 5, new int[] {0, 1, 1, 2, 1, 2});
        check("n=8", 8, new int[] {0, 1, 1, 2, 1, 2, 2, 3, 1});
    }
}
