package com.example.coding.problemsolving.backtrackcompletesearch.exercises.optional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Non-decreasing Subsequences (LeetCode 491).
 *
 * <p>Given an integer array {@code nums}, return all the different possible non-decreasing
 * subsequences of the given array with at least two elements. You may return the answer in any
 * order. Note that the array may contain duplicate values, and duplicate subsequences must not be
 * included.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 15}</li>
 *   <li>{@code -100 <= nums[i] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [4, 6, 7, 7]
 * Output: [[4, 6], [4, 6, 7], [4, 6, 7, 7], [4, 7], [4, 7, 7], [6, 7], [6, 7, 7], [7, 7]]
 * Explanation: Keeping elements in index order with >= 2 non-decreasing values gives 8 unique
 * subsequences; picking either 7 (index 2 or 3) for the same prefix (e.g., [4, 7]) is deduplicated.
 *
 * Input: nums = [4, 4, 3, 2, 1]
 * Output: [[4, 4]]
 * Explanation: Only indices 0 and 1 form a non-decreasing pair [4, 4]; every later element
 * (3, 2, 1) is strictly smaller than all preceding elements.
 * </pre>
 *
 * <p>Technique practised: Backtracking subset/subsequence generation with per-level duplicate
 * pruning ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Subsets II pattern).
 */
public class NonDecreasingSubsequences {

    public static List<List<Integer>> findSubsequences(int[] nums) {
        // TODO: implement backtracking with a per-level used set to avoid duplicate subsequences
        return new ArrayList<>();
    }

    private static List<List<Integer>> normalize(List<List<Integer>> raw) {
        if (raw == null) {
            return null;
        }
        List<List<Integer>> copy = new ArrayList<>(raw.size());
        for (List<Integer> seq : raw) {
            copy.add(new ArrayList<>(seq));
        }
        copy.sort(Comparator.comparing(Object::toString));
        return copy;
    }

    private static void check(String name, int[] nums, List<List<Integer>> expected) {
        List<List<Integer>> actual = normalize(findSubsequences(nums));
        List<List<Integer>> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard with duplicates", new int[]{4, 6, 7, 7}, List.of(
                List.of(4, 6), List.of(4, 6, 7), List.of(4, 6, 7, 7),
                List.of(4, 7), List.of(4, 7, 7), List.of(6, 7),
                List.of(6, 7, 7), List.of(7, 7)));
        check("mostly decreasing", new int[]{4, 4, 3, 2, 1}, List.of(List.of(4, 4)));
        check("interleaved duplicates", new int[]{1, 2, 1, 2}, List.of(
                List.of(1, 1), List.of(1, 1, 2), List.of(1, 2),
                List.of(1, 2, 2), List.of(2, 2)));
        check("single element", new int[]{1}, List.of());
        check("empty array", new int[]{}, List.of());
    }
}
