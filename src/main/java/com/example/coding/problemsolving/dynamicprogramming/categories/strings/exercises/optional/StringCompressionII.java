package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * String Compression II
 *
 * <p>Run-length encoding compresses a string by replacing consecutive identical characters
 * (repeated 2 or more times) with the character followed by the count (e.g., {@code "aaabcccd"}
 * becomes {@code "a3bc3d"}). Given a string {@code s} and an integer {@code k}, you may delete
 * at most {@code k} characters from {@code s} such that the run-length encoded version of
 * {@code s} has minimum length. Return that minimum length.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length() <= 100}</li>
 *   <li>{@code 0 <= k <= s.length()}</li>
 *   <li>{@code s} contains only lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "aaabcccd", k = 2
 *   Output: 4
 *   Explanation: Deleting 'b' (index 3) and 'd' (index 7) leaves "aaaccc", which encodes
 *     to "a3c3" of length 4 (vs. "a3bc3d", length 6, with 0 deletions).
 *
 *   Input:  s = "aabbaa", k = 2
 *   Output: 2
 *   Explanation: Deleting both 'b's (indices 2 and 3) merges the two "aa" runs into
 *     "aaaa", which encodes to "a4" of length 2.
 * </pre>
 *
 * <p>Technique: Template 5 — Position x budget {@code dp[i][k]}
 * (see {@code Strings.md}, section "Template 5: Position x budget dp[i][k]").
 */
public class StringCompressionII {

    public static int getLengthOfOptimalCompression(String s, int k) {
        // TODO: implement using Position x budget dp[i][k]
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("aaabcccd k=2", 4, getLengthOfOptimalCompression("aaabcccd", 2));
        check("aabbaa k=2", 2, getLengthOfOptimalCompression("aabbaa", 2));
        check("eleven a's k=0", 3, getLengthOfOptimalCompression("aaaaaaaaaaa", 0));
        check("delete single char", 0, getLengthOfOptimalCompression("a", 1));
        check("all distinct k=0", 3, getLengthOfOptimalCompression("abc", 0));
        check("delete all chars", 0, getLengthOfOptimalCompression("abc", 3));
    }
}
