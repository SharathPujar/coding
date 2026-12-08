package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

/**
 * Longest Common Subsequence
 *
 * Given two strings text1 and text2, return the length of their longest common
 * subsequence. If there is no common subsequence, return 0.
 * A subsequence of a string is a new string generated from the original string with some
 * characters (can be none) deleted without changing the relative order of the remaining characters.
 *
 * Constraints:
 * - 0 <= text1.length, text2.length <= 1000
 * - text1 and text2 consist of only lowercase English characters.
 *
 * Examples:
 * - Input: text1 = "abcde", text2 = "ace"
 * Output: 3
 * Explanation: Matching characters at indices (0, 0) 'a', (2, 1) 'c', and (4, 2) 'e' form the longest common subsequence "ace" of length 3.
 * - Input: text1 = "abc", text2 = "def"
 * Output: 0
 * Explanation: The strings share no common characters, so the longest common subsequence has length 0.
 *
 * Technique: 2D Dynamic Programming on two strings
 * (Classic.md - "Longest Common Subsequence").
 */
public class P02_LongestCommonSubsequence {

    public static int longestCommonSubsequence(String text1, String text2) {
        // TODO: Implement 2D DP for Longest Common Subsequence
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard subsequence", "abcde", "ace", 3);
        runTest("Identical strings", "abc", "abc", 3);
        runTest("No common characters", "abc", "def", 0);
        runTest("Empty first string", "", "abc", 0);
        runTest("Classic textbook pair", "aggtab", "gxtxayb", 4);
    }

    private static void runTest(String name, String text1, String text2, int expected) {
        int actual = longestCommonSubsequence(text1, text2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | text1=\"%s\", text2=\"%s\" | expected=%d | actual=%d%n",
                status, name, text1, text2, expected, actual);
    }
}
