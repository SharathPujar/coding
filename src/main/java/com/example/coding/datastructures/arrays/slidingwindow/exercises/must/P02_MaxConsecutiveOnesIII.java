package com.example.coding.datastructures.arrays.slidingwindow.exercises.must;

import java.util.Arrays;

/**
 * Practice Problem: Max Consecutive Ones III
 *
 * Given a binary array nums and an integer k, return the maximum number of
 * consecutive 1's in the array if you can flip at most k 0's.
 *
 * Constraints:
 * - 0 <= nums.length <= 10^5
 * - nums[i] is either 0 or 1
 * - 0 <= k <= nums.length
 *
 * Examples:
 * Input: nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
 * Output: 6
 * Explanation: Flipping the two zeros at indices 5 and 10 turns subarray [0, 1, 1, 1, 1, 0]
 * (indices 5..10) into six consecutive 1s, giving maximum length 6.
 *
 * Input: nums = [1, 0, 1, 1, 0, 1], k = 0
 * Output: 2
 * Explanation: With k = 0, no zeros can be flipped; the longest contiguous run of 1s
 * is [1, 1] at indices 2..3 (length 2).
 *
 * Technique: Variable Size Sliding Window
 * (see SlidingWindow.md -> Patterns -> Variable Size Sliding Window).
 */
public class P02_MaxConsecutiveOnesIII {

    /**
     * Returns the length of the longest contiguous subarray containing at most k zeros.
     *
     * @param nums the binary input array
     * @param k    the maximum number of zeros allowed to be flipped
     * @return the maximum length of consecutive ones after at most k flips
     */
    public static int longestOnes(int[] nums, int k) {
        // TODO: Implement using a variable-size sliding window that shrinks when zeros exceed k.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard case k=2", new int[] {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2, 6);
        runTest("Longer array k=3", new int[] {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3, 10);
        runTest("All zeros k=0", new int[] {0, 0, 0, 0}, 0, 0);
        runTest("Mixed k=0", new int[] {1, 0, 1, 1, 0, 1}, 0, 2);
        runTest("k exceeds length", new int[] {0, 0, 0}, 5, 3);
        runTest("Empty array", new int[] {}, 2, 0);
    }

    private static void runTest(String name, int[] nums, int k, int expected) {
        int actual = longestOnes(nums, k);
        boolean passed = actual == expected;
        System.out.printf("[%s] %s | input=%s, k=%d | expected=%d, actual=%d%n",
                passed ? "PASS" : "FAIL", name, Arrays.toString(nums), k, expected, actual);
    }
}
