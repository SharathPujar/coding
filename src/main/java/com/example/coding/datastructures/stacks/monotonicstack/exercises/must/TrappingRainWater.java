package com.example.coding.datastructures.stacks.monotonicstack.exercises.must;

/**
 * Trapping Rain Water
 *
 * <p>Given {@code n} non-negative integers representing an elevation map where the width of each
 * bar is {@code 1}, compute how much water it can trap after raining.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= height.length <= 2 * 10^4}</li>
 *   <li>{@code 0 <= height[i] <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * Output: 6
 * Explanation: Water collects at indices 2 (+1), 4 (+1), 5 (+2), 6 (+1), and 9 (+1)
 *              (total 1 + 1 + 2 + 1 + 1 = 6 units bounded by taller walls on both sides).
 *
 * Input: height = [4, 2, 0, 3, 2, 5]
 * Output: 9
 * Explanation: Bounded by heights 4 (index 0) and 5 (index 5), water fills to level 4
 *              across indices 1..4: (4-2) + (4-0) + (4-3) + (4-2) = 2 + 4 + 1 + 2 = 9.
 * </pre>
 *
 * <p>Technique: Monotonic Decreasing Stack — track valley boundaries and accumulate trapped water
 * horizontally whenever a taller right-wall bar closes a lower basin
 * (see MonotonicStack.md section: "Patterns > with Dynamic Programming").
 */
public class TrappingRainWater {

    /**
     * Computes total units of rainwater trapped between the elevation bars.
     *
     * @param height non-negative bar heights
     * @return total trapped water
     */
    public static int trap(int[] height) {
        // TODO: Implement using a monotonic decreasing stack storing bar indices.
        return 0;
    }

    private static void check(String name, int actual, int expected) {
        boolean pass = actual == expected;
        System.out.printf("%s: %s (expected=%d, actual=%d)%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("example 1", trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6);
        check("example 2", trap(new int[]{4, 2, 0, 3, 2, 5}), 9);
        check("strictly increasing", trap(new int[]{1, 2, 3, 4, 5}), 0);
        check("strictly decreasing", trap(new int[]{5, 4, 3, 2, 1}), 0);
        check("single valley", trap(new int[]{3, 0, 3}), 3);
        check("single bar", trap(new int[]{4}), 0);
        check("empty elevation map", trap(new int[]{}), 0);
    }
}
