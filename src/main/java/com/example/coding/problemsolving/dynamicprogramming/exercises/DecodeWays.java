package com.example.coding.problemsolving.dynamicprogramming.exercises;

/**
 * Decode Ways
 *
 * <p>A message containing letters from {@code A-Z} can be encoded into numbers using the mapping
 * {@code 'A' -> "1"}, {@code 'B' -> "2"}, ..., {@code 'Z' -> "26"}. Given a string {@code s}
 * containing only digits, return the total number of ways to decode it.
 *
 * <p>Using a DP array of size {@code n + 1}, {@code dp[0] = 1} naturally represents the empty
 * prefix (0 characters considered), while {@code dp[i]} represents the number of ways to decode the
 * first {@code i} characters.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= s.length &lt;= 100</li>
 *   <li>{@code s} contains only digits and may contain leading zeros.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: s = "12" -&gt; Output: 2 ("AB" or "L")</li>
 *   <li>Input: s = "226" -&gt; Output: 3 ("BZ", "VF", "BBF")</li>
 *   <li>Input: s = "06" -&gt; Output: 0</li>
 * </ul>
 *
 * <p>Technique: DP array sizing {@code n + 1} (empty prefix base case {@code dp[0]}) — see
 * {@code DynamicProgramming.md} section "Observations -&gt; 1. DP size - why n+1?".
 */
public class DecodeWays {

    public static int numDecodings(String s) {
        // TODO: Implement decode ways using an n+1 sized DP array
        return 0;
    }

    public static void main(String[] args) {
        check("12", 2);
        check("226", 3);
        check("06", 0);
        check("0", 0);
        check("10", 1);
        check("2101", 1);
    }

    private static void check(String s, int expected) {
        int actual = numDecodings(s);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | s=\"%s\" | expected=%d, actual=%d%n",
                status, s, expected, actual);
    }
}
