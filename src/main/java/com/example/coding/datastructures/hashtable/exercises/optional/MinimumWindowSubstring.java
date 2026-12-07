package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Minimum Window Substring.
 *
 * <p>Given two strings {@code s} and {@code t}, return the minimum window substring of {@code s}
 * such that every character in {@code t} (including duplicates) is included in the window. If there
 * is no such substring, return the empty string {@code ""}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length, t.length &lt;= 10^5</li>
 *   <li>{@code s} and {@code t} consist of uppercase and lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Explanation: Windows covering A, B, and C include "ADOBEC" (len 6), "CODEBA" (len 6), and
 * "BANC" (indices 9..12, len 4); "BANC" is the shortest.
 *
 * Input: s = "a", t = "aa"
 * Output: ""
 * Explanation: Target t requires two 'a' characters, while s only has one 'a', so no valid
 * window exists.
 * </pre>
 *
 * <p>Technique: 7. Sliding Window + HashMap (HashTable.md).
 */
public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {
        // TODO: Expand right to satisfy required character counts from t, then shrink left.
        return "";
    }

    public static void main(String[] args) {
        check("classic window", minWindow("ADOBECODEBANC", "ABC"), "BANC");
        check("exact single match", minWindow("a", "a"), "a");
        check("insufficient duplicates", minWindow("a", "aa"), "");
        check("empty t", minWindow("ab", ""), "");
        check("empty s", minWindow("", "a"), "");
        check("exact duplicate match", minWindow("aa", "aa"), "aa");
    }

    private static void check(String name, String actual, String expected) {
        boolean pass = expected.equals(actual);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(
                status + " [" + name + "] expected=\"" + expected + "\" actual=\"" + actual + "\"");
    }
}
