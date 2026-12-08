package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Count The Repetitions
 *
 * Define str = [s, n] as the string s concatenated n times.
 * String str2 can be obtained from str1 if we can remove some characters from
 * str1 such that it becomes str2 (i.e., str2 is a subsequence of str1).
 * Given s1, n1, s2, n2, return the maximum integer m such that
 * [ [s2, n2], m ] can be obtained from [s1, n1].
 *
 * Constraints:
 * - 1 <= s1.length(), s2.length() <= 100
 * - 1 <= n1, n2 <= 10^6
 * - s1 and s2 consist of lowercase English letters.
 *
 * Examples:
 * Input:  s1 = "acb", n1 = 4, s2 = "ab", n2 = 2
 * Output: 2
 * Explanation: str1 = "acbacbacbacb" yields 4 copies of s2 = "ab" (dropping each 'c').
 * Since [s2, 2] = "abab" uses 2 copies of "ab", at most 4 / 2 = 2 repetitions fit.
 *
 * Input:  s1 = "acb", n1 = 1, s2 = "acb", n2 = 1
 * Output: 1
 * Explanation: str1 = "acb" matches [s2, 1] = "acb" exactly once, so m = 1.
 *
 * Technique: Template 7 — Simulation with cycle detection
 * (see Strings.md, section "Template 7: Simulation with cycle detection").
 */
public class P10_CountTheRepetitions {

    public static int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        // TODO: implement using Simulation with cycle detection
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("acb*4 vs ab*2", 2, getMaxRepetitions("acb", 4, "ab", 2));
        check("exact single copy", 1, getMaxRepetitions("acb", 1, "acb", 1));
        check("carryover across copies", 2, getMaxRepetitions("aba", 2, "ab", 1));
        check("missing character", 0, getMaxRepetitions("abc", 5, "abd", 1));
        check("repeated single letter", 4, getMaxRepetitions("aaa", 3, "aa", 1));
    }
}
