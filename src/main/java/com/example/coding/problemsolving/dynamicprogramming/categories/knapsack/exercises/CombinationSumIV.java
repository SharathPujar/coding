package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises;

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
 * nums = [1, 2, 3], target = 4 -> 7
 * nums = [1, 2, 5], target = 5 -> 9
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
