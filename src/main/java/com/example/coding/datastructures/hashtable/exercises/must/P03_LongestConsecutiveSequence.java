package com.example.coding.datastructures.hashtable.exercises.must;

/**
 * Longest Consecutive Sequence.
 *
 * Given an unsorted array of integers nums, return the length of the longest
 * consecutive elements sequence. You must write an algorithm that runs in O(n) time.
 *
 * Constraints:
 * - 0 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
 *
 * Examples:
 * Input: nums = [100, 4, 200, 1, 3, 2]
 * Output: 4
 * Explanation: The longest consecutive sequence is [1, 2, 3, 4] (starting at 1) of length 4;
 * 100 and 200 are isolated values.
 *
 * Input: nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]
 * Output: 9
 * Explanation: Ignoring the duplicate 0, the distinct values 0 through 8 form a consecutive
 * sequence of length 9.
 *
 * Technique: 5. Existence Check (HashSet) (HashTable.md).
 */
public class P03_LongestConsecutiveSequence {

    public static int longestConsecutive(int[] nums) {
        // TODO: Put all values in a HashSet and only count upward from sequence starts (num - 1 absent).
        return 0;
    }

    public static void main(String[] args) {
        check("basic sequence", longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}), 4);
        check(
                "longer with duplicate",
                longestConsecutive(new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}),
                9);
        check("empty array", longestConsecutive(new int[0]), 0);
        check("duplicates in sequence", longestConsecutive(new int[] {1, 2, 0, 1}), 3);
        check("single element", longestConsecutive(new int[] {10}), 1);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
