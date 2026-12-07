package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises;

import java.util.Arrays;

/**
 * Single Number
 *
 * <p>Given a non-empty array of integers {@code nums}, every element appears twice except for one.
 * Find and return that single element.
 *
 * <p>You must implement a solution with linear runtime complexity {@code O(n)} and constant
 * extra space {@code O(1)}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 3 * 10^4}</li>
 *   <li>{@code -3 * 10^4 <= nums[i] <= 3 * 10^4}</li>
 *   <li>Each element in the array appears twice except for one element which appears once.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [2, 2, 1]} -&gt; Output: {@code 1}</li>
 *   <li>Input: {@code nums = [4, 1, 2, 1, 2]} -&gt; Output: {@code 4}</li>
 * </ul>
 *
 * <p>Technique practised: Bit Manipulation using bitwise XOR ({@code ^}) properties
 * (see {@code BitManipulationBitmask.md} - "Key Concepts: Bit Manipulation").
 */
public class SingleNumber {

    public static int singleNumber(int[] nums) {
        // TODO: Implement using bitwise XOR (a ^ a = 0, a ^ 0 = a).
        return 0;
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = singleNumber(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        runTest("Basic 3 elements", new int[]{2, 2, 1}, 1);
        runTest("Unsorted 5 elements", new int[]{4, 1, 2, 1, 2}, 4);
        runTest("Single element", new int[]{1}, 1);
        runTest("Negative numbers", new int[]{-1, -1, -2}, -2);
        runTest("Zero included", new int[]{0, 5, 0}, 5);
    }
}
