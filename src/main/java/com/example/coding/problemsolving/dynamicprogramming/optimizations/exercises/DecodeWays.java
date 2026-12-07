package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises;

/**
 * Decode Ways
 *
 * <p>A message containing uppercase English letters ('A' to 'Z') can be encoded into digits using
 * the mapping 'A' -&gt; "1", 'B' -&gt; "2", ..., 'Z' -&gt; "26". Given a string {@code s} containing
 * only digits, return the total number of ways to decode it. Return {@code 0} if {@code s} is
 * null, empty, or cannot be decoded.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length() <= 100}</li>
 *   <li>{@code s} contains only digits {@code '0'..'9'}.</li>
 *   <li>The answer is guaranteed to fit in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code "12"} -&gt; {@code 2} ("AB" (1, 2) or "L" (12))</li>
 *   <li>{@code "226"} -&gt; {@code 3} ("BZ" (2, 26), "VF" (22, 6), "BBF" (2, 2, 6))</li>
 *   <li>{@code "06"} -&gt; {@code 0} (leading zero is invalid)</li>
 * </ul>
 *
 * <p>Technique practised: <b>Memoization</b> (Optimizations.md, Section 1).
 */
public class DecodeWays {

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
