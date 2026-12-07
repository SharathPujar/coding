package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Valid Anagram.
 *
 * <p>Given two strings {@code s} and {@code t}, return {@code true} if {@code t} is an anagram of
 * {@code s}, and {@code false} otherwise. An anagram is formed by rearranging the letters of a
 * different word or phrase, using all the original letters exactly once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length, t.length &lt;= 5 * 10^4</li>
 *   <li>{@code s} and {@code t} consist of lowercase English letters (or Unicode characters).</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 * Explanation: Both strings have identical character frequencies: a:3, g:1, m:1, n:1, r:1.
 *
 * Input: s = "rat", t = "car"
 * Output: false
 * Explanation: Both have length 3, but "rat" contains 't' (count 1) and no 'c', whereas
 * "car" contains 'c' (count 1) and no 't'.
 * </pre>
 *
 * <p>Technique: 1. Frequency Counting (HashTable.md).
 */
public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        // TODO: Count character frequencies in s and verify t matches them.
        return false;
    }

    public static void main(String[] args) {
        check("basic anagram", isAnagram("anagram", "nagaram"), true);
        check("not anagram", isAnagram("rat", "car"), false);
        check("empty strings", isAnagram("", ""), true);
        check("different lengths", isAnagram("a", "ab"), false);
        check("same chars different counts", isAnagram("aacc", "ccac"), false);
    }

    private static void check(String name, boolean actual, boolean expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
