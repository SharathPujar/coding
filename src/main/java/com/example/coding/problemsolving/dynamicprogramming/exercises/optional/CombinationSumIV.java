package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.Arrays;

/**
 * Combination Sum IV
 *
 * <p>Given an array of distinct positive integers {@code nums} and a target integer {@code target},
 * return the number of possible ordered combinations (sequences) that add up to {@code target}.
 * Note that different sequences are counted as different combinations.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 200</li>
 *   <li>1 &lt;= nums[i] &lt;= 1000</li>
 *   <li>0 &lt;= target &lt;= 1000</li>
 *   <li>The answer fits in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 2, 3], target = 4
 * Output: 7
 * Explanation: Starting from dp[0] = 1, we get dp[1] = 1, dp[2] = 2, dp[3] = 4, and
 * dp[4] = dp[3] + dp[2] + dp[1] = 7 sequences: (1,1,1,1), (1,1,2), (1,2,1), (2,1,1),
 * (1,3), (2,2), and (3,1).
 *
 * Input: nums = [9], target = 3
 * Output: 0
 * Explanation: The only coin value 9 exceeds target 3 (3 - 9 &lt; 0), so no sequence can sum to 3.
 * </pre>
 *
 * <p>Technique: Counting problems (calculating the number of possible solutions) — see
 * {@code DynamicProgramming.md} section "Categories -&gt; Counting problems".
 */
public class CombinationSumIV {

    public static int combinationSum4(int[] nums, int target) {
        // TODO: Implement ordered combination counting using dynamic programming
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3}, 4, 7);
        check(new int[]{9}, 3, 0);
        check(new int[]{1, 2}, 0, 1);
        check(new int[]{2, 3}, 1, 0);
        check(new int[]{1, 2}, 3, 3);
    }

    private static void check(int[] nums, int target, int expected) {
        int actual = combinationSum4(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | nums=%s, target=%d | expected=%d, actual=%d%n",
                status, Arrays.toString(nums), target, expected, actual);
    }
}
