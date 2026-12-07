package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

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
 * <pre>
 * Input: nums = [1, 5, 11, 5]
 * Output: true
 * Explanation: Total sum is 22, so target subset sum is 11; subset {1, 5, 5} (indices 0, 1, 3)
 * sums to 11, leaving {11} (index 2) with sum 11.
 *
 * Input: nums = [1, 2, 3, 5]
 * Output: false
 * Explanation: Total sum is 11, which is odd, so the array cannot be split into two integer
 * subsets of equal sum (11 / 2 = 5.5).
 * </pre>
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
