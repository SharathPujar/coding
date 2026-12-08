package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Edit Distance
 *
 * Given two strings word1 and word2, return the minimum number of operations
 * required to convert word1 into word2. You may insert, delete, or replace a
 * single character in one operation.
 *
 * Constraints:
 * - 0 <= word1.length(), word2.length() <= 1000
 * - Strings consist of lowercase English letters.
 * - Target space complexity: O(min(m, n)) using rolling arrays.
 *
 * Examples:
 * -
 * Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation: Convert "horse" -> "rorse" (replace 'h' with 'r') -> "rose"
 * (delete 'r') -> "ros" (delete 'e'), requiring 3 operations.
 *
 * -
 * Input: word1 = "intention", word2 = "execution"
 * Output: 5
 * Explanation: Keep suffix "tion" and convert "inten" to "execu" in 5 operations:
 * "intention" -> "inention" (delete 't') -> "enention" ('i' -> 'e')
 * -> "exention" ('n' -> 'x') -> "exection" ('n' -> 'c') -> "execution" (insert 'u').
 *
 * Technique practised: Space Optimization using Rolling Arrays (Optimizations.md, Section 3).
 */
public class P03_EditDistance {

    /**
     * Computes the minimum Levenshtein edit distance between word1 and word2.
     *
     * @param word1 source string
     * @param word2 target string
     * @return minimum number of edits
     */
    public static int minDistance(String word1, String word2) {
        // TODO: Implement using space-optimized rolling arrays in O(min(m, n)) space.
        return 0;
    }

    private static void check(String name, String word1, String word2, int expected) {
        int actual = minDistance(word1, word2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("both empty", "", "", 0);
        check("empty to non-empty", "", "abc", 3);
        check("non-empty to empty", "abc", "", 3);
        check("identical strings", "coding", "coding", 0);
        check("horse to ros", "horse", "ros", 3);
        check("intention to execution", "intention", "execution", 5);
        check("kitten to sitting", "kitten", "sitting", 3);
    }
}
