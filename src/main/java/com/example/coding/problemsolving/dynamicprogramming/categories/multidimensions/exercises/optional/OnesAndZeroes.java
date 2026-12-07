package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.optional;

/**
 * Ones and Zeroes.
 *
 * <p>Given an array of binary strings {@code strs} and two integers {@code m} and {@code n},
 * return the size of the largest subset of {@code strs} such that there are at most {@code m}
 * {@code '0'}s and {@code n} {@code '1'}s in the subset.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= strs.length <= 600}</li>
 *   <li>{@code 1 <= strs[i].length() <= 100}</li>
 *   <li>{@code 0 <= m, n <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: strs = ["10", "0001", "111001", "1", "0"], m = 5, n = 3
 * Output: 4 (subset {"10", "0001", "1", "0"})
 * Explanation: Counts (zeros, ones) are "10": (1,1), "0001": (3,1), "111001": (2,4), "1": (0,1), "0": (1,0).
 *              "111001" exceeds n = 3 ones, while the remaining 4 strings use 5 <= 5 zeros and 3 <= 3 ones.
 *
 * Input: strs = ["10", "0", "1"], m = 1, n = 1
 * Output: 2 (subset {"0", "1"})
 * Explanation: Picking "0" (1, 0) and "1" (0, 1) uses 1 zero and 1 one for 2 strings,
 *              whereas "10" (1, 1) uses the entire budget for only 1 string.
 * </pre>
 *
 * <p>Technique practised: 3D DP / Multi-Constraint 0/1 Knapsack (MultiDimensions.md -
 * "3D DP Example: 0/1 Knapsack with Multiple Constraint").
 */
public class OnesAndZeroes {

    /**
     * Returns the maximum number of strings from {@code strs} that can be formed with at most
     * {@code m} zeros and {@code n} ones.
     *
     * @param strs array of binary strings
     * @param m    maximum allowed count of '0' characters
     * @param n    maximum allowed count of '1' characters
     * @return largest subset size within both budgets
     */
    public static int findMaxForm(String[] strs, int m, int n) {
        // TODO: Implement multi-constraint 0/1 knapsack DP over (index, zeros, ones).
        return 0;
    }

    public static void main(String[] args) {
        check("standard example", new String[] {"10", "0001", "111001", "1", "0"}, 5, 3, 4);
        check("small budget", new String[] {"10", "0", "1"}, 1, 1, 2);
        check("none fit", new String[] {"00", "000"}, 1, 10, 0);
        check("empty array", new String[] {}, 5, 5, 0);
        check("zero budget for zeros", new String[] {"0", "1", "0", "1"}, 0, 2, 2);
    }

    private static void check(String name, String[] strs, int m, int n, int expected) {
        int actual = findMaxForm(strs, m, n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
