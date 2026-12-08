package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Decode Ways
 *
 * A message containing uppercase English letters ('A' to 'Z') can be encoded into digits using
 * the mapping 'A' -> "1", 'B' -> "2", ..., 'Z' -> "26". Given a string s containing
 * only digits, return the total number of ways to decode it. Return 0 if s is
 * null, empty, or cannot be decoded.
 *
 * Constraints:
 * - 0 <= s.length() <= 100
 * - s contains only digits '0'..'9'.
 * - The answer is guaranteed to fit in a 32-bit signed integer.
 *
 * Examples:
 * -
 * Input: s = "12"
 * Output: 2
 * Explanation: "12" can be split into "1, 2" ("AB") or taken together
 * as "12" ("L"), yielding 2 valid decodings.
 *
 * -
 * Input: s = "226"
 * Output: 3
 * Explanation: "226" can be decoded in 3 ways: "2, 2, 6" ("BBF"),
 * "22, 6" ("VF"), and "2, 26" ("BZ").
 *
 * -
 * Input: s = "06"
 * Output: 0
 * Explanation: '0' has no single-digit letter mapping and "06" is not a valid
 * two-digit code (10..26), so no valid decoding exists.
 *
 * Technique practised: Memoization (Optimizations.md, Section 1).
 */
public class P01_DecodeWays {

    /**
     * Returns the number of ways to decode the given digit string.
     *
     * @param s the encoded digit string
     * @return number of valid decodings
     */
    public static int numDecodings(String s) {
        // TODO: Implement using top-down recursion with memoization.
        return 0;
    }

    private static void check(String name, String s, int expected) {
        int actual = numDecodings(s);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("two ways", "12", 2);
        check("three ways", "226", 3);
        check("leading zero", "06", 0);
        check("single zero", "0", 0);
        check("ten", "10", 1);
        check("twenty seven", "27", 1);
        check("with embedded zero", "11106", 2);
        check("all ones", "1111", 5);
        check("empty string", "", 0);
    }
}
