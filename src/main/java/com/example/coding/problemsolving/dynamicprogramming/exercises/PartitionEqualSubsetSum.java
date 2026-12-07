package com.example.coding.problemsolving.dynamicprogramming.exercises;

import java.util.Arrays;

/**
 * Partition Equal Subset Sum
 *
 * <p>Given a non-empty integer array {@code nums} containing only positive integers, determine if
 * the array can be partitioned into two subsets such that the sum of the elements in both subsets
 * is equal.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 200</li>
 *   <li>1 &lt;= nums[i] &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [1, 5, 11, 5] -&gt; Output: true ({1, 5, 5} and {11})</li>
 *   <li>Input: nums = [1, 2, 3, 5] -&gt; Output: false</li>
 * </ul>
 *
 * <p>Technique: Possibility problems (determining if a solution exists / subset sum reachability)
 * — see {@code DynamicProgramming.md} section "Categories -&gt; Possibility problems".
 */
public class PartitionEqualSubsetSum {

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
