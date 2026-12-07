package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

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
 *   <li>
 *     Input: {@code word1 = "horse", word2 = "ros"}<br>
 *     Output: {@code 3}<br>
 *     Explanation: Convert {@code "horse"} -&gt; {@code "rorse"} (replace 'h' with 'r') -&gt; {@code "rose"}
 *     (delete 'r') -&gt; {@code "ros"} (delete 'e'), requiring 3 operations.
 *   </li>
 *   <li>
 *     Input: {@code word1 = "intention", word2 = "execution"}<br>
 *     Output: {@code 5}<br>
 *     Explanation: Keep suffix {@code "tion"} and convert {@code "inten"} to {@code "execu"} in 5 operations:
 *     {@code "intention"} -&gt; {@code "inention"} (delete 't') -&gt; {@code "enention"} ('i' -&gt; 'e')
 *     -&gt; {@code "exention"} ('n' -&gt; 'x') -&gt; {@code "exection"} ('n' -&gt; 'c') -&gt; {@code "execution"} (insert 'u').
 *   </li>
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
