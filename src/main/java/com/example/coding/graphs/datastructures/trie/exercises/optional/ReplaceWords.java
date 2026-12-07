package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.List;
import java.util.Objects;

/**
 * Replace Words.
 *
 * <p>In English, we have a concept called {@code root}, which can be followed by some other
 * word to form a longer word (a {@code derivative}). Given a {@code dictionary} consisting of
 * many roots and a {@code sentence} consisting of space-separated words, replace all
 * derivatives in the sentence with the root forming it. If a derivative can be replaced by
 * more than one root, replace it with the root that has the shortest length.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= dictionary.size() <= 1000}</li>
 *   <li>{@code sentence} words are separated by a single space with no leading/trailing spaces.</li>
 *   <li>All words consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * dictionary = ["cat", "bat", "rat"]
 * sentence   = "the cattle was rattled by the battery"
 * Output: "the cat was rat by the bat"
 * Explanation: "cattle" -> "cat", "rattled" -> "rat", and "battery" -> "bat";
 *   "the", "was", and "by" have no matching root in dictionary and remain unchanged.
 *
 * dictionary = ["a", "b", "c"]
 * sentence   = "aadsfasf absbs bbab cadsfafs"
 * Output: "a a b c"
 * Explanation: "aadsfasf" and "absbs" start with root "a", "bbab" starts with "b",
 *   and "cadsfafs" starts with "c", so each word is replaced by its 1-letter root.
 * </pre>
 *
 * <p>Technique: Dictionary Root Lookup Stopping at First Word-End Node (Trie.md - Usages: Spell Checkers).
 */
public class ReplaceWords {

    public static String replaceWords(List<String> dictionary, String sentence) {
        // TODO: Insert roots into a Trie and replace each word in sentence with its shortest matching root.
        return null;
    }

    private static void check(String name, String expected, String actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("basic root replacement",
                "the cat was rat by the bat",
                replaceWords(List.of("cat", "bat", "rat"),
                        "the cattle was rattled by the battery"));

        check("single-letter roots",
                "a a b c",
                replaceWords(List.of("a", "b", "c"),
                        "aadsfasf absbs bbab cadsfafs"));

        check("shortest root takes precedence",
                "a a a a a a a a bbb baba a",
                replaceWords(List.of("a", "aa", "aaa", "aaaa"),
                        "a aa a aaaa aaa aaa aaa aaaaaa bbb baba ababa"));

        check("no roots match",
                "hello world",
                replaceWords(List.of("xyz"), "hello world"));

        check("empty dictionary",
                "keep as is",
                replaceWords(List.of(), "keep as is"));
    }
}
