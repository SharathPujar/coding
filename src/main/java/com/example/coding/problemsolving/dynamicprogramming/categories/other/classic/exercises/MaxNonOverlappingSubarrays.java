package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises;

import java.util.Arrays;

/**
 * Maximum Number of Non-Overlapping Subarrays With Sum Equals Target
 *
 * <p>Given an array {@code nums} and an integer {@code target}, return the maximum number of
 * non-empty non-overlapping subarrays such that the sum of values in each subarray is equal to
 * {@code target}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 10^5</li>
 *   <li>-10^4 &lt;= nums[i] &lt;= 10^4</li>
 *   <li>0 &lt;= Math.abs(target) &lt;= 10^6</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: nums = [1, 1, 1, 1, 1], target = 2 -&gt; Output: 2</li>
 *   <li>Input: nums = [-1, 3, 5, 1, 4, 2, -9], target = 6 -&gt; Output: 2 ([5, 1] and [4, 2])</li>
 * </ul>
 *
 * <p>Technique: Prefix Sum + HashMap with greedy non-overlapping boundary
 * (Classic.md - "HashMap (sub-array)").
 */
public class MaxNonOverlappingSubarrays {

    public static int maxNonOverlapping(int[] nums, int target) {
        // TODO: Track prefix sums in a HashMap/HashSet and reset available index on match
        return 0;
    }

    public static void main(String[] args) {
        runTest("Uniform ones", new int[]{1, 1, 1, 1, 1}, 2, 2);
        runTest("Mixed with negatives", new int[]{-1, 3, 5, 1, 4, 2, -9}, 6, 2);
        runTest("Three non-overlapping matches", new int[]{-2, 6, 6, 3, 5, 4, 1, 2, 8}, 10, 3);
        runTest("All zeros with target 0", new int[]{0, 0, 0}, 0, 3);
        runTest("No matching subarray", new int[]{1, 2, 3}, 10, 0);
    }

    private static void runTest(String name, int[] nums, int target, int expected) {
        int actual = maxNonOverlapping(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | nums=%s, target=%d | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }
}
