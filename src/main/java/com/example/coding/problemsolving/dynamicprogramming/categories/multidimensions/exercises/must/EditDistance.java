package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.must;

/**
 * Edit Distance.
 *
 * <p>Given two strings {@code word1} and {@code word2}, return the minimum number of operations
 * required to convert {@code word1} to {@code word2}. You have the following three operations
 * permitted on a word:
 * <ul>
 *   <li>Insert a character</li>
 *   <li>Delete a character</li>
 *   <li>Replace a character</li>
 * </ul>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= word1.length(), word2.length() <= 500}</li>
 *   <li>{@code word1} and {@code word2} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation: horse -> rorse (replace 'h' at index 0 with 'r'), rorse -> rose (delete 'r' at index 2),
 *              rose -> ros (delete 'e' at index 4), totaling 3 operations.
 *
 * Input: word1 = "intention", word2 = "execution"
 * Output: 5
 * Explanation: intention -> inention (delete 't'), inention -> enention (replace 'i' with 'e'),
 *              enention -> exention (replace 'n' with 'x'), exention -> exection (replace 'n' with 'c'),
 *              exection -> execution (insert 'u' before "tion"), totaling 5 operations.
 * </pre>
 *
 * <p>Technique practised: 2D DP over pairs of string indices (MultiDimensions.md -
 * "Longest Common Subsequence (2D DP Example)").
 */
public class EditDistance {

    /**
     * Returns the minimum edit distance to transform {@code word1} into {@code word2}.
     *
     * @param word1 source string
     * @param word2 target string
     * @return minimum number of single-character insert, delete, or replace operations
     */
    public static int minDistance(String word1, String word2) {
        // TODO: Implement 2D DP where dp[i][j] is the edit distance between word1[0..i-1] and word2[0..j-1].
        return 0;
    }

    public static void main(String[] args) {
        check("horse to ros", "horse", "ros", 3);
        check("intention to execution", "intention", "execution", 5);
        check("both empty", "", "", 0);
        check("insert all", "", "abc", 3);
        check("delete all", "abc", "", 3);
        check("identical", "abc", "abc", 0);
        check("single replace", "a", "b", 1);
    }

    private static void check(String name, String word1, String word2, int expected) {
        int actual = minDistance(word1, word2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
