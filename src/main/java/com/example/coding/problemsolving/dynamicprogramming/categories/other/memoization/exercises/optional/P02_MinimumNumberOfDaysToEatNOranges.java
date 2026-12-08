package com.example.coding.problemsolving.dynamicprogramming.categories.other.memoization.exercises.optional;

/**
 * Minimum Number of Days to Eat N Oranges
 *
 * There are n oranges in the kitchen and you decide to eat some of these oranges every
 * day as follows:
 * - Eat one orange.
 * - If the number of remaining oranges n is divisible by 2, then you can eat
 * n / 2 oranges.
 * - If the number of remaining oranges n is divisible by 3, then you can eat
 * 2 * (n / 3) oranges.
 * You can only choose one of the actions per day. Given the integer n, return the minimum
 * number of days to eat n oranges.
 *
 * Constraints:
 * - 1 <= n <= 2 * 10^9 (also handle n == 0 gracefully)
 *
 * Examples:
 * Input: n = 10
 * Output: 4
 * Explanation: Day 1: eat 1 orange (9 left); Day 2: eat 2*(9/3)=6 (3 left);
 * Day 3: eat 2*(3/3)=2 (1 left); Day 4: eat 1 (0 left).
 *
 * Input: n = 6
 * Output: 3
 * Explanation: Day 1: eat 2*(6/3)=4 oranges (2 left); Day 2: eat 2/2=1 (1 left);
 * Day 3: eat 1 (0 left).
 *
 * Technique: Sparse-state Top-down Memoization using a Map (branching on n / 2 and
 * n / 3 with modulo remainder days; practises Memoization.md section:
 * ### Hard).
 */
public class P02_MinimumNumberOfDaysToEatNOranges {

    /**
     * Returns the minimum number of days required to eat n oranges.
     *
     * @param n the initial number of oranges
     * @return the minimum number of days
     */
    public static int minDays(int n) {
        // TODO: Implement using top-down memoization (Map<Integer, Integer>) to avoid O(n) states.
        return 0;
    }

    private static void runTest(String name, int n, int expected) {
        int actual = minDays(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Edge case: n = 0", 0, 0);
        runTest("Edge case: n = 1", 1, 1);
        runTest("Small: n = 2", 2, 2);
        runTest("Small: n = 3", 3, 2);
        runTest("Example 2: n = 6", 6, 3);
        runTest("Example 1: n = 10", 10, 4);
        runTest("Medium: n = 56", 56, 6);
        runTest("Medium: n = 100", 100, 8);
        runTest("Large constraint: n = 1_000_000_000", 1_000_000_000, 31);
    }
}
