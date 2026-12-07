package com.example.coding.datastructures.stacks.monotonicstack.exercises.optional;

import java.util.Objects;

/**
 * Remove Duplicate Letters
 *
 * <p>Given a string {@code s} of lowercase English letters, remove duplicate letters so that every
 * letter appears once and only once. You must make sure your result is the smallest in
 * lexicographical order among all possible results.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length <= 10^4}</li>
 *   <li>{@code s} consists of lowercase English letters</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "bcabc"
 * Output: "abc"
 * Explanation: Stack builds "bc", then 'a' pops 'c' and 'b' (both appear again later) to leave ['a'];
 *              appending the later 'b' and 'c' yields the smallest unique subsequence "abc".
 *
 * Input: s = "cbacdcbc"
 * Output: "acdb"
 * Explanation: 'a' pops earlier 'c' and 'b' (both recur later), then 'c' and 'd' are pushed ("acd");
 *              at the second 'b', 'd' has no later occurrence so 'd' stays, giving "acdb".
 * </pre>
 *
 * <p>Technique: Monotonic Increasing Stack + Greedy — greedily pop a larger character from the
 * stack when a smaller unvisited character arrives, provided the popped character still appears
 * later in the string
 * (see MonotonicStack.md section: "Patterns > with Greedy").
 */
public class RemoveDuplicateLetters {

    /**
     * Returns the lexicographically smallest subsequence containing each distinct letter of s once.
     *
     * @param s input string of lowercase letters
     * @return deduplicated lexicographically smallest string
     */
    public static String removeDuplicateLetters(String s) {
        // TODO: Implement using a monotonic increasing stack, last-occurrence tracking, and greedy pops.
        return "";
    }

    private static void check(String name, String actual, String expected) {
        boolean pass = Objects.equals(actual, expected);
        System.out.printf("%s: %s (expected=\"%s\", actual=\"%s\")%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("example 1", removeDuplicateLetters("bcabc"), "abc");
        check("example 2", removeDuplicateLetters("cbacdcbc"), "acdb");
        check("skip already included", removeDuplicateLetters("abacb"), "abc");
        check("mixed last occurrences", removeDuplicateLetters("cdadabcc"), "adbc");
        check("all identical", removeDuplicateLetters("aaaa"), "a");
        check("empty string", removeDuplicateLetters(""), "");
    }
}
