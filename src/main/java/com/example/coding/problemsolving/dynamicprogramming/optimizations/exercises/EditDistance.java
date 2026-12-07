package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises;

/**
 * Edit Distance
 *
 * <p>Given two strings {@code word1} and {@code word2}, return the minimum number of operations
 * required to convert {@code word1} into {@code word2}. You may insert, delete, or replace a
 * single character in one operation.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= word1.length(), word2.length() <= 1000}</li>
 *   <li>Strings consist of lowercase English letters.</li>
 *   <li>Target space complexity: {@code O(min(m, n))} using rolling arrays.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code word1 = "horse", word2 = "ros"} -&gt; {@code 3}</li>
 *   <li>{@code word1 = "intention", word2 = "execution"} -&gt; {@code 5}</li>
 * </ul>
 *
 * <p>Technique practised: <b>Space Optimization using Rolling Arrays</b> (Optimizations.md, Section 3).
 */
public class EditDistance {

    /**
     * Computes the minimum Levenshtein edit distance between {@code word1} and {@code word2}.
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
