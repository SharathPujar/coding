package com.example.coding.problemsolving.dynamicprogramming.categories.other.memoization.exercises.optional;

/**
 * Minimum Number of Days to Eat N Oranges
 *
 * <p>There are {@code n} oranges in the kitchen and you decide to eat some of these oranges every
 * day as follows:
 * <ul>
 *   <li>Eat one orange.</li>
 *   <li>If the number of remaining oranges {@code n} is divisible by 2, then you can eat
 *       {@code n / 2} oranges.</li>
 *   <li>If the number of remaining oranges {@code n} is divisible by 3, then you can eat
 *       {@code 2 * (n / 3)} oranges.</li>
 * </ul>
 * You can only choose one of the actions per day. Given the integer {@code n}, return the minimum
 * number of days to eat {@code n} oranges.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 2 * 10^9} (also handle {@code n == 0} gracefully)</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 10
 * Output: 4
 * Explanation: Day 1: eat 1 orange (9 left); Day 2: eat 2*(9/3)=6 (3 left);
 *              Day 3: eat 2*(3/3)=2 (1 left); Day 4: eat 1 (0 left).
 *
 * Input: n = 6
 * Output: 3
 * Explanation: Day 1: eat 2*(6/3)=4 oranges (2 left); Day 2: eat 2/2=1 (1 left);
 *              Day 3: eat 1 (0 left).
 * </pre>
 *
 * <p>Technique: Sparse-state Top-down Memoization using a Map (branching on {@code n / 2} and
 * {@code n / 3} with modulo remainder days; practises {@code Memoization.md} section:
 * {@code ### Hard}).
 */
public class MinimumNumberOfDaysToEatNOranges {

    /**
     * Returns the minimum number of days required to eat {@code n} oranges.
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
