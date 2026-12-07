package com.example.coding.problemsolving.backtrackcompletesearch.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Combination Sum III (LeetCode 216).
 *
 * <p>Find all valid combinations of {@code k} numbers that sum up to {@code n} such that:
 * <ul>
 *   <li>Only numbers {@code 1} through {@code 9} are used.</li>
 *   <li>Each number is used at most once.</li>
 * </ul>
 * Return a list of all possible valid combinations in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= 9}</li>
 *   <li>{@code 1 <= n <= 60}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: k = 3, n = 7
 * Output: [[1, 2, 4]]
 * Explanation: 1 + 2 + 4 = 7 uses 3 distinct digits from 1..9; all other 3-digit
 * combinations sum to 6 (1+2+3) or at least 8 (e.g., 1+3+4 = 8).
 *
 * Input: k = 3, n = 9
 * Output: [[1, 2, 6], [1, 3, 5], [2, 3, 4]]
 * Explanation: The only sets of 3 distinct digits from 1..9 summing to 9 are 1+2+6 = 9,
 * 1+3+5 = 9, and 2+3+4 = 9 (any combination starting at >= 3 sums to at least 3+4+5 = 12).
 * </pre>
 *
 * <p>Technique practised: Target-sum backtracking without element reuse
 * ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Combination Sum II pattern).
 */
public class CombinationSumIII {

    public static List<List<Integer>> combinationSum3(int k, int n) {
        // TODO: implement backtracking over digits 1..9 tracking remaining sum and count k
        return new ArrayList<>();
    }

    private static List<List<Integer>> normalize(List<List<Integer>> raw) {
        if (raw == null) {
            return null;
        }
        List<List<Integer>> copy = new ArrayList<>(raw.size());
        for (List<Integer> group : raw) {
            List<Integer> sorted = new ArrayList<>(group);
            Collections.sort(sorted);
            copy.add(sorted);
        }
        copy.sort(Comparator.comparing(Object::toString));
        return copy;
    }

    private static void check(String name, int k, int n, List<List<Integer>> expected) {
        List<List<Integer>> actual = normalize(combinationSum3(k, n));
        List<List<Integer>> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("k=3, n=7", 3, 7, List.of(List.of(1, 2, 4)));
        check("k=3, n=9", 3, 9, List.of(
                List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4)));
        check("k=2, n=17", 2, 17, List.of(List.of(8, 9)));
        check("k=1, n=5", 1, 5, List.of(List.of(5)));
        check("unreachable small target", 4, 1, List.of());
        check("unreachable large target", 2, 18, List.of());
    }
}
