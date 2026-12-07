package com.example.coding.datastructures.arrays.slidingwindow.exercises.must;

/**
 * Practice Problem: Permutation in String
 *
 * <p>Given two strings {@code s1} and {@code s2}, return {@code true} if {@code s2} contains
 * a permutation (anagram) of {@code s1}, or {@code false} otherwise. In other words, return
 * {@code true} if one of {@code s1}'s permutations is a contiguous substring of {@code s2}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s1.length(), s2.length() <= 10^4}</li>
 *   <li>{@code s1} and {@code s2} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s1 = "ab", s2 = "eidbaooo"
 * Output: true
 * Explanation: Sliding a length-2 window across s2 reaches "ba" at indices 3..4,
 * whose character counts ({a:1, b:1}) match s1 ("ab").
 *
 * Input: s1 = "ab", s2 = "eidboaoo"
 * Output: false
 * Explanation: None of the length-2 windows ("ei", "id", "db", "bo", "oa", "ao", "oo")
 * match s1's counts; 'b' (index 3) and 'a' (index 5) are separated by 'o'.
 * </pre>
 *
 * <p>Technique: Fixed Size Sliding Window with character frequency tracking
 * (see {@code SlidingWindow.md} -> Patterns -> Fixed Size Sliding Window).
 */
public class PermutationInString {

    /**
     * Checks whether {@code s2} contains any permutation of {@code s1} as a substring.
     *
     * @param s1 the target string whose permutation is sought
     * @param s2 the string to search within
     * @return {@code true} if a permutation of {@code s1} appears in {@code s2}; {@code false} otherwise
     */
    public static boolean checkInclusion(String s1, String s2) {
        // TODO: Implement using a fixed-size sliding window of length s1.length() and frequency counts.
        return false;
    }

    public static void main(String[] args) {
        runTest("Permutation present", "ab", "eidbaooo", true);
        runTest("Characters not contiguous", "ab", "eidboaoo", false);
        runTest("Pattern longer than text", "abc", "ab", false);
        runTest("Single char match", "a", "a", true);
        runTest("Permutation at end", "adc", "dcda", true);
        runTest("Duplicate counts mismatch", "hello", "ooolleoooleh", false);
    }

    private static void runTest(String name, String s1, String s2, boolean expected) {
        boolean actual = checkInclusion(s1, s2);
        boolean passed = actual == expected;
        System.out.printf("[%s] %s | s1=\"%s\", s2=\"%s\" | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, s1, s2, expected, actual);
    }
}
