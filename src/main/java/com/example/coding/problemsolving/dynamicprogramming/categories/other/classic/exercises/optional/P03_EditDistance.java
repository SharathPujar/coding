package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

/**
 * Edit Distance
 *
 * Given two strings word1 and word2, return the minimum number of operations
 * required to convert word1 to word2. You have three operations permitted on a word:
 * insert a character, delete a character, or replace a character.
 *
 * Constraints:
 * - 0 <= word1.length, word2.length <= 500
 * - word1 and word2 consist of lowercase English letters.
 *
 * Examples:
 * - Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation: Replace 'h' with 'r' ("horse" -> "rorse"), delete 'r' ("rorse" -> "rose"), and delete 'e' ("rose" -> "ros") in 3 operations.
 * - Input: word1 = "intention", word2 = "execution"
 * Output: 5
 * Explanation: Keep the trailing "tion" and convert "inten" to "execu" in 5 operations: delete 't' ("inention"), replace 'i'->'e', 'n'->'x', 'n'->'c' ("exection"), and insert 'u' ("execution").
 *
 * Technique: Two-string alignment DP
 * (Classic.md - "Longest Common Subsequence").
 */
public class P03_EditDistance {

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
