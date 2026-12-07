package com.example.coding.problemsolving.dynamicprogramming.exercises;

/**
 * Longest Palindromic Subsequence
 *
 * <p>Given a string {@code s}, find the length of the longest palindromic subsequence in {@code s}.
 * A subsequence is a sequence that can be derived from another sequence by deleting some or no
 * elements without changing the order of the remaining elements.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length &lt;= 1000</li>
 *   <li>{@code s} consists only of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: s = "bbbab" -&gt; Output: 4 ("bbbb")</li>
 *   <li>Input: s = "cbbd" -&gt; Output: 2 ("bb")</li>
 * </ul>
 *
 * <p>Technique: Right-to-left looping for suffix/interval DP ({@code dp[i][j]} depends on
 * {@code dp[i+1][j-1]}, {@code dp[i+1][j]}, and {@code dp[i][j-1]}) — see
 * {@code DynamicProgramming.md} section
 * "Observations -&gt; 2. Order of looping in dynamic programming -&gt; When to Loop Right to Left".
 */
public class LongestPalindromicSubsequence {

    public static int longestPalindromeSubseq(String s) {
        // TODO: Implement longest palindromic subsequence using right-to-left DP
        return 0;
    }

    public static void main(String[] args) {
        check("bbbab", 4);
        check("cbbd", 2);
        check("", 0);
        check("a", 1);
        check("abcdef", 1);
        check("agbdba", 5);
    }

    private static void check(String s, int expected) {
        int actual = longestPalindromeSubseq(s);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | s=\"%s\" | expected=%d, actual=%d%n",
                status, s, expected, actual);
    }
}
