package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.optional;

/**
 * Edit Distance
 *
 * <p>Given two strings {@code word1} and {@code word2}, return the minimum number of operations
 * required to convert {@code word1} to {@code word2}. You have three operations permitted on a
 * word: insert a character, delete a character, or replace a character.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= word1.length(), word2.length() <= 500}</li>
 *   <li>{@code word1} and {@code word2} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  word1 = "horse", word2 = "ros"
 *   Output: 3
 *   Explanation: "horse" -> "rorse" (replace 'h' with 'r') -> "rose" (delete 'r') ->
 *     "ros" (delete 'e'). Fewer than 3 edits is impossible since LCS("horse", "ros") is 2.
 *
 *   Input:  word1 = "intention", word2 = "execution"
 *   Output: 5
 *   Explanation: Aligning 'e' and suffix "tion" leaves 5 edits: "intention" -> "inention"
 *     (delete 't') -> "enention" ('i'->'e') -> "exention" ('n'->'x') -> "exection" ('n'->'c')
 *     -> "execution" (insert 'u').
 * </pre>
 *
 * <p>Technique: Template 2 — Two-string prefix DP
 * (see {@code Strings.md}, section "Template 2: Two-string prefix DP").
 */
public class EditDistance {

    public static int minDistance(String word1, String word2) {
        // TODO: implement using Two-string prefix DP
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("horse to ros", 3, minDistance("horse", "ros"));
        check("intention to execution", 5, minDistance("intention", "execution"));
        check("both empty", 0, minDistance("", ""));
        check("first empty", 3, minDistance("", "abc"));
        check("second empty", 3, minDistance("abc", ""));
        check("identical", 0, minDistance("abc", "abc"));
        check("single replace", 1, minDistance("a", "b"));
    }
}
