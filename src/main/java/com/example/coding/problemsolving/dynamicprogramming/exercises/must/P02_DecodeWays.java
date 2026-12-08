package com.example.coding.problemsolving.dynamicprogramming.exercises.must;

/**
 * Decode Ways
 *
 * A message containing letters from A-Z can be encoded into numbers using the mapping
 * 'A' -> "1", 'B' -> "2", ..., 'Z' -> "26". Given a string s
 * containing only digits, return the total number of ways to decode it.
 *
 * Using a DP array of size n + 1, dp[0] = 1 naturally represents the empty
 * prefix (0 characters considered), while dp[i] represents the number of ways to decode the
 * first i characters.
 *
 * Constraints:
 * - 1 <= s.length <= 100
 * - s contains only digits and may contain leading zeros.
 *
 * Examples:
 * Input: s = "12"
 * Output: 2
 * Explanation: With dp[0] = 1 and dp[1] = 1 ('1' -> "A"), index 2 pairs "12" -> "L" and
 * extends '2' -> "B", giving dp[2] = dp[1] + dp[0] = 2 ("AB" and "L").
 *
 * Input: s = "226"
 * Output: 3
 * Explanation: dp[1] = 1 ("B"), dp[2] = dp[1] + dp[0] = 2 ("BB", "V" from "22"), and
 * dp[3] = dp[2] + dp[1] = 3 ("BBF", "VF", and "BZ" from "2" + "26").
 *
 * Input: s = "06"
 * Output: 0
 * Explanation: Leading '0' at index 0 has no valid mapping (1..26), so dp[1] = 0 and "06"
 * is not a valid two-digit code for 'F' ("6"), leaving dp[2] = 0.
 *
 * Technique: DP array sizing n + 1 (empty prefix base case dp[0]) — see
 * DynamicProgramming.md section "Observations -> 1. DP size - why n+1?".
 */
public class P02_DecodeWays {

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
