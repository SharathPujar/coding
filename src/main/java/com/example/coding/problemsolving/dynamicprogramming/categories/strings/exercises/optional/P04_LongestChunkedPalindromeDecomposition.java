package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Longest Chunked Palindrome Decomposition
 *
 * You are given a string text. Split it into k non-empty substrings
 * (subtext_1, subtext_2, ..., subtext_k) such that:
 * - Their concatenation equals text.
 * - subtext_i == subtext_{k - i + 1} for all 1 <= i <= k.
 * Return the largest possible value of k. (The chunks themselves do not need to be
 * palindromes; the sequence of chunks reads the same forwards and backwards.)
 *
 * Constraints:
 * - 1 <= text.length() <= 1000
 * - text consists only of lowercase English characters.
 *
 * Examples:
 * Input:  text = "ghiabcdefhelloadamhelloabcdefghi"
 * Output: 7
 * Explanation: Matching shortest equal prefix/suffix pairs yields "ghi", "abcdef",
 * "hello", and middle "adam", for 7 chunks: (ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi).
 *
 * Input:  text = "merchant"
 * Output: 1
 * Explanation: No non-empty proper prefix equals its matching suffix ("m"!="t",
 * "me"!="nt", "mer"!="ant", "merc"!="hant"), so the whole string forms 1 chunk.
 *
 * Input:  text = "abcba"
 * Output: 5
 * Explanation: Outer characters match greedily ("a"=="a", then "b"=="b", leaving "c"),
 * giving 5 single-character chunks: (a)(b)(c)(b)(a).
 *
 * Technique: Template 3 — Substring DP (interval style)
 * (see Strings.md, section "Template 3: Substring DP (interval style)").
 */
public class P04_LongestChunkedPalindromeDecomposition {

    public static int longestDecomposition(String text) {
        // TODO: implement using Substring DP (interval style)
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("7 chunks", 7, longestDecomposition("ghiabcdefhelloadamhelloabcdefghi"));
        check("no matching ends", 1, longestDecomposition("merchant"));
        check("11 chunks", 11, longestDecomposition("antaprezatepzapreanta"));
        check("abcba", 5, longestDecomposition("abcba"));
        check("single char", 1, longestDecomposition("a"));
        check("two equal chars", 2, longestDecomposition("aa"));
        check("two different chars", 1, longestDecomposition("ab"));
    }
}
