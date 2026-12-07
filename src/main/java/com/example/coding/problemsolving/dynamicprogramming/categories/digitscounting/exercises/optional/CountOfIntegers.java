package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Count of Integers
 *
 * <p>Given two numeric strings {@code num1} and {@code num2} representing non-negative integers
 * with {@code num1 <= num2}, and two integers {@code minSum} and {@code maxSum}, return the count
 * of integers {@code x} such that {@code num1 <= x <= num2} and
 * {@code minSum <= digitSum(x) <= maxSum}. Since the answer can be large, return it modulo
 * {@code 1_000_000_007}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= num1.length <= num2.length <= 22}</li>
 *   <li>{@code 1 <= minSum <= maxSum <= 400}</li>
 *   <li>{@code num1} and {@code num2} do not have leading zeros.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: num1 = "1", num2 = "12", minSum = 1, maxSum = 8
 * Output: 11
 * Explanation: Digit sums of 1..12 are 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3;
 * every integer except 9 (sum 9 > 8) has digit sum in [1, 8], leaving 11.
 *
 * Input: num1 = "1", num2 = "5", minSum = 1, maxSum = 5
 * Output: 5
 * Explanation: Integers 1, 2, 3, 4, 5 have digit sums 1, 2, 3, 4, 5, all within [1, 5],
 * giving 5 valid integers.
 * </pre>
 *
 * <p>Technique practised: String-bounded Digit DP with {@code dp[index][tight][sum]} and modulo
 * accumulation (see {@code DigitsCounting.md}: "Examples -> Count of Integers").
 */
public class CountOfIntegers {

    /**
     * Counts integers in {@code [num1, num2]} whose digit sum lies in {@code [minSum, maxSum]}.
     *
     * @param num1   inclusive lower bound as a decimal string
     * @param num2   inclusive upper bound as a decimal string
     * @param minSum minimum allowed digit sum
     * @param maxSum maximum allowed digit sum
     * @return count modulo {@code 1_000_000_007}
     */
    public static int count(String num1, String num2, int minSum, int maxSum) {
        // TODO: Implement Digit DP over string digits tracking (index, tight, sum)
        // with pruning when sum > maxSum, returning count(num2) - count(num1 - 1) mod 1e9+7.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1 [1, 12] sum [1, 8]", 11, count("1", "12", 1, 8));
        check("example 2 [1, 5] sum [1, 5]", 5, count("1", "5", 1, 5));
        check("exact match [10, 10] sum [1, 1]", 1, count("10", "10", 1, 1));
        check("no match [10, 10] sum [2, 5]", 0, count("10", "10", 2, 5));
        check("powers of ten [1, 100] sum [1, 1]", 3, count("1", "100", 1, 1));
    }
}
