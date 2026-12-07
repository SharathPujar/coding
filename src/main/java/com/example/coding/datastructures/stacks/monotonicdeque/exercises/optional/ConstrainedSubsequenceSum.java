package com.example.coding.datastructures.stacks.monotonicdeque.exercises.optional;

/**
 * Problem: Constrained Subsequence Sum (LeetCode 1425)
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the maximum sum of a
 * non-empty subsequence of {@code nums} such that for every two consecutive integers in the
 * subsequence, {@code nums[i]} and {@code nums[j]} where {@code i < j}, the condition
 * {@code j - i <= k} holds.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [10, 2, -10, 5, 20], k = 2
 * Output: 37
 * Explanation: Pick indices [0, 1, 3, 4] ([10, 2, 5, 20]), skipping -10 at index 2 since
 *              3 - 1 = 2 <= k. Consecutive index gaps are 1, 2, 1 (all <= 2), giving
 *              dp = [10, 12, 2, 17, 37] and sum 10 + 2 + 5 + 20 = 37.
 *
 * Input:  nums = [-1, -2, -3], k = 1
 * Output: -1
 * Explanation: The subsequence must be non-empty and every element is negative, so adding
 *              any other element lowers the sum. Picking only index 0 ([-1]) gives -1.
 * </pre>
 *
 * <p>Technique: Monotonic Deque with Dynamic Programming — "with Dynamic Programming" section of
 * {@code MonotonicDeque.md} (maintaining a decreasing deque of {@code dp} indices in the last
 * {@code k} positions).
 */
public class ConstrainedSubsequenceSum {

    public static int constrainedSubsetSum(int[] nums, int k) {
        // TODO: Implement using DP optimized with a monotonic decreasing deque.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Example 1", new int[]{10, 2, -10, 5, 20}, 2, 37);
        runTest("All negative numbers", new int[]{-1, -2, -3}, 1, -1);
        runTest("Skip large negative bridge", new int[]{10, -2, -10, -5, 20}, 2, 23);
        runTest("Single element", new int[]{5}, 1, 5);
        runTest("Negative array pick largest", new int[]{-5, -1, -3}, 2, -1);
        runTest("Larger k jump", new int[]{4, -1, 3, -5, 6}, 3, 13);
    }

    private static void runTest(String name, int[] nums, int k, int expected) {
        int actual = constrainedSubsetSum(nums, k);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + expected
                + " | actual=" + actual);
    }
}
