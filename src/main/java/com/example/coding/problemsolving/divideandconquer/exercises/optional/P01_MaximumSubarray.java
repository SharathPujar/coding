package com.example.coding.problemsolving.divideandconquer.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Subarray (Divide and Conquer).
 *
 * Given an integer array nums, find the contiguous non-empty subarray
 * (containing at least one number) which has the largest sum, and return its sum.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * - Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6
 * Explanation: The contiguous subarray nums[3..6] = [4, -1, 2, 1] has sum
 * 4 + (-1) + 2 + 1 = 6 (combining left suffix [4, -1] = 3 and right
 * prefix [2, 1] = 3 across the midpoint), which is the maximum possible.
 * - Input: nums = [5, 4, -1, 7, 8]
 * Output: 23
 * Explanation: Taking the entire array nums[0..4] = [5, 4, -1, 7, 8] yields
 * 5 + 4 - 1 + 7 + 8 = 23; including -1 bridges [5, 4] (9) and
 * [7, 8] (15), beating either side alone.
 *
 * Technique practised: General Divide, Conquer, and Combine strategy
 * (see DivideAndConquer.md, section "Divide and Conquer": split the array
 * into two halves, solve left and right recursively, and combine with the maximum
 * subarray crossing the midpoint).
 */
public class P01_MaximumSubarray {

    /**
     * Returns the largest sum of a contiguous non-empty subarray in nums.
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
