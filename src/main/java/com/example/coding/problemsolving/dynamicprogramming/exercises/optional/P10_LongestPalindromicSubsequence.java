package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

/**
 * Longest Palindromic Subsequence
 *
 * Given a string s, find the length of the longest palindromic subsequence in s.
 * A subsequence is a sequence that can be derived from another sequence by deleting some or no
 * elements without changing the order of the remaining elements.
 *
 * Constraints:
 * - 0 <= s.length <= 1000
 * - s consists only of lowercase English letters.
 *
 * Examples:
 * Input: s = "bbbab"
 * Output: 4
 * Explanation: Deleting 'a' at index 3 leaves "bbbb" (indices 0, 1, 2, 4), a palindrome of
 * length 4; the full string is not a palindrome since s[1] ('b') != s[3] ('a').
 *
 * Input: s = "cbbd"
 * Output: 2
 * Explanation: Indices 1 and 2 form the palindrome "bb" (dp[1][2] = 2), while 'c' (index 0)
 * and 'd' (index 3) have no matching pair, so dp[0][3] = max(dp[1][3], dp[0][2]) = 2.
 *
 * Technique: Right-to-left looping for suffix/interval DP (dp[i][j] depends on
 * dp[i+1][j-1], dp[i+1][j], and dp[i][j-1]) — see
 * DynamicProgramming.md section
 * "Observations -> 2. Order of looping in dynamic programming -> When to Loop Right to Left".
 */
public class P10_LongestPalindromicSubsequence {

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
