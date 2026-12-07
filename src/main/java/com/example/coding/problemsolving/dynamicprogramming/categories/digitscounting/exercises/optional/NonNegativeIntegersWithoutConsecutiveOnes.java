package com.example.coding.problemsolving.dynamicprogramming.categories.digitscounting.exercises.optional;

/**
 * Non-negative Integers without Consecutive Ones
 *
 * <p>Given a non-negative integer {@code n}, return the number of integers in {@code [0, n]}
 * whose binary representations do not contain consecutive ones.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 5
 * Output: 5
 * Explanation: Binary representations of 0..5 are 0, 1, 10, 11, 100, 101; only 3 (11) has
 * consecutive ones, leaving 5 valid integers.
 *
 * Input: n = 1
 * Output: 2
 * Explanation: Binary representations of 0..1 are 0 and 1; neither contains consecutive ones,
 * leaving 2 valid integers.
 * </pre>
 *
 * <p>Technique practised: Binary Digit DP tracking {@code (bitIndex, tight, prevBit)}
 * (see {@code DigitsCounting.md}:
 * "Problems List -> Non-negative Integers without Consecutive Ones").
 */
public class NonNegativeIntegersWithoutConsecutiveOnes {

    /**
     * Counts integers in {@code [0, n]} without consecutive {@code 1} bits in binary.
     *
     * @param n inclusive upper bound
     * @return count of valid non-negative integers
     */
    public static int findIntegers(int n) {
        // TODO: Implement binary Digit DP over the bits of n tracking (index, tight, prevBit).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = expected == actual ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example n=5", 5, findIntegers(5));
        check("edge n=0", 1, findIntegers(0));
        check("edge n=1", 2, findIntegers(1));
        check("n=2", 3, findIntegers(2));
        check("n=3 (11 excluded)", 3, findIntegers(3));
        check("n=8", 6, findIntegers(8));
    }
}
