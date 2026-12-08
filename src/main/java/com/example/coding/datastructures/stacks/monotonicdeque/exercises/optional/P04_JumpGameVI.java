package com.example.coding.datastructures.stacks.monotonicdeque.exercises.optional;

/**
 * Problem: Jump Game VI (LeetCode 1696)
 *
 * You are given a 0-indexed integer array nums and an integer k. You start at
 * index 0. In one move, you can jump at most k steps forward without going outside
 * the array: from index i, you can jump to any index j in the range
 * [i + 1, min(n - 1, i + k)]. Return the maximum score (sum of visited nums
 * elements) you can obtain upon reaching index n - 1.
 *
 * Constraints:
 * - 1 <= nums.length, k <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * Input:  nums = [1, -1, -2, 4, -7, 3], k = 2
 * Output: 7
 * Explanation: Jump 0 -> 1 -> 3 -> 5 (steps +1, +2, +2, all <= 2), giving running scores
 * dp = [1, 0, -1, 4, -3, 7] and total 1 + (-1) + 4 + 3 = 7
 * (beating 0 -> 2 -> 3 -> 5 which totals 6).
 *
 * Input:  nums = [10, -5, -2, 4, 0, 3], k = 3
 * Output: 17
 * Explanation: Jump +3 from index 0 to index 3 (skipping -5 and -2, score 10 + 4 = 14),
 * then +2 to index 5 (14 + 3 = 17); path 0 -> 3 -> 4 -> 5 also totals 17.
 *
 * Technique: Monotonic Deque with Dynamic Programming — "with Dynamic Programming" section of
 * MonotonicDeque.md (using a monotonic decreasing deque to query the maximum dp[j]
 * in [i - k, i - 1] in O(1) amortized time).
 */
public class P04_JumpGameVI {

    public static int maxResult(int[] nums, int k) {
        // TODO: Implement using DP optimized with a monotonic decreasing deque.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Example 1", new int[]{1, -1, -2, 4, -7, 3}, 2, 7);
        runTest("Example 2", new int[]{10, -5, -2, 4, 0, 3}, 3, 17);
        runTest("Zero final score", new int[]{1, -5, -20, 4, -1, 3, -6, -3}, 2, 0);
        runTest("Single element", new int[]{5}, 1, 5);
        runTest("All negative numbers", new int[]{-1, -2, -3, -4}, 2, -7);
        runTest("Jump covers whole array", new int[]{2, -3, -4, 5}, 5, 7);
    }

    private static void runTest(String name, int[] nums, int k, int expected) {
        int actual = maxResult(nums, k);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " | " + name
                + " | expected=" + expected
                + " | actual=" + actual);
    }
}
