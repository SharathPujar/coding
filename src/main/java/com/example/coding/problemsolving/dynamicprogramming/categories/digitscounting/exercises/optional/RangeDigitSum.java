package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Range Digit Sum
 *
 * <p>Given two non-negative integers {@code low} and {@code high} ({@code 0 <= low <= high}),
 * return the sum of the digits of all integers in the inclusive range {@code [low, high]}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= low <= high <= 10^15}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: low = 8, high = 13
 * Output: 27
 * Explanation: 8 + 9 + (1 + 0) + (1 + 1) + (1 + 2) + (1 + 3) = 27.
 *
 * Input: low = 0, high = 999
 * Output: 13500
 * Explanation: Padding 0..999 to 3 digits, each position takes digits 0..9 equally often
 * (100 times each, sum 0+1+...+9 = 45), giving 3 * 100 * 45 = 13500.
 * </pre>
 *
 * <p>Technique practised: Digit DP with {@code (index, tight, sum)} state and prefix-range
 * subtraction {@code f(high) - f(low - 1)} (see {@code DigitsCounting.md}:
 * "Concept -> Example: Range digit sum" and "Concept of tight").
 */
public class RangeDigitSum {

    /**
     * Computes the sum of digits of all integers in {@code [low, high]}.
     *
     * @param low  lower bound of the inclusive range
     * @param high upper bound of the inclusive range
     * @return total sum of digits across {@code [low, high]}
     */
    public static long rangeDigitSum(long low, long high) {
        // TODO: Implement using top-down Digit DP with (index, tight, sum) memoization
        // and compute f(high) - f(low - 1).
        return 0L;
    }

    private static void check(String name, long expected, long actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example [8, 13]", 27L, rangeDigitSum(8L, 13L));
        check("example [0, 999]", 13500L, rangeDigitSum(0L, 999L));
        check("single digit [0, 9]", 45L, rangeDigitSum(0L, 9L));
        check("range [1, 100]", 901L, rangeDigitSum(1L, 100L));
        check("single element [5, 5]", 5L, rangeDigitSum(5L, 5L));
        check("zero [0, 0]", 0L, rangeDigitSum(0L, 0L));
    }
}
