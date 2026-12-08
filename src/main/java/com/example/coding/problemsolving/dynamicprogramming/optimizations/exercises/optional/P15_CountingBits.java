package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

import java.util.Arrays;

/**
 * Counting Bits
 *
 * Given a non-negative integer n, return an integer array ans of length
 * n + 1 such that for every i (0 <= i <= n), ans[i] is the
 * number of 1-bits (popcount) in the binary representation of i.
 *
 * Solve in O(n) time without calling Integer.bitCount by expressing the DP
 * recurrence using bitwise operations: dp[i] = dp[i >> 1] + (i & 1) or
 * dp[i] = dp[i & (i - 1)] + 1.
 *
 * Constraints:
 * - 0 <= n <= 10^5
 *
 * Examples:
 * -
 * Input: n = 2
 * Output: [0, 1, 1]
 * Explanation: Binary forms of 0..2 are 0 (0 ones), 1 (1 one), and 10 (1 one),
 * producing [0, 1, 1].
 *
 * -
 * Input: n = 5
 * Output: [0, 1, 1, 2, 1, 2]
 * Explanation: Binary forms of 0..5 are 0 (0), 1 (1), 10 (1), 11 (2),
 * 100 (1), and 101 (2), producing [0, 1, 1, 2, 1, 2].
 *
 * Technique practised: Bitwise Manipulation in DP (Optimizations.md, Section 15).
 */
public class P15_CountingBits {

    /**
     * Returns an array of length n + 1 containing the popcount of each integer 0..n.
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
