package com.example.coding.problemsolving.backtrackcompletesearch.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Combinations (LeetCode 77).
 *
 * <p>Given two integers {@code n} and {@code k}, return all possible combinations of {@code k}
 * numbers chosen from the range {@code [1, n]}. You may return the answer in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 20}</li>
 *   <li>{@code 1 <= k <= n} (if {@code k > n} or {@code k < 0}, return an empty list)</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, k = 2
 * Output: [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
 * Explanation: Choosing 2 distinct numbers in increasing order from [1..4] yields C(4, 2) = 6 pairs:
 * 3 starting with 1 ([1, 2]..[1, 4]), 2 with 2 ([2, 3], [2, 4]), and 1 with 3 ([3, 4]).
 *
 * Input: n = 1, k = 1
 * Output: [[1]]
 * Explanation: From [1], there is C(1, 1) = 1 way to choose 1 number, giving [1].
 * </pre>
 *
 * <p>Technique practised: Backtracking with start-index subset/combination exploration
 * ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Subsets pattern).
 */
public class Combinations {

    public static List<List<Integer>> combine(int n, int k) {
        // TODO: implement backtracking with start index to build combinations of size k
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

    private static void check(String name, int n, int k, List<List<Integer>> expected) {
        List<List<Integer>> actual = normalize(combine(n, k));
        List<List<Integer>> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("n=4, k=2", 4, 2, List.of(
                List.of(1, 2), List.of(1, 3), List.of(1, 4),
                List.of(2, 3), List.of(2, 4), List.of(3, 4)));
        check("n=1, k=1", 1, 1, List.of(List.of(1)));
        check("n=3, k=3", 3, 3, List.of(List.of(1, 2, 3)));
        check("n=4, k=1", 4, 1, List.of(
                List.of(1), List.of(2), List.of(3), List.of(4)));
        check("edge: k > n", 2, 3, List.of());
    }
}
