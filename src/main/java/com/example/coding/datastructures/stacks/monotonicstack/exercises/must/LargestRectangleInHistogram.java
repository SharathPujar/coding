package com.example.coding.datastructures.stacks.monotonicstack.exercises.must;

/**
 * Largest Rectangle in Histogram
 *
 * <p>Given an array of integers {@code heights} representing the histogram's bar heights where
 * the width of each bar is {@code 1}, return the area of the largest rectangle in the histogram.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= heights.length <= 10^5}</li>
 *   <li>{@code 0 <= heights[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: heights = [2, 1, 5, 6, 2, 3]
 * Output: 10
 * Explanation: Bars at indices 2 and 3 (heights 5 and 6) form the largest rectangle
 *              with height min(5, 6) = 5 and width 2 (indices 2..3), giving area 5 * 2 = 10.
 *
 * Input: heights = [2, 4]
 * Output: 4
 * Explanation: Either bar 0 spanning [0..1] (height 2 * width 2 = 4) or bar 1 alone
 *              at [1..1] (height 4 * width 1 = 4) yields the maximum area of 4.
 * </pre>
 *
 * <p>Technique: Monotonic Increasing Stack — finding Previous and Next Smaller Elements
 * to determine maximal width boundaries for each bar
 * (see MonotonicStack.md section: "Patterns > Next/Previous Greater/Smaller element").
 */
public class LargestRectangleInHistogram {

    /**
     * Computes the maximum rectangular area formed in the histogram.
     *
     * @param heights bar heights
     * @return largest rectangle area
     */
    public static int largestRectangleArea(int[] heights) {
        // TODO: Implement using a monotonic increasing stack storing indices.
        return 0;
    }

    private static void check(String name, int actual, int expected) {
        boolean pass = actual == expected;
        System.out.printf("%s: %s (expected=%d, actual=%d)%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("standard example", largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}), 10);
        check("two bars", largestRectangleArea(new int[]{2, 4}), 4);
        check("uniform heights", largestRectangleArea(new int[]{1, 1, 1, 1}), 4);
        check("valley peak mix", largestRectangleArea(new int[]{6, 2, 5, 4, 5, 1, 6}), 12);
        check("all zeros", largestRectangleArea(new int[]{0, 0, 0}), 0);
        check("single bar", largestRectangleArea(new int[]{5}), 5);
        check("empty histogram", largestRectangleArea(new int[]{}), 0);
    }
}
