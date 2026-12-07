package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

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
 *   <li>
 *     Input: {@code s = "12"}<br>
 *     Output: {@code 2}<br>
 *     Explanation: {@code "12"} can be split into {@code "1, 2"} ({@code "AB"}) or taken together
 *     as {@code "12"} ({@code "L"}), yielding 2 valid decodings.
 *   </li>
 *   <li>
 *     Input: {@code s = "226"}<br>
 *     Output: {@code 3}<br>
 *     Explanation: {@code "226"} can be decoded in 3 ways: {@code "2, 2, 6"} ({@code "BBF"}),
 *     {@code "22, 6"} ({@code "VF"}), and {@code "2, 26"} ({@code "BZ"}).
 *   </li>
 *   <li>
 *     Input: {@code s = "06"}<br>
 *     Output: {@code 0}<br>
 *     Explanation: {@code '0'} has no single-digit letter mapping and {@code "06"} is not a valid
 *     two-digit code (10..26), so no valid decoding exists.
 *   </li>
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
