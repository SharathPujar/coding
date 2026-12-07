package com.example.coding.problemsolving.dynamicprogramming.categories.other.memoization.exercises.optional;

/**
 * Scramble String
 *
 * <p>We can scramble a string {@code s} to get a string {@code t} using the following algorithm:
 * <ol>
 *   <li>If the length of the string is 1, stop.</li>
 *   <li>If the length of the string is &gt; 1, do the following:
 *     <ul>
 *       <li>Split the string into two non-empty substrings at a random index, i.e., if the string
 *           is {@code s}, divide it into {@code x} and {@code y} where {@code s = x + y}.</li>
 *       <li>Randomly decide to swap the two substrings or to keep them in the same order, i.e.,
 *           after this step, {@code s} may become {@code x + y} or {@code y + x}.</li>
 *       <li>Apply step 1 recursively on each of the two substrings {@code x} and {@code y}.</li>
 *     </ul>
 *   </li>
 * </ol>
 * Given two strings {@code s1} and {@code s2} of the same length, return {@code true} if
 * {@code s2} is a scrambled string of {@code s1}, otherwise return {@code false}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code s1.length() == s2.length()}</li>
 *   <li>{@code 1 <= s1.length() <= 30}</li>
 *   <li>{@code s1} and {@code s2} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s1 = "great", s2 = "rgeat"
 * Output: true
 * Explanation: Split "great" into "gr" + "eat" (keep order). Swap "gr" into
 *              "rg" and keep "eat" unchanged to form "rg" + "eat" = "rgeat".
 *
 * Input: s1 = "abcde", s2 = "caebd"
 * Output: false
 * Explanation: No top-level split of "abcde" matches character multisets in "caebd":
 *              "a"/"e" aren't at the ends (1+4, 4+1), "ab" != "ca"/"bd" (2+3),
 *              and "de" != "bd"/"ca" (3+2).
 * </pre>
 *
 * <p>Technique: Top-down Memoization on substring pairs / index intervals (practises
 * {@code Memoization.md} section: {@code ### Hard}).
 */
public class ScrambleString {

    /**
     * Determines whether {@code s2} is a scrambled string of {@code s1}.
     *
     * @param s1 the original string
     * @param s2 the candidate scrambled string
     * @return {@code true} if {@code s2} is a scramble of {@code s1}, {@code false} otherwise
     */
    public static boolean isScramble(String s1, String s2) {
        // TODO: Implement using top-down memoization over substring states (e.g., (i1, i2, len) or (s1, s2)).
        return false;
    }

    private static void runTest(String name, String s1, String s2, boolean expected) {
        boolean actual = isScramble(s1, s2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%s, actual=%s%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Example 1: great -> rgeat", "great", "rgeat", true);
        runTest("Example 2: abcde -> caebd", "abcde", "caebd", false);
        runTest("Edge case: single matching char", "a", "a", true);
        runTest("Edge case: single different char", "a", "b", false);
        runTest("Two chars swapped", "ab", "ba", true);
        runTest("Three chars rotated", "abc", "bca", true);
        runTest("Four chars non-scramble", "abcd", "bdac", false);
        runTest("Four chars non-scramble 2", "abcd", "cadb", false);
    }
}
