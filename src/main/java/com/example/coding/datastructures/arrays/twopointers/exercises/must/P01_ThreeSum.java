package com.example.coding.datastructures.arrays.twopointers.exercises.must;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 3Sum.
 *
 * Given an integer array nums, return all the unique triplets
 * [nums[i], nums[j], nums[k]] such that i != j, i != k,
 * j != k, and nums[i] + nums[j] + nums[k] == 0.
 * The solution set must not contain duplicate triplets.
 *
 * Constraints:
 * - 0 <= nums.length <= 3000
 * - -10^5 <= nums[i] <= 10^5
 *
 * Examples:
 * Input:       nums = [-1, 0, 1, 2, -1, -4]
 * Output:      [[-1, -1, 2], [-1, 0, 1]]
 * Explanation: Sorting gives [-4, -1, -1, 0, 1, 2]. Fixing -1 yields pairs (-1, 2) and (0, 1)
 * summing to 1; duplicate -1 at index 2 is skipped so no duplicate triplets appear.
 *
 * Input:       nums = [0, 1, 1]
 * Output:      []
 * Explanation: The only triplet is [0, 1, 1], whose sum is 0 + 1 + 1 = 2 (not 0), so none exist.
 *
 * Technique practised: Running from both ends of an array — Pair/Triplet Sum Problems
 * (see TwoPointers.md).
 */
public class P01_ThreeSum {

    /**
     * Finds all unique triplets in nums that sum to zero.
     *
     * @param nums the input integer array
     * @return a list of unique triplets summing to zero
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        // TODO: Sort the array, fix one element, and use two pointers from both ends while skipping duplicates.
        return Collections.emptyList();
    }

    private static List<List<Integer>> normalize(List<List<Integer>> triplets) {
        if (triplets == null) {
            return null;
        }
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> triplet : triplets) {
            List<Integer> sortedTriplet = new ArrayList<>(triplet);
            Collections.sort(sortedTriplet);
            copy.add(sortedTriplet);
        }
        copy.sort(Comparator.<List<Integer>>comparingInt(a -> a.get(0))
                .thenComparingInt(a -> a.get(1))
                .thenComparingInt(a -> a.get(2)));
        return copy;
    }

    private static void runTest(String name, int[] input, List<List<Integer>> expected) {
        List<List<Integer>> actual = threeSum(Arrays.copyOf(input, input.length));
        List<List<Integer>> normExpected = normalize(expected);
        List<List<Integer>> normActual = normalize(actual);
        boolean passed = normExpected.equals(normActual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, normExpected, normActual);
    }

    public static void main(String[] args) {
        runTest("Standard mixed case",
                new int[]{-1, 0, 1, 2, -1, -4},
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
        runTest("No valid triplet",
                new int[]{0, 1, 1},
                Collections.emptyList());
        runTest("All zeroes",
                new int[]{0, 0, 0},
                List.of(List.of(0, 0, 0)));
        runTest("Duplicate zeroes",
                new int[]{0, 0, 0, 0},
                List.of(List.of(0, 0, 0)));
        runTest("Fewer than three elements",
                new int[]{1, -1},
                Collections.emptyList());
        runTest("Multiple triplets with duplicates",
                new int[]{-2, 0, 1, 1, 2},
                List.of(List.of(-2, 0, 2), List.of(-2, 1, 1)));
    }
}
