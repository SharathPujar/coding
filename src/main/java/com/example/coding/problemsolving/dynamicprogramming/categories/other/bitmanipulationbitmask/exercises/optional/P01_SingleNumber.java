package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

import java.util.Arrays;

/**
 * Single Number
 *
 * Given a non-empty array of integers nums, every element appears twice except for one.
 * Find and return that single element.
 *
 * You must implement a solution with linear runtime complexity O(n) and constant
 * extra space O(1).
 *
 * Constraints:
 * - 1 <= nums.length <= 3 * 10^4
 * - -3 * 10^4 <= nums[i] <= 3 * 10^4
 * - Each element in the array appears twice except for one element which appears once.
 *
 * Examples:
 * Input: nums = [2, 2, 1]
 * Output: 1
 * Explanation: XORing all elements gives 2 ^ 2 ^ 1 = 0 ^ 1 = 1, since identical pairs
 * cancel out (a ^ a = 0).
 *
 * Input: nums = [4, 1, 2, 1, 2]
 * Output: 4
 * Explanation: Pairs 1 and 2 cancel out via XOR: 4 ^ (1 ^ 1) ^ (2 ^ 2) = 4 ^ 0 ^ 0 = 4.
 *
 * Technique practised: Bit Manipulation using bitwise XOR (^) properties
 * (see BitManipulationBitmask.md - "Key Concepts: Bit Manipulation").
 */
public class P01_SingleNumber {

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
