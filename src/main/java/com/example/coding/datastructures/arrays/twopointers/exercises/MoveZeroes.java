package com.example.coding.datastructures.arrays.twopointers.exercises;

import java.util.Arrays;

/**
 * Move Zeroes.
 *
 * <p>Given an integer array {@code nums}, move all {@code 0}s to the end of it while
 * maintaining the relative order of the non-zero elements.
 * Note that you must do this in-place without making a copy of the array.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 10^4}</li>
 *   <li>{@code -2^31 <= nums[i] <= 2^31 - 1}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [0, 1, 0, 3, 12] -> Output: [1, 3, 12, 0, 0]
 * Input:  nums = [0]              -> Output: [0]
 * </pre>
 *
 * <p>Technique practised: Slow &amp; Fast Pointers — In-place array compaction
 * (see {@code TwoPointers.md}, Slow &amp; Fast Pointers / Removing Duplicates from a Sorted Array).
 */
public class MoveZeroes {

    /**
     * Moves all zeroes in {@code nums} to the end in-place while preserving non-zero relative order.
     *
     * @param nums the array to modify in-place
     */
    public static void moveZeroes(int[] nums) {
        // TODO: Use a slow write pointer and a fast read pointer to compact non-zero elements in-place.
    }

    private static void runTest(String name, int[] input, int[] expected) {
        int[] actual = Arrays.copyOf(input, input.length);
        moveZeroes(actual);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Mixed zeroes and non-zeroes", new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0});
        runTest("Single zero", new int[]{0}, new int[]{0});
        runTest("Single non-zero", new int[]{1}, new int[]{1});
        runTest("All zeroes", new int[]{0, 0, 0}, new int[]{0, 0, 0});
        runTest("No zeroes", new int[]{1, 2, 3}, new int[]{1, 2, 3});
        runTest("Empty array", new int[]{}, new int[]{});
    }
}
