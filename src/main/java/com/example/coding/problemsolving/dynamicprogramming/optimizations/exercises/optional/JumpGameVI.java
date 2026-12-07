package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Jump Game VI
 *
 * <p>You are given a 0-indexed integer array {@code nums} and an integer {@code k}. Starting at
 * index {@code 0}, in one move you may jump forward to any index {@code j} in the range
 * {@code [i + 1, min(nums.length - 1, i + k)]}. Your score is the sum of {@code nums[idx]} for
 * every index {@code idx} you visit, including {@code 0} and {@code nums.length - 1}. Return the
 * maximum possible score to reach index {@code nums.length - 1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code 1 <= k <= nums.length}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code nums = [1, -1, -2, 4, -7, 3], k = 2}<br>
 *     Output: {@code 7}<br>
 *     Explanation: Jump along indices {@code 0 -> 1 -> 3 -> 5} (steps 1, 2, 2 &lt;= 2),
 *     collecting {@code 1 + (-1) + 4 + 3 = 7}.
 *   </li>
 *   <li>
 *     Input: {@code nums = [10, -5, -2, 4, 0, 3], k = 3}<br>
 *     Output: {@code 17}<br>
 *     Explanation: Jump along indices {@code 0 -> 3 -> 5} (steps 3 and 2 &lt;= 3),
 *     collecting {@code 10 + 4 + 3 = 17}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Sliding Window Optimization</b> (Optimizations.md, Section 8).
 */
public class JumpGameVI {

    /**
     * Returns the maximum score achievable upon reaching the last index of {@code nums}.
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
