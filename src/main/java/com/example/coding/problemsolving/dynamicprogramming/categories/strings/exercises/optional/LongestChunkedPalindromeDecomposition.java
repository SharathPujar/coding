package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Longest Chunked Palindrome Decomposition
 *
 * <p>You are given a string {@code text}. Split it into {@code k} non-empty substrings
 * {@code (subtext_1, subtext_2, ..., subtext_k)} such that:
 * <ul>
 *   <li>Their concatenation equals {@code text}.</li>
 *   <li>{@code subtext_i == subtext_{k - i + 1}} for all {@code 1 <= i <= k}.</li>
 * </ul>
 * Return the largest possible value of {@code k}. (The chunks themselves do not need to be
 * palindromes; the sequence of chunks reads the same forwards and backwards.)
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= text.length() <= 1000}</li>
 *   <li>{@code text} consists only of lowercase English characters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  text = "ghiabcdefhelloadamhelloabcdefghi"
 *   Output: 7
 *   Explanation: Matching shortest equal prefix/suffix pairs yields "ghi", "abcdef",
 *     "hello", and middle "adam", for 7 chunks: (ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi).
 *
 *   Input:  text = "merchant"
 *   Output: 1
 *   Explanation: No non-empty proper prefix equals its matching suffix ("m"!="t",
 *     "me"!="nt", "mer"!="ant", "merc"!="hant"), so the whole string forms 1 chunk.
 *
 *   Input:  text = "abcba"
 *   Output: 5
 *   Explanation: Outer characters match greedily ("a"=="a", then "b"=="b", leaving "c"),
 *     giving 5 single-character chunks: (a)(b)(c)(b)(a).
 * </pre>
 *
 * <p>Technique: Template 3 — Substring DP (interval style)
 * (see {@code Strings.md}, section "Template 3: Substring DP (interval style)").
 */
public class LongestChunkedPalindromeDecomposition {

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
