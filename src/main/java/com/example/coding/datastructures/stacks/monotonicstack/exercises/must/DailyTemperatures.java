package com.example.coding.datastructures.stacks.monotonicstack.exercises.must;

import java.util.Arrays;

/**
 * Daily Temperatures
 *
 * <p>Given an array of integers {@code temperatures} representing the daily temperatures,
 * return an array {@code answer} such that {@code answer[i]} is the number of days you have to
 * wait after the {@code i}-th day to get a warmer temperature. If there is no future day for which
 * this is possible, keep {@code answer[i] == 0} instead.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= temperatures.length <= 10^5}</li>
 *   <li>{@code 30 <= temperatures[i] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 * Output: [1, 1, 4, 2, 1, 1, 0, 0]
 * Explanation: Next warmer days by index: 0(73)->1(74) = 1, 1(74)->2(75) = 1,
 *              2(75)->6(76) = 4, 3(71)->5(72) = 2, 4(69)->5(72) = 1, 5(72)->6(76) = 1;
 *              indices 6(76) and 7(73) have no warmer future day, so 0.
 *
 * Input: temperatures = [30, 40, 50, 60]
 * Output: [1, 1, 1, 0]
 * Explanation: Each day at indices 0, 1, 2 is immediately followed by a warmer day (wait 1);
 *              index 3 (60) has no future day, so 0.
 * </pre>
 *
 * <p>Technique: Monotonic Decreasing Stack — finding the Next Greater Element
 * (see MonotonicStack.md section: "Patterns > Next/Previous Greater/Smaller element").
 */
public class DailyTemperatures {

    /**
     * Returns the number of days to wait for a warmer temperature for each day.
     *
     * @param temperatures daily temperature readings
     * @return array of waiting days per index
     */
    public static int[] dailyTemperatures(int[] temperatures) {
        // TODO: Implement using a monotonic decreasing stack storing indices.
        return new int[0];
    }

    private static void check(String name, int[] actual, int[] expected) {
        boolean pass = Arrays.equals(actual, expected);
        System.out.printf("%s: %s (expected=%s, actual=%s)%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("standard example",
                dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}),
                new int[]{1, 1, 4, 2, 1, 1, 0, 0});
        check("strictly increasing",
                dailyTemperatures(new int[]{30, 40, 50, 60}),
                new int[]{1, 1, 1, 0});
        check("strictly decreasing",
                dailyTemperatures(new int[]{90, 80, 70, 60}),
                new int[]{0, 0, 0, 0});
        check("all equal",
                dailyTemperatures(new int[]{55, 55, 55}),
                new int[]{0, 0, 0});
        check("single element",
                dailyTemperatures(new int[]{42}),
                new int[]{0});
        check("empty array",
                dailyTemperatures(new int[]{}),
                new int[]{});
    }
}
