package com.example.coding.datastructures.arrays.slidingwindow.exercises.must;

/**
 * Practice Problem: Permutation in String
 *
 * Given two strings s1 and s2, return true if s2 contains
 * a permutation (anagram) of s1, or false otherwise. In other words, return
 * true if one of s1's permutations is a contiguous substring of s2.
 *
 * Constraints:
 * - 1 <= s1.length(), s2.length() <= 10^4
 * - s1 and s2 consist of lowercase English letters.
 *
 * Examples:
 * Input: s1 = "ab", s2 = "eidbaooo"
 * Output: true
 * Explanation: Sliding a length-2 window across s2 reaches "ba" at indices 3..4,
 * whose character counts ({a:1, b:1}) match s1 ("ab").
 *
 * Input: s1 = "ab", s2 = "eidboaoo"
 * Output: false
 * Explanation: None of the length-2 windows ("ei", "id", "db", "bo", "oa", "ao", "oo")
 * match s1's counts; 'b' (index 3) and 'a' (index 5) are separated by 'o'.
 *
 * Technique: Fixed Size Sliding Window with character frequency tracking
 * (see SlidingWindow.md -> Patterns -> Fixed Size Sliding Window).
 */
public class P01_PermutationInString {

    /**
     * Checks whether s2 contains any permutation of s1 as a substring.
     *
     * @param s1 the target string whose permutation is sought
     * @param s2 the string to search within
     * @return true if a permutation of s1 appears in s2; false otherwise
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
