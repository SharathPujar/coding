package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.must;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Subsets (Power Set via Bitmask)
 *
 * <p>Given an integer array {@code nums} of unique elements, return all possible subsets (the
 * power set). The solution set must not contain duplicate subsets, and subsets may be returned in
 * any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10} (or {@code 0 <= nums.length <= 10} for edge cases)</li>
 *   <li>{@code -10 <= nums[i] <= 10}</li>
 *   <li>All the numbers of {@code nums} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 2, 3]
 * Output: [[], [1], [2], [1, 2], [3], [1, 3], [2, 3], [1, 2, 3]]
 * Explanation: Bitmasks 000 (0) through 111 (7) enumerate all 2^3 = 8 subsets by
 *              including nums[i] when bit i is set (e.g., 000 -> [], 011 -> [1, 2], 111 -> [1, 2, 3]).
 *
 * Input: nums = [0]
 * Output: [[], [0]]
 * Explanation: Bitmasks 0 (bit 0 unset -> []) and 1 (bit 0 set -> [0]) enumerate all 2^1 = 2 subsets.
 * </pre>
 *
 * <p>Technique practised: Representing and enumerating subsets using a binary Bit Mask
 * from {@code 0} to {@code (1 << n) - 1}
 * (see {@code BitManipulationBitmask.md} - "Key Concepts: Bit Mask").
 */
public class Subsets {

    public static List<List<Integer>> subsets(int[] nums) {
        // TODO: Enumerate all 2^n subsets using bitmasks from 0 to (1 << n) - 1.
        return new ArrayList<>();
    }

    private static List<List<Integer>> canonicalize(List<List<Integer>> input) {
        List<List<Integer>> copy = new ArrayList<>();
        if (input == null) {
            return copy;
        }
        for (List<Integer> subset : input) {
            List<Integer> s = new ArrayList<>(subset);
            Collections.sort(s);
            copy.add(s);
        }
        copy.sort(Comparator.<List<Integer>>comparingInt(List::size).thenComparing((a, b) -> {
            for (int i = 0; i < a.size(); i++) {
                int cmp = Integer.compare(a.get(i), b.get(i));
                if (cmp != 0) {
                    return cmp;
                }
            }
            return 0;
        }));
        return copy;
    }

    private static void runTest(String name, int[] nums, List<List<Integer>> expected) {
        List<List<Integer>> actual = subsets(nums);
        List<List<Integer>> normExpected = canonicalize(expected);
        List<List<Integer>> normActual = canonicalize(actual);
        String status = normExpected.equals(normActual) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s | expected=%s | actual=%s%n",
                status, name, Arrays.toString(nums), normExpected, normActual);
    }

    public static void main(String[] args) {
        runTest("Empty array", new int[]{}, List.of(List.of()));
        runTest("Single element", new int[]{0}, List.of(List.of(), List.of(0)));
        runTest("Two elements with negative", new int[]{-1, 2},
                List.of(List.of(), List.of(-1), List.of(2), List.of(-1, 2)));
        runTest("Three elements", new int[]{1, 2, 3},
                List.of(List.of(), List.of(1), List.of(2), List.of(3),
                        List.of(1, 2), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3)));
    }
}
