package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Jump Game VI
 *
 * You are given a 0-indexed integer array nums and an integer k. Starting at
 * index 0, in one move you may jump forward to any index j in the range
 * [i + 1, min(nums.length - 1, i + k)]. Your score is the sum of nums[idx] for
 * every index idx you visit, including 0 and nums.length - 1. Return the
 * maximum possible score to reach index nums.length - 1.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - 1 <= k <= nums.length
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * -
 * Input: nums = [1, -1, -2, 4, -7, 3], k = 2
 * Output: 7
 * Explanation: Jump along indices 0 -> 1 -> 3 -> 5 (steps 1, 2, 2 <= 2),
 * collecting 1 + (-1) + 4 + 3 = 7.
 *
 * -
 * Input: nums = [10, -5, -2, 4, 0, 3], k = 3
 * Output: 17
 * Explanation: Jump along indices 0 -> 3 -> 5 (steps 3 and 2 <= 3),
 * collecting 10 + 4 + 3 = 17.
 *
 * Technique practised: Sliding Window Optimization (Optimizations.md, Section 8).
 */
public class P08_JumpGameVI {

    /**
     * Returns the maximum score achievable upon reaching the last index of nums.
     *
     * @param nums array of stone values
     * @param k maximum jump length
     * @return maximum total score
     */
    public static int maxResult(int[] nums, int k) {
        // TODO: Implement using DP with a monotonic deque sliding window of size k.
        return 0;
    }

    private static void check(String name, int[] nums, int k, int expected) {
        int actual = maxResult(nums, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", new int[] {1, -1, -2, 4, -7, 3}, 2, 7);
        check("example 2", new int[] {10, -5, -2, 4, 0, 3}, 3, 17);
        check("example 3", new int[] {1, -5, -20, 4, -1, 3, -6, -3}, 2, 0);
        check("single element", new int[] {5}, 1, 5);
        check("all negative", new int[] {-1, -2, -3, -4}, 2, -8);
    }
}
