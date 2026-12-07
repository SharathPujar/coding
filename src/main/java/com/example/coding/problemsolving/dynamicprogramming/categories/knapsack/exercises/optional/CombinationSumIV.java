package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Combination Sum IV (Ordered Permutations)
 *
 * <p>Given an array of distinct positive integers {@code nums} and a target integer
 * {@code target}, return the number of possible ordered sequences (permutations) that add up to
 * {@code target}. Each number in {@code nums} may be used an unlimited number of times.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 200}</li>
 *   <li>{@code 1 <= nums[i] <= 1000}</li>
 *   <li>{@code 0 <= target <= 1000}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 2, 3], target = 4
 * Output: 7
 * Explanation: The 7 ordered sequences summing to 4 are (1,1,1,1), (1,1,2), (1,2,1), (2,1,1), (2,2), (1,3), and (3,1).
 *
 * Input: nums = [1, 2, 5], target = 5
 * Output: 9
 * Explanation: With dp[t] = sum(dp[t - x] for x <= t), dp[0..5] = [1, 1, 2, 3, 5, 9] (8 sequences using 1s/2s plus [5]).
 * </pre>
 *
 * <p>Technique: Coin Change II loop-order contrast — amount/target outer loop and items inner
 * loop to count ordered sequences rather than combinations (see {@code Knapsack.md} section
 * "Coin Change II (Number of Ways)").
 */
public class CombinationSumIV {

    public static int combinationSum4(int[] nums, int target) {
        // TODO: implement using unbounded permutations DP (target outer ascending, nums inner)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard example", new int[]{1, 2, 3}, 4, 7);
        runTest("Notes comparison [1,2,5] target 5", new int[]{1, 2, 5}, 5, 9);
        runTest("No number small enough", new int[]{9}, 3, 0);
        runTest("Zero target", new int[]{1, 2}, 0, 1);
        runTest("Empty nums, positive target", new int[]{}, 4, 0);
    }

    private static void runTest(String name, int[] nums, int target, int expected) {
        int actual = combinationSum4(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | nums=%s, target=%d | expected=%d, actual=%d%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }
}
