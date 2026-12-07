package com.example.coding.datastructures.stacks.monotonicdeque.exercises.optional;

/**
 * Problem: Shortest Subarray with Sum at Least K (LeetCode 862)
 *
 * <p>Given an integer array {@code nums} (which may contain negative numbers) and an integer
 * {@code k}, return the length of the shortest non-empty contiguous subarray of {@code nums} with
 * a sum of at least {@code k}. If there is no such subarray, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code -10^5 <= nums[i] <= 10^5}</li>
 *   <li>{@code 1 <= k <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [2, -1, 2], k = 3
 * Output: 3
 * Explanation: Prefix sums are [0, 2, 1, 3]. No length-1 or length-2 subarray reaches 3
 *              (max is 2), while the full array [2, -1, 2] (indices 0..2) sums to 3 - 0 = 3.
 *
 * Input:  nums = [1, 2], k = 4
 * Output: -1
 * Explanation: Subarray sums are [1] = 1, [2] = 2, and [1, 2] = 3. Even the entire array
 *              sums to 3 < 4, so no valid subarray exists.
 * </pre>
 *
 * <p>Technique: Monotonic Deque with Prefix Sum — "with Prefix Sum" section of
 * {@code MonotonicDeque.md} (maintaining an increasing deque of prefix sum indices).
 */
public class ShortestSubarrayWithSumAtLeastK {

    public static int shortestSubarray(int[] nums, int k) {
        // TODO: Implement using prefix sums and a monotonic increasing deque of indices.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Single matching element", new int[]{1}, 1, 1);
        runTest("Impossible sum", new int[]{1, 2}, 4, -1);
        runTest("Bridge across negative", new int[]{2, -1, 2}, 3, 3);
        runTest("Mixed values exact match", new int[]{84, -37, 32, 40, 95}, 167, 3);
        runTest("Negatives around valid subarray", new int[]{-28, 81, -20, 28, -29}, 89, 3);
        runTest("All negative numbers", new int[]{-1, -2, -3}, 1, -1);
    }

    private static void runTest(String name, int[] nums, int k, int expected) {
        int actual = shortestSubarray(nums, k);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + expected
                + " | actual=" + actual);
    }
}
