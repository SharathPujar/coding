package com.example.coding.datastructures.arrays.twopointers.exercises.optional;

import java.util.Arrays;

/**
 * Merge Sorted Array.
 *
 * <p>You are given two integer arrays {@code nums1} and {@code nums2}, sorted in non-decreasing
 * order, and two integers {@code m} and {@code n}, representing the number of initialized elements
 * in {@code nums1} and {@code nums2} respectively. Merge {@code nums1} and {@code nums2} into a
 * single array sorted in non-decreasing order, stored in-place inside {@code nums1} (which has
 * length {@code m + n}, with trailing zeroes reserved for {@code nums2}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code nums1.length == m + n}</li>
 *   <li>{@code nums2.length == n}</li>
 *   <li>{@code 0 <= m, n <= 200}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       nums1 = [1, 2, 3, 0, 0, 0], m = 3, nums2 = [2, 5, 6], n = 3
 * Output:      [1, 2, 2, 3, 5, 6]
 * Explanation: Merging [1, 2, 3] and [2, 5, 6] from the back fills placeholders from index 5 down
 *              (6, 5, 3, 2, 2, 1), producing [1, 2, 2, 3, 5, 6] in-place in nums1.
 *
 * Input:       nums1 = [0], m = 0, nums2 = [1], n = 1
 * Output:      [1]
 * Explanation: Because m = 0, nums1 has no initialized elements (only one placeholder 0),
 *              so the single element 1 from nums2 is placed at index 0.
 * </pre>
 *
 * <p>Technique practised: Two Arrays — Merge Two Sorted Arrays
 * (see {@code TwoPointers.md}).
 */
public class MergeSortedArray {

    /**
     * Merges {@code nums2} into {@code nums1} in-place in non-decreasing order.
     *
     * @param nums1 first sorted array of length {@code m + n}
     * @param m     number of initialized elements in {@code nums1}
     * @param nums2 second sorted array of length {@code n}
     * @param n     number of elements in {@code nums2}
     */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // TODO: Use two pointers starting from the back of nums1 and nums2 to fill nums1 from the end.
    }

    private static void runTest(String name, int[] nums1, int m, int[] nums2, int n, int[] expected) {
        int[] actual = Arrays.copyOf(nums1, nums1.length);
        merge(actual, m, Arrays.copyOf(nums2, nums2.length), n);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Interleaved merge",
                new int[]{1, 2, 3, 0, 0, 0}, 3,
                new int[]{2, 5, 6}, 3,
                new int[]{1, 2, 2, 3, 5, 6});
        runTest("Second array empty",
                new int[]{1}, 1,
                new int[]{}, 0,
                new int[]{1});
        runTest("First array empty",
                new int[]{0}, 0,
                new int[]{1}, 1,
                new int[]{1});
        runTest("All nums2 smaller than nums1",
                new int[]{4, 5, 6, 0, 0, 0}, 3,
                new int[]{1, 2, 3}, 3,
                new int[]{1, 2, 3, 4, 5, 6});
        runTest("Negative numbers",
                new int[]{-3, 0, 2, 0, 0}, 3,
                new int[]{-5, 4}, 2,
                new int[]{-5, -3, 0, 2, 4});
    }
}
