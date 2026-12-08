package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Minimum Window Substring.
 *
 * Given two strings s and t, return the minimum window substring of s
 * such that every character in t (including duplicates) is included in the window. If there
 * is no such substring, return the empty string "".
 *
 * Constraints:
 * - 0 <= s.length, t.length <= 10^5
 * - s and t consist of uppercase and lowercase English letters.
 *
 * Examples:
 * Input: s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Explanation: Windows covering A, B, and C include "ADOBEC" (len 6), "CODEBA" (len 6), and
 * "BANC" (indices 9..12, len 4); "BANC" is the shortest.
 *
 * Input: s = "a", t = "aa"
 * Output: ""
 * Explanation: Target t requires two 'a' characters, while s only has one 'a', so no valid
 * window exists.
 *
 * Technique: 7. Sliding Window + HashMap (HashTable.md).
 */
public class P09_MinimumWindowSubstring {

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
