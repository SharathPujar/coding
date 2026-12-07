package com.example.coding.problemsolving.divideandconquer.exercises;

import java.util.Arrays;

/**
 * Maximum Subarray (Divide and Conquer).
 *
 * <p>Given an integer array {@code nums}, find the contiguous non-empty subarray
 * (containing at least one number) which has the largest sum, and return its sum.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]} -> Output: {@code 6}
 *       (subarray {@code [4, -1, 2, 1]} has the largest sum)</li>
 *   <li>Input: {@code nums = [5, 4, -1, 7, 8]} -> Output: {@code 23}</li>
 * </ul>
 *
 * <p>Technique practised: General Divide, Conquer, and Combine strategy
 * (see {@code DivideAndConquer.md}, section "Divide and Conquer": split the array
 * into two halves, solve left and right recursively, and combine with the maximum
 * subarray crossing the midpoint).
 */
public class MaximumSubarray {

    /**
     * Returns the largest sum of a contiguous non-empty subarray in {@code nums}.
     *
     * @param nums non-empty input array of integers
     * @return maximum subarray sum
     */
    public static int maxSubArray(int[] nums) {
        // TODO: implement using divide and conquer (left, right, and crossing midpoint)
        return 0;
    }

    private static void check(String name, int[] nums, int expected) {
        int actual = maxSubArray(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        check("standard mixed", new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        check("single positive", new int[]{1}, 1);
        check("mostly positive", new int[]{5, 4, -1, 7, 8}, 23);
        check("all negative", new int[]{-3, -2, -5, -1}, -1);
        check("all zeros", new int[]{0, 0, 0}, 0);
    }
}
