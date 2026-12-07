package com.example.coding.datastructures.arrays.twopointers.exercises.must;

import java.util.Arrays;

/**
 * Sort Colors (Dutch National Flag Problem).
 *
 * <p>Given an array {@code nums} with {@code n} objects colored red, white, or blue, sort them
 * in-place so that objects of the same color are adjacent, with the colors in the order red,
 * white, and blue. We use the integers {@code 0}, {@code 1}, and {@code 2} to represent red,
 * white, and blue, respectively. Solve this in one pass using constant extra space.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 300}</li>
 *   <li>{@code nums[i]} is {@code 0}, {@code 1}, or {@code 2}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       nums = [2, 0, 2, 1, 1, 0]
 * Output:      [0, 0, 1, 1, 2, 2]
 * Explanation: Partitioning groups the two 0s (indices 1, 5) at the front, the two 1s
 *              (indices 3, 4) in the middle, and the two 2s (indices 0, 2) at the end.
 *
 * Input:       nums = [2, 0, 1]
 * Output:      [0, 1, 2]
 * Explanation: Swapping 2 (idx 0) with 0 (idx 1) gives [0, 2, 1], then swapping 2 (idx 1)
 *              with 1 (idx 2) yields [0, 1, 2].
 * </pre>
 *
 * <p>Technique practised: Split &amp; Merge of an array/Divide and Conquer — Partitioning an Array
 * (Dutch National Flag Problem) (see {@code TwoPointers.md}).
 */
public class SortColors {

    /**
     * Sorts an array containing only {@code 0}, {@code 1}, and {@code 2} in-place in a single pass.
     *
     * @param nums the array of color codes to sort in-place
     */
    public static void sortColors(int[] nums) {
        // TODO: Maintain low, mid, and high pointers to partition 0s, 1s, and 2s in a single pass.
    }

    private static void runTest(String name, int[] input, int[] expected) {
        int[] actual = Arrays.copyOf(input, input.length);
        sortColors(actual);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Mixed colors", new int[]{2, 0, 2, 1, 1, 0}, new int[]{0, 0, 1, 1, 2, 2});
        runTest("Three distinct colors", new int[]{2, 0, 1}, new int[]{0, 1, 2});
        runTest("Single element", new int[]{0}, new int[]{0});
        runTest("All identical elements", new int[]{1, 1, 1}, new int[]{1, 1, 1});
        runTest("Empty array", new int[]{}, new int[]{});
        runTest("Reverse sorted", new int[]{2, 2, 1, 1, 0, 0}, new int[]{0, 0, 1, 1, 2, 2});
    }
}
