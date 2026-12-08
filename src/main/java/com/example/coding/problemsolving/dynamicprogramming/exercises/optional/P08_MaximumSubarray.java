package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Subarray
 *
 * Given an integer array nums, find the contiguous subarray (containing at least one
 * number) which has the largest sum and return its sum.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6
 * Explanation: Max subarray sums ending at each index are [-2, 1, -2, 4, 3, 5, 6, 1, 5];
 * the maximum 6 comes from [4, -1, 2, 1] at indices 3..6 (4 - 1 + 2 + 1 = 6).
 *
 * Input: nums = [5, 4, -1, 7, 8]
 * Output: 23
 * Explanation: Max sums ending at each index are [5, 9, 8, 15, 23]; keeping the prefix
 * 5 + 4 - 1 = 8 > 0 lets the entire array (indices 0..4) achieve the maximum sum 23.
 *
 * Technique: Left-to-right looping processing subarrays from start to end — see
 * DynamicProgramming.md section
 * "Observations -> 2. Order of looping in dynamic programming -> When to Loop Left to Right".
 */
public class P08_MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        // TODO: Implement maximum subarray sum using left-to-right DP
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        check(new int[]{1}, 1);
        check(new int[]{-3}, -3);
        check(new int[]{5, 4, -1, 7, 8}, 23);
        check(new int[]{-5, -2, -8, -1}, -1);
    }

    private static void check(int[] nums, int expected) {
        int actual = maxSubArray(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | nums=%s | expected=%d, actual=%d%n",
                status, Arrays.toString(nums), expected, actual);
    }
}
