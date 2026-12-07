package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

import java.util.Arrays;

/**
 * Numbers At Most N Given Digit Set
 *
 * <p>Given a sorted array of single-digit strings {@code digits} (each from {@code "1"} to
 * {@code "9"} with no duplicates) and a positive integer {@code n}, return the number of positive
 * integers that can be written using digits from {@code digits} (each usable any number of times)
 * that are less than or equal to {@code n}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= digits.length <= 9}</li>
 *   <li>{@code digits[i]} is a digit from {@code '1'} to {@code '9'}, strictly increasing</li>
 *   <li>{@code 1 <= n <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: digits = ["1","3","5","7"], n = 100
 * Output: 20
 * Explanation: There are 4^1 = 4 one-digit numbers and 4^2 = 16 two-digit numbers (at most 77 < 100),
 * and any 3-digit number is >= 111 > 100, giving 4 + 16 = 20.
 *
 * Input: digits = ["1","4","9"], n = 1000000000
 * Output: 29523
 * Explanation: All 1-to-9-digit numbers using {1, 4, 9} are <= 999999999 < 10^9 (and 10-digit ones
 * are >= 1111111111 > 10^9), giving 3^1 + 3^2 + ... + 3^9 = 3 + 9 + ... + 19683 = 29523.
 * </pre>
 *
 * <p>Technique practised: Digit DP with restricted candidate transitions, {@code tight} bound,
 * and leading-zero ({@code started}) state (see {@code DigitsCounting.md}:
 * "Problems List -> Numbers At Most N Given Digit Set").
 */
public class NumbersAtMostNGivenDigitSet {

    /**
     * Counts positive integers {@code <= n} formed solely from {@code digits}.
     *
     * @param digits sorted array of allowed non-zero digits
     * @param n      inclusive upper bound
     * @return count of valid positive integers {@code <= n}
     */
    public static int atMostNGivenDigitSet(String[] digits, int n) {
        // TODO: Implement Digit DP with (index, tight, started) allowing skipping leading zeros
        // before starting, or choosing digits from the provided set.
        return 0;
    }

    private static void check(String name, String[] digits, int n, int expected) {
        int actual = atMostNGivenDigitSet(digits, n);
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " digits=" + Arrays.toString(digits)
                + " n=" + n + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", new String[]{"1", "3", "5", "7"}, 100, 20);
        check("example 2", new String[]{"1", "4", "9"}, 1_000_000_000, 29523);
        check("single digit valid", new String[]{"7"}, 8, 1);
        check("single digit none valid", new String[]{"7"}, 6, 0);
        check("exact tight boundary", new String[]{"1", "2"}, 12, 4);
    }
}
