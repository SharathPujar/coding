package com.example.coding.datastructures.stacks.monotonicdeque.exercises.optional;

/**
 * Problem: Maximum Sum Circular Subarray (LeetCode 918)
 *
 * <p>Given a circular integer array {@code nums} of length {@code n}, return the maximum possible
 * sum of a non-empty subarray of {@code nums}. A circular array means the end of the array connects
 * to the beginning of the array, and a subarray may only include each element at most once (at most
 * {@code n} elements total).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 3 * 10^4}</li>
 *   <li>{@code -3 * 10^4 <= nums[i] <= 3 * 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [5, -3, 5]
 * Output: 10
 * Explanation: Non-wrapping subarrays reach at most 7 ([5, -3, 5]), while wrapping from
 *              index 2 to index 0 yields [5, 5] with sum 5 + 5 = 10 (equivalently,
 *              total sum 7 minus minimum subarray [-3]).
 *
 * Input:  nums = [-3, -2, -3]
 * Output: -2
 * Explanation: Because the subarray must be non-empty and all values are negative, adding
 *              any other element reduces the sum. Taking just index 1 ([-2]) gives -2.
 * </pre>
 *
 * <p>Technique: Monotonic Deque with Prefix Sum — "with Prefix Sum" section of
 * {@code MonotonicDeque.md} (computing prefix sums over the doubled array and maintaining a
 * monotonic increasing deque of prefix sum indices within distance {@code n}).
 */
public class MaximumSumCircularSubarray {

    public static int maxSubarraySumCircular(int[] nums) {
        // TODO: Implement using prefix sums over a doubled array and a bounded monotonic deque.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Non-wrapping best", new int[]{1, -2, 3, -2}, 3);
        runTest("Wrapping best", new int[]{5, -3, 5}, 10);
        runTest("All negative numbers", new int[]{-3, -2, -3}, -2);
        runTest("Wrap across boundary", new int[]{3, -1, 2, -1}, 4);
        runTest("Tie between normal and wrap", new int[]{3, -2, 2, -3}, 3);
        runTest("Single element", new int[]{7}, 7);
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = maxSubarraySumCircular(nums);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + expected
                + " | actual=" + actual);
    }
}
