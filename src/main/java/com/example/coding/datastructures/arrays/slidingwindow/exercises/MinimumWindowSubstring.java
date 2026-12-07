package com.example.coding.datastructures.arrays.slidingwindow.exercises;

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
 *
 * Input: s = "a", t = "aa"
 * Output: ""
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
