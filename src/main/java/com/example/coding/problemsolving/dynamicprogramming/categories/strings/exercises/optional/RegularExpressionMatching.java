package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Regular Expression Matching
 *
 * <p>Given an input string {@code s} and a pattern {@code p}, implement regular expression
 * matching with support for {@code '.'} and {@code '*'} where:
 * <ul>
 *   <li>{@code '.'} matches any single character.</li>
 *   <li>{@code '*'} matches zero or more of the preceding element.</li>
 * </ul>
 * The matching must cover the entire input string {@code s} (not partial).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length(), p.length() <= 20}</li>
 *   <li>{@code '*'} is guaranteed to have a valid preceding character.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "aa", p = "a"
 *   Output: false
 *   Explanation: Pattern "a" has no '*' and matches only a single 'a' (length 1), so it
 *     cannot match the entire 2-character string "aa".
 *
 *   Input:  s = "aa", p = "a*"
 *   Output: true
 *   Explanation: '*' matches zero or more of the preceding 'a'; choosing 2 repetitions of
 *     'a' covers "aa".
 *
 *   Input:  s = "ab", p = ".*"
 *   Output: true
 *   Explanation: ".*" matches zero or more of '.' (any character); two occurrences match
 *     'a' followed by 'b'.
 * </pre>
 *
 * <p>Technique: Template 2 — Two-string prefix DP
 * (see {@code Strings.md}, section "Template 2: Two-string prefix DP").
 */
public class RegularExpressionMatching {

    public static boolean isMatch(String s, String p) {
        // TODO: implement using Two-string prefix DP
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("no star mismatch", false, isMatch("aa", "a"));
        check("a* matches aa", true, isMatch("aa", "a*"));
        check(".* matches ab", true, isMatch("ab", ".*"));
        check("zero copies prefix", true, isMatch("aab", "c*a*b"));
        check("mississippi mismatch", false, isMatch("mississippi", "mis*is*p*."));
        check("empty string star pattern", true, isMatch("", "a*b*"));
        check("both empty", true, isMatch("", ""));
        check("non-empty with empty pattern", false, isMatch("a", ""));
    }
}
