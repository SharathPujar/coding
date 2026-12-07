package com.example.coding.datastructures.stacks.monotonicdeque.exercises.optional;

/**
 * Problem: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit (LeetCode 1438)
 *
 * <p>Given an array of integers {@code nums} and a non-negative integer {@code limit}, return the
 * length of the longest non-empty contiguous subarray such that the absolute difference between any
 * two elements in this subarray is less than or equal to {@code limit}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code 1 <= nums[i] <= 10^9}</li>
 *   <li>{@code 0 <= limit <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [8, 2, 4, 7], limit = 4
 * Output: 2
 * Explanation: Longest valid windows are [2, 4] (4 - 2 = 2 <= 4) and [4, 7] (7 - 4 = 3 <= 4).
 *              Wider windows [8, 2] (diff 6) and [2, 4, 7] (diff 5) exceed limit 4.
 *
 * Input:  nums = [10, 1, 2, 4, 7, 2], limit = 5
 * Output: 4
 * Explanation: Subarray [2, 4, 7, 2] (indices 2..5) has max 7 and min 2, so 7 - 2 = 5 <= 5
 *              and length 4. Extending left to include 1 gives diff 7 - 1 = 6 > 5.
 * </pre>
 *
 * <p>Technique: Monotonic Deque — "Sliding Window Maximum" section of {@code MonotonicDeque.md}
 * (maintaining both a decreasing deque for window max and an increasing deque for window min).
 */
public class LongestSubarrayWithAbsDiffLimit {

    public static int longestSubarray(int[] nums, int limit) {
        // TODO: Implement using two monotonic deques (max deque and min deque) over a sliding window.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Example 1", new int[]{8, 2, 4, 7}, 4, 2);
        runTest("Example 2", new int[]{10, 1, 2, 4, 7, 2}, 5, 4);
        runTest("Zero limit", new int[]{4, 2, 2, 2, 4, 4, 2, 2}, 0, 3);
        runTest("Single element", new int[]{5}, 0, 1);
        runTest("Longer valid window", new int[]{1, 5, 6, 7, 8, 10, 6, 5, 6}, 4, 5);
        runTest("No two elements within limit", new int[]{1, 10}, 3, 1);
    }

    private static void runTest(String name, int[] nums, int limit, int expected) {
        int actual = longestSubarray(nums, limit);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + expected
                + " | actual=" + actual);
    }
}
