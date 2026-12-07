package com.example.coding.problemsolving.backtrackcompletesearch.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Word Break II (LeetCode 140).
 *
 * <p>Given a string {@code s} and a dictionary of strings {@code wordDict}, add spaces in {@code s}
 * to construct a sentence where each word is a valid dictionary word. Return all such possible
 * sentences in any order. The same word in the dictionary may be reused multiple times.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length <= 20}</li>
 *   <li>{@code 1 <= wordDict.length <= 1000}</li>
 *   <li>All strings in {@code wordDict} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "catsanddog", wordDict = ["cat", "cats", "and", "sand", "dog"]
 * Output: ["cat sand dog", "cats and dog"]
 * Explanation: From index 0, "cat" (0..2) leaves "sanddog" -> "sand" (3..6) + "dog" (7..9),
 * while "cats" (0..3) leaves "anddog" -> "and" (4..6) + "dog" (7..9).
 *
 * Input: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
 * Output: []
 * Explanation: Matching "cat" + "sand" or "cats" + "and" both end at index 7 leaving "og",
 * which is not in wordDict (the 'd' cannot be reused by "dog").
 * </pre>
 *
 * <p>Technique practised: String partitioning backtracking using prefix dictionary checks
 * ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Palindrome Partitioning pattern).
 */
public class WordBreakII {

    public static List<String> wordBreak(String s, List<String> wordDict) {
        // TODO: partition s from start index by matching dictionary prefixes and backtracking
        return new ArrayList<>();
    }

    private static List<String> normalize(List<String> raw) {
        if (raw == null) {
            return null;
        }
        List<String> copy = new ArrayList<>(raw);
        Collections.sort(copy);
        return copy;
    }

    private static void check(String name, String s, List<String> wordDict, List<String> expected) {
        List<String> actual = normalize(wordBreak(s, wordDict));
        List<String> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("catsanddog", "catsanddog",
                List.of("cat", "cats", "and", "sand", "dog"),
                List.of("cat sand dog", "cats and dog"));
        check("pineapplepenapple", "pineapplepenapple",
                List.of("apple", "pen", "applepen", "pine", "pineapple"),
                List.of("pine apple pen apple", "pine applepen apple", "pineapple pen apple"));
        check("repeated a", "aaaa",
                List.of("a", "aa"),
                List.of("a a a a", "a a aa", "a aa a", "aa a a", "aa aa"));
        check("impossible", "catsandog",
                List.of("cats", "dog", "sand", "and", "cat"),
                List.of());
        check("single match", "a", List.of("a"), List.of("a"));
        check("single mismatch", "a", List.of("b"), List.of());
    }
}
