package com.example.coding.datastructures.stacks.exercises.must;

import java.util.Objects;

/**
 * Decode String.
 *
 * <p>Given an encoded string {@code s}, return its decoded string. The encoding rule is
 * {@code k[encoded_string]}, where the {@code encoded_string} inside the square brackets is
 * repeated exactly {@code k} times. Nested brackets are allowed, and {@code k} is guaranteed to be
 * a positive integer.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length <= 30}</li>
 *   <li>{@code s} consists of lowercase English letters, digits, and square brackets {@code '['}, {@code ']'}</li>
 *   <li>{@code k} is in the range {@code [1, 300]}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  s = "3[a]2[bc]"
 * Output: "aaabcbc"
 * Explanation: "3[a]" expands to "aaa" and "2[bc]" expands to "bcbc"; concatenating them gives "aaabcbc".
 *
 * Input:  s = "3[a2[c]]"
 * Output: "accaccacc"
 * Explanation: Inner "2[c]" expands to "cc", so "a2[c]" becomes "acc"; repeating "acc" 3 times gives "accaccacc".
 * </pre>
 *
 * <p>Technique: Expression evaluation (Stacks.md -> Patterns -> Expression evaluation).
 */
public class DecodeString {

    /**
     * Decodes a bracket-encoded string using stacks to track counts and partial strings.
     *
     * @param s the encoded input string
     * @return the decoded string
     */
    public static String decodeString(String s) {
        // TODO: Implement nested expression decoding using stack(s).
        return "";
    }

    public static void main(String[] args) {
        runTest("Sequential groups", "3[a]2[bc]", "aaabcbc");
        runTest("Nested brackets", "3[a2[c]]", "accaccacc");
        runTest("Mixed literals and brackets", "2[abc]3[cd]ef", "abcabccdcdcdef");
        runTest("Plain text without brackets (edge case)", "abcdef", "abcdef");
        runTest("Empty string (edge case)", "", "");
        runTest("Multi-digit repeat count", "10[a]", "aaaaaaaaaa");
        runTest("Nested with inner prefix and suffix", "2[a2[b]c]", "abbcabbc");
    }

    private static void runTest(String name, String input, String expected) {
        String actual = decodeString(input);
        boolean pass = Objects.equals(actual, expected);
        System.out.printf("[%s] %s | input=\"%s\" | expected=\"%s\" | actual=\"%s\"%n",
                pass ? "PASS" : "FAIL", name, input, expected, actual);
    }
}
