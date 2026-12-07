package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Palindrome Partitioning II
 *
 * <p>Given a string {@code s}, partition {@code s} such that every substring of the partition
 * is a palindrome. Return the minimum cuts needed for a palindrome partitioning of {@code s}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length() <= 2000}</li>
 *   <li>{@code s} consists of lowercase English letters only.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "aab"
 *   Output: 1
 *   Explanation: "aab" is not a palindrome as a whole, and 1 cut splits it into
 *     "aa" | "b", where both substrings are palindromes.
 *
 *   Input:  s = "a"
 *   Output: 0
 *   Explanation: Single character "a" is already a palindrome, so 0 cuts are needed.
 * </pre>
 *
 * <p>Technique: Template 1 — Prefix DP with a split point (partitioning), reusing the
 * palindrome table from Template 3
 * (see {@code Strings.md}, section "Template 1: Prefix DP with a split point (partitioning)").
 */
public class PalindromePartitioningII {

    public static int minCut(String s) {
        // TODO: implement using Prefix DP with a split point and palindrome table
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("aab", 1, minCut("aab"));
        check("single char", 0, minCut("a"));
        check("two distinct chars", 1, minCut("ab"));
        check("already palindrome odd", 0, minCut("aba"));
        check("already palindrome even", 0, minCut("abccba"));
        check("a | aabaa", 1, minCut("aaabaa"));
        check("all distinct", 4, minCut("coder"));
        check("two pairs plus tail", 2, minCut("aabbc"));
    }
}
