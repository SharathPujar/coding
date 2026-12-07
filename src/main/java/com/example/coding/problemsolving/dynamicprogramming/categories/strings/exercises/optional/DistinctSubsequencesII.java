package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Distinct Subsequences II
 *
 * <p>Given a string {@code s}, return the number of distinct non-empty subsequences of {@code s}.
 * Since the answer may be very large, return it modulo {@code 1_000_000_007}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length() <= 2000}</li>
 *   <li>{@code s} consists of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "abc"
 *   Output: 7
 *   Explanation: All 3 characters are distinct, giving 2^3 - 1 = 7 non-empty subsequences:
 *     "a", "b", "c", "ab", "ac", "bc", and "abc".
 *
 *   Input:  s = "aba"
 *   Output: 6
 *   Explanation: Prefix "ab" gives 3 subsequences ("a", "b", "ab"); the trailing 'a' forms
 *     "a", "aa", "ba", "aba", where duplicate "a" is subtracted, leaving 6 unique results.
 * </pre>
 *
 * <p>Technique: Template 4 — Ending-character table {@code dp[26]}
 * (see {@code Strings.md}, section "Template 4: Ending-character table dp[26]").
 */
public class DistinctSubsequencesII {

    public static int distinctSubseqII(String s) {
        // TODO: implement using Ending-character table dp[26]
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("abc", 7, distinctSubseqII("abc"));
        check("aba", 6, distinctSubseqII("aba"));
        check("aaa", 3, distinctSubseqII("aaa"));
        check("lee", 5, distinctSubseqII("lee"));
        check("single char", 1, distinctSubseqII("a"));
        check("empty string", 0, distinctSubseqII(""));
    }
}
