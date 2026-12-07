package com.example.coding.datastructures.hashtable.exercises.must;

import java.util.Arrays;

/**
 * Two Sum.
 *
 * <p>Given an array of integers {@code nums} and an integer {@code target}, return indices of the
 * two numbers such that they add up to {@code target}. You may not use the same element twice, and
 * you can return the answer in any order. Return an empty array if no valid pair exists.
 *
 * <p>Constraints:
 * <ul>
 *   <li>2 &lt;= nums.length &lt;= 10^4 (empty array or no-pair cases may appear in tests)</li>
 *   <li>-10^9 &lt;= nums[i], target &lt;= 10^9</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [0, 1]
 * Explanation: nums[0] + nums[1] = 2 + 7 = 9, which equals target.
 *
 * Input: nums = [3, 2, 4], target = 6
 * Output: [1, 2]
 * Explanation: nums[1] + nums[2] = 2 + 4 = 6, which equals target (index 0 cannot be
 * paired with itself).
 * </pre>
 *
 * <p>Technique: 2. Two-Sum / Complement Lookup (HashTable.md).
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        // TODO: Store seen value -> index in a HashMap and check for (target - nums[i]).
        return new int[0];
    }

    public static void main(String[] args) {
        check("basic pair", twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1});
        check("unordered pair", twoSum(new int[] {3, 2, 4}, 6), new int[] {1, 2});
        check("duplicate values", twoSum(new int[] {3, 3}, 6), new int[] {0, 1});
        check("negative numbers", twoSum(new int[] {-1, -2, -3, -4, -5}, -8), new int[] {2, 4});
        check("no solution", twoSum(new int[] {1, 2, 3}, 10), new int[0]);
    }

    private static void check(String name, int[] actual, int[] expected) {
        int[] normalizedActual = (actual == null) ? null : Arrays.copyOf(actual, actual.length);
        int[] normalizedExpected = Arrays.copyOf(expected, expected.length);
        if (normalizedActual != null) {
            Arrays.sort(normalizedActual);
        }
        Arrays.sort(normalizedExpected);
        boolean pass = Arrays.equals(normalizedActual, normalizedExpected);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(
                status
                        + " ["
                        + name
                        + "] expected="
                        + Arrays.toString(expected)
                        + " actual="
                        + Arrays.toString(actual));
    }
}
