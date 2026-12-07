package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Digit Count in Range
 *
 * <p>Given a single digit {@code d} ({@code 0 <= d <= 9}) and two integers {@code low} and
 * {@code high}, return the number of times digit {@code d} occurs in all integers in the inclusive
 * range {@code [low, high]}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= d <= 9}</li>
 *   <li>{@code 0 <= low <= high <= 2 * 10^8}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: d = 1, low = 1, high = 13
 * Output: 6
 * Explanation: Digit 1 appears in 1 (1), 10 (1), 11 (2), 12 (1), and 13 (1), totaling 6.
 *
 * Input: d = 3, low = 100, high = 250
 * Output: 35
 * Explanation: Digit 3 appears 0 times in the hundreds place, 20 times in the tens place
 * (130..139 and 230..239), and 15 times in the units place (103..193 and 203..243), totaling 35.
 * </pre>
 *
 * <p>Technique practised: Generalized digit-occurrence counting across a range {@code [low, high]}
 * with leading-zero awareness when {@code d == 0} (see {@code DigitsCounting.md}:
 * "Concept -> Statement" and "Examples -> Number of Digit One").
 */
public class DigitCountInRange {

    /**
     * Counts occurrences of digit {@code d} across all integers in {@code [low, high]}.
     *
     * @param d    target digit {@code 0..9}
     * @param low  inclusive lower bound
     * @param high inclusive upper bound
     * @return total occurrences of {@code d} in {@code [low, high]}
     */
    public static int digitsCount(int d, int low, int high) {
        // TODO: Implement Digit DP tracking (index, tight, started, count) and subtract
        // f(low - 1) from f(high), handling d == 0 without counting leading zeros.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("digit 1 in [1, 13]", 6, digitsCount(1, 1, 13));
        check("digit 3 in [100, 250]", 35, digitsCount(3, 100, 250));
        check("digit 0 in [1, 10] (ignore leading zeros)", 1, digitsCount(0, 1, 10));
        check("digit 0 in [0, 10] (includes 0)", 2, digitsCount(0, 0, 10));
        check("single number [5, 5] for digit 5", 1, digitsCount(5, 5, 5));
    }
}
