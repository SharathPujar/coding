package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Number of Digit One
 *
 * <p>Given a non-negative integer {@code n}, count the total number of digit {@code 1} appearing
 * in all non-negative integers less than or equal to {@code n}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 13
 * Output: 6
 * Explanation: Digit 1 appears in 1, 10, 11 (twice), 12, 13 -> 6 occurrences.
 *
 * Input: n = 0
 * Output: 0
 * Explanation: The only non-negative integer <= 0 is 0, which contains no digit 1.
 * </pre>
 *
 * <p>Technique practised: Digit DP tracking accumulated digit occurrences
 * {@code dp[index][tight][oneCount]} (see {@code DigitsCounting.md}:
 * "Examples -> Number of Digit One").
 */
public class NumberOfDigitOne {

    /**
     * Counts total occurrences of digit {@code 1} in all integers from {@code 0} to {@code n}.
     *
     * @param n inclusive upper bound
     * @return number of times digit {@code 1} appears
     */
    public static int countDigitOne(int n) {
        // TODO: Implement Digit DP with state (index, tight, oneCount) over digits of n.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example n=13", 6, countDigitOne(13));
        check("edge n=0", 0, countDigitOne(0));
        check("edge n=1", 1, countDigitOne(1));
        check("single digit n=9", 1, countDigitOne(9));
        check("up to 100", 21, countDigitOne(100));
    }
}
