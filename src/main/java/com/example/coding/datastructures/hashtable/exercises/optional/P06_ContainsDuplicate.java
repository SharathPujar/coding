package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Contains Duplicate.
 *
 * Given an integer array nums, return true if any value appears at least twice
 * in the array, and return false if every element is distinct.
 *
 * Constraints:
 * - 0 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
 *
 * Examples:
 * Input: nums = [1, 2, 3, 1]
 * Output: true
 * Explanation: The value 1 appears twice, at indices 0 and 3.
 *
 * Input: nums = [1, 2, 3, 4]
 * Output: false
 * Explanation: All four elements (1, 2, 3, 4) are distinct, so no value repeats.
 *
 * Technique: 5. Existence Check (HashSet) (HashTable.md).
 */
public class P06_ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        // TODO: Track visited elements in a HashSet and return true if already present.
        return false;
    }

    public static void main(String[] args) {
        check("has duplicate", containsDuplicate(new int[] {1, 2, 3, 1}), true);
        check("all distinct", containsDuplicate(new int[] {1, 2, 3, 4}), false);
        check("many duplicates", containsDuplicate(new int[] {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}), true);
        check("empty array", containsDuplicate(new int[0]), false);
        check("single element", containsDuplicate(new int[] {42}), false);
    }

    private static void check(String name, boolean actual, boolean expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
