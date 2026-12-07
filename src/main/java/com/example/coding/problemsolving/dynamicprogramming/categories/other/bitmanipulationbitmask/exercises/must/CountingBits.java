package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.must;

import java.util.Arrays;

/**
 * Counting Bits
 *
 * <p>Given an integer {@code n}, return an array {@code ans} of length {@code n + 1} such that
 * for each {@code i} ({@code 0 <= i <= n}), {@code ans[i]} is the number of {@code 1}'s in the
 * binary representation of {@code i}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 2
 * Output: [0, 1, 1]
 * Explanation: Binary representations for 0..2 are 0 (0 ones), 1 (1 one), and 10 (1 one).
 *
 * Input: n = 5
 * Output: [0, 1, 1, 2, 1, 2]
 * Explanation: Binary representations for 0..5 are 0 (0), 1 (1), 10 (1), 11 (2),
 *              100 (1), and 101 (2).
 * </pre>
 *
 * <p>Technique practised: Bit Manipulation with right shift and bitwise AND
 * ({@code (i >> 1)} and {@code (i & 1)}, or Kernighan's {@code i & (i - 1)})
 * (see {@code BitManipulationBitmask.md} - "Key Concepts: Bit Manipulation").
 */
public class CountingBits {

    public static int[] countBits(int n) {
        // TODO: Implement in O(n) time using bit manipulation.
        return new int[0];
    }

    private static void runTest(String name, int n, int[] expected) {
        int[] actual = countBits(n);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | n=%d | expected=%s | actual=%s%n",
                status, name, n, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Zero", 0, new int[]{0});
        runTest("Small n=2", 2, new int[]{0, 1, 1});
        runTest("n=5", 5, new int[]{0, 1, 1, 2, 1, 2});
        runTest("Power of two n=8", 8, new int[]{0, 1, 1, 2, 1, 2, 2, 3, 1});
    }
}
