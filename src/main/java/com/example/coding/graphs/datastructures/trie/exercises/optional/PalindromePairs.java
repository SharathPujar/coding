package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Palindrome Pairs.
 *
 * <p>Given a 0-indexed array of unique strings {@code words}, return all pairs of distinct
 * indices {@code [i, j]} (in any order) such that {@code 0 <= i, j < words.length},
 * {@code i != j}, and the concatenation {@code words[i] + words[j]} is a palindrome.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= words.length <= 5000}</li>
 *   <li>{@code 0 <= words[i].length() <= 300}</li>
 *   <li>Strings consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * words = ["abcd", "dcba", "lls", "s", "sssll"]
 * Output: [[0, 1], [1, 0], [2, 4], [3, 2]]
 * Explanation: The concatenations "abcd"+"dcba" ("abcddcba"), "dcba"+"abcd" ("dcbaabcd"),
 *   "lls"+"sssll" ("llssssll"), and "s"+"lls" ("slls") are all palindromes.
 *
 * words = ["bat", "tab", "cat"]
 * Output: [[0, 1], [1, 0]]
 * Explanation: Only "bat"+"tab" ("battab") and "tab"+"bat" ("tabbat") form palindromes;
 *   "cat" forms no palindrome with any other word.
 * </pre>
 *
 * <p>Technique: Reversed-Word Trie with Palindrome Suffix Metadata (Trie.md - Usages: Palindrome Pair Detection).
 */
public class PalindromePairs {

    public static List<List<Integer>> palindromePairs(String[] words) {
        // TODO: Insert reversed words into a Trie and match prefixes/suffixes that form palindromes.
        return null;
    }

    private static List<List<Integer>> sortedCopy(List<List<Integer>> pairs) {
        if (pairs == null) {
            return null;
        }
        List<List<Integer>> copy = new ArrayList<>(pairs);
        copy.sort(Comparator.comparingInt((List<Integer> p) -> p.get(0))
                .thenComparingInt(p -> p.get(1)));
        return copy;
    }

    private static void check(String name, List<List<Integer>> expected, List<List<Integer>> actual) {
        List<List<Integer>> expSorted = sortedCopy(expected);
        List<List<Integer>> actSorted = sortedCopy(actual);
        boolean pass = Objects.equals(expSorted, actSorted);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expSorted + ", actual=" + actSorted);
    }

    public static void main(String[] args) {
        check("mixed palindrome pairs",
                List.of(List.of(0, 1), List.of(1, 0), List.of(2, 4), List.of(3, 2)),
                palindromePairs(new String[]{"abcd", "dcba", "lls", "s", "sssll"}));

        check("reverse pairs only",
                List.of(List.of(0, 1), List.of(1, 0)),
                palindromePairs(new String[]{"bat", "tab", "cat"}));

        check("empty string with palindrome",
                List.of(List.of(0, 1), List.of(1, 0)),
                palindromePairs(new String[]{"a", ""}));

        check("empty string with non-palindrome",
                List.of(),
                palindromePairs(new String[]{"ab", ""}));

        check("empty string with multiple palindromes",
                List.of(List.of(0, 1), List.of(1, 0), List.of(1, 2), List.of(2, 1)),
                palindromePairs(new String[]{"aba", "", "c"}));
    }
}
