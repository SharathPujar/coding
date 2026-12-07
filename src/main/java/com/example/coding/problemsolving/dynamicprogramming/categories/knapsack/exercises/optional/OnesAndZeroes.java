package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Ones and Zeroes
 *
 * <p>Given an array of binary strings {@code strs} and two integers {@code m} and {@code n},
 * return the size of the largest subset of {@code strs} such that there are at most {@code m}
 * {@code '0'}s and {@code n} {@code '1'}s in the subset. Each string may be used at most once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= strs.length <= 600}</li>
 *   <li>{@code 1 <= strs[i].length <= 100}</li>
 *   <li>{@code 0 <= m, n <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: strs = ["10", "0001", "111001", "1", "0"], m = 5, n = 3
 * Output: 4
 * Explanation: Subset {"10", "0001", "1", "0"} has size 4 using 5 zeros and 3 ones; "111001" needs 4 ones (> n = 3).
 *
 * Input: strs = ["10", "0", "1"], m = 1, n = 1
 * Output: 2
 * Explanation: Choosing {"0", "1"} gives 2 strings using 1 zero and 1 one, whereas taking "10" alone leaves no budget for others.
 * </pre>
 *
 * <p>Technique: 0/1 Knapsack with 2D capacity constraints (see {@code Knapsack.md} section
 * "0/1 Knapsack").
 */
public class OnesAndZeroes {

    public static int findMaxForm(String[] strs, int m, int n) {
        // TODO: implement using 2D 0/1 knapsack DP (descending m and n loops)
        return 0;
    }

    public static void main(String[] args) {
        runTest(
                "LeetCode example 1",
                new String[]{"10", "0001", "111001", "1", "0"},
                5,
                3,
                4);
        runTest("LeetCode example 2", new String[]{"10", "0", "1"}, 1, 1, 2);
        runTest("Insufficient zeros", new String[]{"00", "000"}, 1, 5, 0);
        runTest("Empty array", new String[]{}, 3, 3, 0);
        runTest("Zero m budget", new String[]{"0", "1", "01"}, 0, 1, 1);
    }

    private static void runTest(String name, String[] strs, int m, int n, int expected) {
        int actual = findMaxForm(strs, m, n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | strs=%s, m=%d, n=%d | expected=%d, actual=%d%n",
                status, name, Arrays.toString(strs), m, n, expected, actual);
    }
}
