package com.example.coding.datastructures.stacks.monotonicdeque.exercises.must;

import java.util.Arrays;

/**
 * Problem: Sliding Window Maximum (LeetCode 239)
 *
 * Given an integer array nums and an integer window size k, a sliding window of
 * size k moves from the very left of the array to the very right, advancing one position at
 * a time. Return an array containing the maximum element in each window. If nums is null or
 * empty (or k <= 0), return an empty array.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 * - 1 <= k <= nums.length
 *
 * Examples:
 * Input:  nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [3, 3, 5, 5, 6, 7]
 * Explanation: The 6 windows of size 3 have maxima: [1, 3, -1] -> 3, [3, -1, -3] -> 3,
 * [-1, -3, 5] -> 5, [-3, 5, 3] -> 5, [5, 3, 6] -> 6, and [3, 6, 7] -> 7.
 *
 * Input:  nums = [1], k = 1
 * Output: [1]
 * Explanation: With window size k = 1 on a 1-element array, the sole window [1] has
 * maximum 1.
 *
 * Technique: Monotonic Deque — "Sliding Window Maximum" section of MonotonicDeque.md
 * (maintaining a decreasing deque of indices within the current window of size k).
 */
public class P01_SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        // TODO: Implement using a monotonic decreasing deque of indices.
        return new int[0];
    }

    public static void main(String[] args) {
        runTest("Example 1", new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3, new int[]{3, 3, 5, 5, 6, 7});
        runTest("Single element", new int[]{1}, 1, new int[]{1});
        runTest("Strictly decreasing", new int[]{9, 7, 5, 3, 1}, 2, new int[]{9, 7, 5, 3});
        runTest("Window equals array length", new int[]{1, 2, 3, 4, 5}, 5, new int[]{5});
        runTest("Duplicates and negatives", new int[]{-7, -8, 7, 5, 7, 1, 6, 0}, 4, new int[]{7, 7, 7, 7, 7});
        runTest("All equal", new int[]{4, 4, 4, 4}, 2, new int[]{4, 4, 4});
    }

    private static void runTest(String name, int[] nums, int k, int[] expected) {
        int[] actual = maxSlidingWindow(nums, k);
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + Arrays.toString(expected)
                + " | actual=" + Arrays.toString(actual));
    }
}
