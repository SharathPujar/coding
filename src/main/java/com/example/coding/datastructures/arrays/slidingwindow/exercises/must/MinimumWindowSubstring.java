package com.example.coding.datastructures.arrays.slidingwindow.exercises.must;

import java.util.Objects;

/**
 * Practice Problem: Minimum Window Substring
 *
 * <p>Given two strings {@code s} and {@code t}, return the minimum window substring of {@code s}
 * such that every character in {@code t} (including duplicates) is included in the window.
 * If there is no such substring, return the empty string {@code ""}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length(), t.length() <= 10^5}</li>
 *   <li>{@code s} and {@code t} consist of uppercase and lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Explanation: Valid windows containing 'A', 'B', and 'C' include "ADOBEC" (indices 0..5, len 6),
 * "CODEBA" (indices 5..10, len 6), and "BANC" (indices 9..12, len 4); "BANC" is shortest.
 *
 * Input: s = "a", t = "aa"
 * Output: ""
 * Explanation: t requires two 'a' characters, while s has only one 'a' (length 1 < 2),
 * so no substring can satisfy the required character counts.
 * </pre>
 *
 * <p>Technique: Variable Size Sliding Window (expand until valid, shrink to minimize)
 * (see {@code SlidingWindow.md} -> Patterns -> Variable Size Sliding Window).
 */
public class MinimumWindowSubstring {

    /**
     * Finds the shortest substring of {@code s} containing all characters of {@code t}.
     *
     * @param s the source string
     * @param t the required characters string
     * @return the minimum window substring, or {@code ""} if none exists
     */
    public static String minWindow(String s, String t) {
        // TODO: Implement using a variable-size sliding window with character frequency tracking.
        return "";
    }

    public static void main(String[] args) {
        runTest("Classic example", "ADOBECODEBANC", "ABC", "BANC");
        runTest("Exact single char match", "a", "a", "a");
        runTest("Insufficient frequency", "a", "aa", "");
        runTest("Single char inside longer string", "ab", "b", "b");
        runTest("Duplicate characters in target", "aaflslflsldkalskaaa", "aaa", "aaa");
        runTest("Empty source string", "", "a", "");
    }

    private static void runTest(String name, String s, String t, String expected) {
        String actual = minWindow(s, t);
        boolean passed = Objects.equals(actual, expected);
        System.out.printf("[%s] %s | s=\"%s\", t=\"%s\" | expected=\"%s\", actual=\"%s\"%n",
                passed ? "PASS" : "FAIL", name, s, t, expected, actual);
    }
}
