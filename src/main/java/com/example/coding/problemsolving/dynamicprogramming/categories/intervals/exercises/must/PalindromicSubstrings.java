package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.must;

/**
 * Palindromic Substrings
 *
 * <p>Given a string {@code s}, return the number of palindromic substrings in it. A string is a
 * palindrome when it reads the same backward as forward. A substring is a contiguous sequence of
 * characters within the string.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length &lt;= 1000</li>
 *   <li>{@code s} consists of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "abc"
 * Output: 3
 * Explanation: The 3 single-character substrings ("a", "b", "c") are palindromes;
 *   no longer substring ("ab", "bc", "abc") reads the same backward.
 *
 * Input: s = "aaa"
 * Output: 6
 * Explanation: All 6 contiguous substrings are palindromes: three length-1 ("a", "a", "a"),
 *   two length-2 ("aa", "aa"), and one length-3 ("aaa").
 * </pre>
 *
 * <p>Technique: Non-Merging Intervals — Shrink the Ends (boolean DP table over {@code [i, j]}
 * checking endpoints and inner interval {@code dp[i + 1][j - 1]}, see {@code Intervals.md} ->
 * "Non-Merging Intervals / Palindromic Substrings").
 */
public class PalindromicSubstrings {

    public static int countSubstrings(String s) {
        // TODO: Implement using Non-Merging Interval DP (shrink the ends).
        return 0;
    }

    private static void check(String name, String s, int expected) {
        int actual = countSubstrings(s);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | input=\"" + s + "\""
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("distinct chars", "abc", 3);
        check("all same chars", "aaa", 6);
        check("single char", "a", 1);
        check("even palindrome", "abba", 6);
        check("odd palindrome", "racecar", 10);
        check("empty string", "", 0);
    }
}
