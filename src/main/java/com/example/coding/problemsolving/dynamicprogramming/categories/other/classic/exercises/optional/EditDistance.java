package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

/**
 * Edit Distance
 *
 * <p>Given two strings {@code word1} and {@code word2}, return the minimum number of operations
 * required to convert {@code word1} to {@code word2}. You have three operations permitted on a word:
 * insert a character, delete a character, or replace a character.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= word1.length, word2.length &lt;= 500</li>
 *   <li>{@code word1} and {@code word2} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: word1 = "horse", word2 = "ros"<br>
 *       Output: 3<br>
 *       Explanation: Replace 'h' with 'r' ("horse" -&gt; "rorse"), delete 'r' ("rorse" -&gt; "rose"), and delete 'e' ("rose" -&gt; "ros") in 3 operations.</li>
 *   <li>Input: word1 = "intention", word2 = "execution"<br>
 *       Output: 5<br>
 *       Explanation: Keep the trailing "tion" and convert "inten" to "execu" in 5 operations: delete 't' ("inention"), replace 'i'-&gt;'e', 'n'-&gt;'x', 'n'-&gt;'c' ("exection"), and insert 'u' ("execution").</li>
 * </ul>
 *
 * <p>Technique: Two-string alignment DP
 * (Classic.md - "Longest Common Subsequence").
 */
public class EditDistance {

    public static int minDistance(String word1, String word2) {
        // TODO: Implement Levenshtein Edit Distance using 2D DP
        return 0;
    }

    public static void main(String[] args) {
        runTest("horse to ros", "horse", "ros", 3);
        runTest("intention to execution", "intention", "execution", 5);
        runTest("Empty source string", "", "abc", 3);
        runTest("Empty target string", "abc", "", 3);
        runTest("Already equal", "abc", "abc", 0);
    }

    private static void runTest(String name, String word1, String word2, int expected) {
        int actual = minDistance(word1, word2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | word1=\"%s\", word2=\"%s\" | expected=%d | actual=%d%n",
                status, name, word1, word2, expected, actual);
    }
}
