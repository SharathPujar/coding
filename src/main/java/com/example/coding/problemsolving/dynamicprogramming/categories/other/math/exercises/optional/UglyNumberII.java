package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises.optional;

/**
 * Ugly Number II
 *
 * <p>An ugly number is a positive integer whose prime factors are limited to 2, 3, and 5.
 * Given an integer {@code n}, return the {@code n}-th ugly number (1-indexed).
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 1690</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 10
 * Output: 12
 * Explanation: The first 10 ugly numbers (prime factors only in {2, 3, 5}) in order are
 * 1, 2, 3, 4, 5, 6, 8, 9, 10, 12 (skipping 7 and 11), so the 10th value is 12 = 2^2 * 3.
 *
 * Input: n = 1
 * Output: 1
 * Explanation: 1 has no prime factors outside {2, 3, 5}, so by convention it is the
 * 1st ugly number in the sequence.
 * </pre>
 *
 * <p>Technique: Multi-pointer Dynamic Programming / Prime-factor sequence generation
 * (see Math.md, section "### Medium" - Ugly Number II).
 */
public class UglyNumberII {

    /**
     * Returns the n-th ugly number whose only prime factors are 2, 3, and 5.
     *
     * @param n 1-based index of the ugly number to compute
     * @return the n-th ugly number
     */
    public static int nthUglyNumber(int n) {
        // TODO: implement using three-pointer DP tracking multiples of 2, 3, and 5
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("first ugly number (n=1)", 1, nthUglyNumber(1));
        check("second ugly number (n=2)", 2, nthUglyNumber(2));
        check("tenth ugly number (n=10)", 12, nthUglyNumber(10));
        check("fifteenth ugly number (n=15)", 24, nthUglyNumber(15));
        check("upper bound (n=1690)", 2123366400, nthUglyNumber(1690));
    }
}
