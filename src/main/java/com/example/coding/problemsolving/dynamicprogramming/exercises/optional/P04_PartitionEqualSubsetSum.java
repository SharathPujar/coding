package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.Arrays;

/**
 * Partition Equal Subset Sum
 *
 * Given a non-empty integer array nums containing only positive integers, determine if
 * the array can be partitioned into two subsets such that the sum of the elements in both subsets
 * is equal.
 *
 * Constraints:
 * - 1 <= nums.length <= 200
 * - 1 <= nums[i] <= 100
 *
 * Examples:
 * Input: nums = [1, 5, 11, 5]
 * Output: true
 * Explanation: Total sum is 22, so target subset sum is 11; subset {1, 5, 5} (indices 0, 1, 3)
 * sums to 11, leaving {11} (index 2) with sum 11.
 *
 * Input: nums = [1, 2, 3, 5]
 * Output: false
 * Explanation: Total sum is 11, which is odd, so the array cannot be split into two integer
 * subsets of equal sum (11 / 2 = 5.5).
 *
 * Technique: Possibility problems (determining if a solution exists / subset sum reachability)
 * — see DynamicProgramming.md section "Categories -> Possibility problems".
 */
public class P04_PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        // TODO: Implement subset sum partition check using dynamic programming
        return false;
    }

    public static void main(String[] args) {
        check(new int[]{1, 5, 11, 5}, true);
        check(new int[]{1, 2, 3, 5}, false);
        check(new int[]{1}, false);
        check(new int[]{2, 2}, true);
        check(new int[]{1, 2, 5}, false);
        check(new int[]{3, 3, 3, 4, 5}, true);
    }

    private static void check(int[] nums, boolean expected) {
        boolean actual = canPartition(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | nums=%s | expected=%b, actual=%b%n",
                status, Arrays.toString(nums), expected, actual);
    }
}
