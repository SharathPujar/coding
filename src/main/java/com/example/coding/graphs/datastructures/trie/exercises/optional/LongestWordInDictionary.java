package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.Objects;

/**
 * Longest Word in Dictionary.
 *
 * <p>Given an array of strings {@code words} representing an English dictionary, return the
 * longest word in {@code words} that can be built one character at a time by other words in
 * {@code words}. Each prefix of length {@code 1, 2, ..., k} must exist in {@code words}.
 * If there is more than one possible answer, return the longest word with the smallest
 * lexicographical order. If there is no answer, return the empty string {@code ""}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= words.length <= 1000}</li>
 *   <li>Words consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * words = ["w", "wo", "wor", "worl", "world"]
 * Output: "world"
 * Explanation: "world" is built one character at a time from "w" -> "wo" -> "wor" -> "worl" -> "world",
 *   and every prefix exists in words.
 *
 * words = ["a", "banana", "app", "appl", "ap", "apply", "apple"]
 * Output: "apple"
 * Explanation: Both "apple" and "apply" can be built from "a" -> "ap" -> "app" -> "appl", while
 *   "banana" is missing prefixes ("b", "ba", ...). "apple" beats "apply" lexicographically.
 * </pre>
 *
 * <p>Technique: Trie Dictionary Traversal Restricted to Word-End Nodes (Trie.md - Usages: Dictionary Implementation).
 */
public class LongestWordInDictionary {

    public static String longestWord(String[] words) {
        // TODO: Insert all words into a Trie and traverse only through nodes marked isWordEnd.
        return null;
    }

    private static void check(String name, String expected, String actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single chain",
                "world",
                longestWord(new String[]{"w", "wo", "wor", "worl", "world"}));

        check("lexicographical tie-breaker",
                "apple",
                longestWord(new String[]{"a", "banana", "app", "appl", "ap", "apply", "apple"}));

        check("multiple buildable chains",
                "latte",
                longestWord(new String[]{
                        "m", "mo", "moc", "moch", "mocha",
                        "l", "la", "lat", "latt", "latte",
                        "c", "ca", "cat"
                }));

        check("missing single-character prefix",
                "",
                longestWord(new String[]{"ab", "abc", "bc"}));

        check("empty dictionary",
                "",
                longestWord(new String[]{}));
    }
}
