package com.example.coding.datastructures.queue.priorityqueue.exercises.optional;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Sliding Window Median.
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, there is a sliding window of
 * size {@code k} moving from the very left of the array to the very right. Return an array of the
 * median of each window as it moves one position to the right.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= k &lt;= nums.length &lt;= 10^5</li>
 *   <li>-2^31 &lt;= nums[i] &lt;= 2^31 - 1</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [1.0, -1.0, -1.0, 3.0, 5.0, 6.0]
 * Explanation: Sorted 3-element windows and medians: [-1, 1, 3]->1.0, [-3, -1, 3]->-1.0,
 * [-3, -1, 5]->-1.0, [-3, 3, 5]->3.0, [3, 5, 6]->5.0, [3, 6, 7]->6.0.
 *
 * Input: nums = [1, 2, 3, 4, 2, 3, 1, 4, 2], k = 4
 * Output: [2.5, 2.5, 3.0, 2.5, 2.5, 2.5]
 * Explanation: Each 4-element window's median averages its two middle sorted values:
 * [1,2,3,4]->2.5, [2,2,3,4]->2.5, [2,3,3,4]->3.0, and the last three sort to [1,2,3,4]->2.5.
 * </pre>
 *
 * <p>Technique: Two Heaps (PriorityQueue.md &rarr; Patterns &rarr; Two Heaps) using a max-heap for
 * the smaller half and a min-heap for the larger half.
 */
public class SlidingWindowMedian {

    public static double[] medianSlidingWindow(int[] nums, int k) {
        // TODO: Maintain balanced max-heap (left half) and min-heap (right half) across the window.
        return new double[0];
    }

    private static boolean doubleArraysEqual(double[] a, double[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (Math.abs(a[i] - b[i]) > 1e-6) {
                return false;
            }
        }
        return true;
    }

    private static void verify(String name, int[] nums, int k, double[] expected) {
        double[] actual = medianSlidingWindow(Arrays.copyOf(nums, nums.length), k);
        String status = doubleArraysEqual(actual, expected) ? "PASS" : "FAIL";
        System.out.printf(
                "[%s] %s | expected=%s, actual=%s%n",
                status, name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        verify(
                "odd window size",
                new int[]{1, 3, -1, -3, 5, 3, 6, 7},
                3,
                new double[]{1.0, -1.0, -1.0, 3.0, 5.0, 6.0});
        verify(
                "even window size",
                new int[]{1, 2, 3, 4, 2, 3, 1, 4, 2},
                4,
                new double[]{2.5, 2.5, 3.0, 2.5, 2.5, 2.5});
        verify("k equals 1", new int[]{5, -2, 7}, 1, new double[]{5.0, -2.0, 7.0});
        verify("k equals array length", new int[]{10, 20}, 2, new double[]{15.0});
        verify(
                "integer max overflow guard",
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE},
                2,
                new double[]{(double) Integer.MAX_VALUE});
    }
}
