package com.example.coding.datastructures.arrays.slidingwindow.exercises.optional;

import java.util.Arrays;

/**
 * Practice Problem: Maximum Average Subarray I
 *
 * <p>Given an integer array {@code nums} consisting of {@code n} elements and an integer {@code k},
 * find a contiguous subarray whose length is equal to {@code k} that has the maximum average value
 * and return this value.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 12, -5, -6, 50, 3], k = 4
 * Output: 12.75
 * Explanation: Length-4 window sums are 2 (indices 0..3), 51 (indices 1..4), and 42
 * (indices 2..5); the max average is 51 / 4 = 12.75 from [12, -5, -6, 50].
 *
 * Input: nums = [5], k = 1
 * Output: 5.0
 * Explanation: Only one length-1 window exists ([5] at index 0), giving average 5 / 1 = 5.0.
 * </pre>
 *
 * <p>Technique: Fixed Size Sliding Window
 * (see {@code SlidingWindow.md} -> Patterns -> Fixed Size Sliding Window).
 */
public class MaximumAverageSubarray {

    /**
     * Finds the maximum average among all contiguous subarrays of length {@code k}.
     *
     * @param nums the input integer array
     * @param k    the fixed window size
     * @return the maximum subarray average
     */
    public static double findMaxAverage(int[] nums, int k) {
        // TODO: Implement using a fixed-size sliding window of length k.
        return 0.0;
    }

    public static void main(String[] args) {
        runTest("Standard mixed positive/negative", new int[] {1, 12, -5, -6, 50, 3}, 4, 12.75);
        runTest("Single element", new int[] {5}, 1, 5.0);
        runTest("All negative numbers", new int[] {-1, -2, -3, -4}, 2, -1.5);
        runTest("Window equals array length", new int[] {4, 2, 1, 3, 3}, 5, 2.6);
        runTest("Window size one", new int[] {0, 4, 0, 3, 2}, 1, 4.0);
    }

    private static void runTest(String name, int[] nums, int k, double expected) {
        double actual = findMaxAverage(nums, k);
        boolean passed = Math.abs(actual - expected) < 1e-9;
        System.out.printf("[%s] %s | input=%s, k=%d | expected=%.5f, actual=%.5f%n",
                passed ? "PASS" : "FAIL", name, Arrays.toString(nums), k, expected, actual);
    }
}
