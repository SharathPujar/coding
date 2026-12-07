package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises;

/**
 * Longest Common Subsequence.
 *
 * <p>Given two strings {@code text1} and {@code text2}, return the length of their longest common
 * subsequence. If there is no common subsequence, return {@code 0}. A subsequence of a string is
 * a new string generated from the original string with some characters (can be none) deleted
 * without changing the relative order of the remaining characters.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= text1.length(), text2.length() <= 1000}</li>
 *   <li>{@code text1} and {@code text2} consist of only lowercase English characters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: text1 = "abcde", text2 = "ace" -> Output: 3 ("ace")
 * Input: text1 = "abc", text2 = "def"   -> Output: 0
 * </pre>
 *
 * <p>Technique practised: 2D DP over pairs of string indices (MultiDimensions.md -
 * "Longest Common Subsequence (2D DP Example)").
 */
public class LongestCommonSubsequence {

    /**
     * Returns the length of the longest common subsequence of {@code text1} and {@code text2}.
     *
     * @param text1 first input string
     * @param text2 second input string
     * @return length of the longest common subsequence
     */
    public static int longestCommonSubsequence(String text1, String text2) {
        // TODO: Implement 2D DP where dp[i][j] is the LCS length of text1[0..i-1] and text2[0..j-1].
        return 0;
    }

    public static void main(String[] args) {
        check("basic subsequence", "abcde", "ace", 3);
        check("identical strings", "abc", "abc", 3);
        check("disjoint strings", "abc", "def", 0);
        check("first empty", "", "abc", 0);
        check("second empty", "abc", "", 0);
        check("single match", "bl", "yby", 1);
        check("classic CLRS example", "aggtab", "gxtxayb", 4);
    }

    private static void check(String name, String text1, String text2, int expected) {
        int actual = longestCommonSubsequence(text1, text2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
