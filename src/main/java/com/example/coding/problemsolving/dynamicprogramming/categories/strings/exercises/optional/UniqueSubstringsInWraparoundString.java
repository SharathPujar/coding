package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Unique Substrings in a Wraparound String
 *
 * <p>Consider the infinite wraparound string {@code base} of {@code "abcdefghijklmnopqrstuvwxyz"},
 * i.e. {@code "...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd..."}.
 * Given a string {@code p}, return the number of unique non-empty substrings of {@code p} that
 * appear in {@code base}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= p.length() <= 10^5}</li>
 *   <li>{@code p} consists of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  p = "zab"
 *   Output: 6
 *   Explanation: Since 'z'->'a'->'b' wraps consecutively in base, all 6 non-empty
 *     substrings ("z", "a", "b", "za", "ab", "zab") appear in base (dp['z']=1, dp['a']=2, dp['b']=3).
 *
 *   Input:  p = "cac"
 *   Output: 2
 *   Explanation: Neither "ca" nor "ac" is consecutive in base, so only single characters
 *     appear: "c" and "a" (the trailing "c" is a duplicate), giving 2.
 * </pre>
 *
 * <p>Technique: Template 4 — Ending-character table {@code dp[26]}
 * (see {@code Strings.md}, section "Template 4: Ending-character table dp[26]").
 */
public class UniqueSubstringsInWraparoundString {

    public static int findSubstringInWraparoundString(String p) {
        // TODO: implement using Ending-character table dp[26]
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single char", 1, findSubstringInWraparoundString("a"));
        check("cac", 2, findSubstringInWraparoundString("cac"));
        check("wraparound zab", 6, findSubstringInWraparoundString("zab"));
        check("zaba deduplicates a", 6, findSubstringInWraparoundString("zaba"));
        check("repeated abc", 6, findSubstringInWraparoundString("abcabc"));
        check("empty string", 0, findSubstringInWraparoundString(""));
    }
}
