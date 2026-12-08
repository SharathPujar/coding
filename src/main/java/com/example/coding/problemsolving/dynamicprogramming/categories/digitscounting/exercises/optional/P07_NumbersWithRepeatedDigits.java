package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Numbers With Repeated Digits
 *
 * Given a positive integer n, return the number of positive integers in the range
 * [1, n] that have at least one repeated digit.
 *
 * Constraints:
 * - 1 <= n <= 10^9
 *
 * Examples:
 * Input: n = 20
 * Output: 1
 * Explanation: The only positive integer <= 20 with a repeated digit is 11.
 *
 * Input: n = 100
 * Output: 10
 * Explanation: The 10 integers in [1, 100] with repeated digits are 11, 22, 33, 44, 55, 66, 77,
 * 88, 99 (repeated non-zero digit), and 100 (repeated 0).
 *
 * Technique practised: Bitmask Digit DP with (index, tight, started, usedMask)
 * using complementary counting n - uniqueDigitCount(n) (see DigitsCounting.md:
 * "Problems List -> Numbers With Repeated Digits").
 */
public class P07_NumbersWithRepeatedDigits {

    /**
     * Counts positive integers in [1, n] that contain at least one repeated digit.
     *
     * @param n inclusive upper bound
     * @return count of integers in [1, n] with repeated digits
     */
    public static int numDupDigitsAtMostN(int n) {
        // TODO: Count integers in [1, n] with all unique digits using Digit DP
        // (index, tight, started, usedDigitBitmask) and subtract from n.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example n=20", 1, numDupDigitsAtMostN(20));
        check("example n=100", 10, numDupDigitsAtMostN(100));
        check("n=1000", 262, numDupDigitsAtMostN(1000));
        check("single digit n=9", 0, numDupDigitsAtMostN(9));
        check("boundary n=11", 1, numDupDigitsAtMostN(11));
    }
}
