package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises;

/**
 * Count Different Palindromic Subsequences
 *
 * <p>Given a string {@code s}, return the number of different non-empty palindromic subsequences
 * in {@code s}. Since the answer may be very large, return it modulo {@code 1_000_000_007}.
 * Two sequences are different if they differ in length or at some character position.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length() <= 1000}</li>
 *   <li>{@code s[i]} is in {@code {'a', 'b', 'c', 'd'}} (or lowercase English letters).</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "bccb"
 *   Output: 6  ("b", "c", "bb", "cc", "bcb", "bccb")
 *
 *   Input:  s = "aaa"
 *   Output: 3  ("a", "aa", "aaa")
 * </pre>
 *
 * <p>Technique: Template 3 — Substring DP (interval style, distinct count with lo/hi)
 * (see {@code Strings.md}, section "Template 3: Substring DP (interval style)").
 */
public class CountDifferentPalindromicSubsequences {

    public static int countPalindromicSubsequences(String s) {
        // TODO: implement using Substring DP (interval style, distinct count)
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("bccb", 6, countPalindromicSubsequences("bccb"));
        check("aa", 2, countPalindromicSubsequences("aa"));
        check("aaa", 3, countPalindromicSubsequences("aaa"));
        check("aaaa", 4, countPalindromicSubsequences("aaaa"));
        check("single char", 1, countPalindromicSubsequences("a"));
        check("all distinct", 4, countPalindromicSubsequences("abcd"));
        check("aba", 4, countPalindromicSubsequences("aba"));
        check("abca", 6, countPalindromicSubsequences("abca"));
        check("abac", 5, countPalindromicSubsequences("abac"));
    }
}
