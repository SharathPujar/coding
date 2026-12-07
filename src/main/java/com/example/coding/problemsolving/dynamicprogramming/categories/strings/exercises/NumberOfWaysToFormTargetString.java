package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises;

/**
 * Number of Ways to Form a Target String Given a Dictionary
 *
 * <p>You are given a list of strings of the same length {@code words} and a string {@code target}.
 * Form {@code target} from left to right: to form the {@code i}-th character of {@code target},
 * you may choose {@code words[x].charAt(k)} from any word {@code x} at column {@code k}, provided
 * {@code k} is strictly greater than all previously used column indices. Return the number of ways
 * to form {@code target} modulo {@code 1_000_000_007}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= words.length <= 1000}</li>
 *   <li>{@code 1 <= words[i].length <= 1000} (all strings in {@code words} have equal length)</li>
 *   <li>{@code 1 <= target.length() <= 1000}</li>
 *   <li>{@code words[i]} and {@code target} contain only lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  words = ["acca", "bbbb", "caca"], target = "aba"
 *   Output: 6
 *
 *   Input:  words = ["abba", "baab"], target = "bab"
 *   Output: 4
 * </pre>
 *
 * <p>Technique: Template 6 — Column-wise counting
 * (see {@code Strings.md}, section "Template 6: Column-wise counting").
 */
public class NumberOfWaysToFormTargetString {

    public static int numWays(String[] words, String target) {
        // TODO: implement using Column-wise counting DP
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", 6,
                numWays(new String[]{"acca", "bbbb", "caca"}, "aba"));
        check("example 2", 4,
                numWays(new String[]{"abba", "baab"}, "bab"));
        check("exact single word match", 1,
                numWays(new String[]{"abcd"}, "abcd"));
        check("target longer than columns", 0,
                numWays(new String[]{"abc"}, "abcd"));
        check("impossible character", 0,
                numWays(new String[]{"abc"}, "xyz"));
    }
}
