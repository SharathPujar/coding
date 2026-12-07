package com.example.coding.problemsolving.backtrackcompletesearch.exercises.optional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Factor Combinations (LeetCode 254).
 *
 * <p>Numbers can be regarded as the product of their factors. Given an integer {@code n}, return
 * all possible combinations of its factors. Factors must be in the range {@code [2, n - 1]} and
 * you may reuse the same factor multiple times. You may return the answer in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^7}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 12
 * Output: [[2, 6], [2, 2, 3], [3, 4]]
 * Explanation: Splitting 12 into non-decreasing factors in [2, 11] gives 2*6; factoring 6
 * further gives 2*2*3, and starting at 3 gives 3*4 (stopping at sqrt(12) avoids 4*3 duplicates).
 *
 * Input: n = 37
 * Output: []
 * Explanation: 37 is prime, so it has no factors in [2, 36] and no multi-factor product equals 37.
 * </pre>
 *
 * <p>Technique practised: Backtracking with element reuse and non-decreasing start bound
 * ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Combination Sum pattern).
 */
public class FactorCombinations {

    public static List<List<Integer>> getFactors(int n) {
        // TODO: implement backtracking starting from divisor >= start to factor remaining quotient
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

    private static void check(String name, int n, List<List<Integer>> expected) {
        List<List<Integer>> actual = normalize(getFactors(n));
        List<List<Integer>> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("n=12", 12, List.of(
                List.of(2, 6), List.of(2, 2, 3), List.of(3, 4)));
        check("n=32", 32, List.of(
                List.of(2, 16), List.of(2, 2, 8), List.of(2, 2, 2, 4),
                List.of(2, 2, 2, 2, 2), List.of(2, 4, 4), List.of(4, 8)));
        check("n=8", 8, List.of(List.of(2, 4), List.of(2, 2, 2)));
        check("prime n=37", 37, List.of());
        check("edge: n=1", 1, List.of());
    }
}
