package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises;

/**
 * Count Sorted Vowel Strings
 *
 * <p>Given an integer {@code n}, return the number of strings of length {@code n}
 * that consist only of vowels ({@code a, e, i, o, u}) and are lexicographically sorted
 * (for every valid index {@code i}, {@code s[i] <= s[i + 1]}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 50</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>n = 1 -&gt; 5 ("a", "e", "i", "o", "u")</li>
 *   <li>n = 2 -&gt; 15 ("aa", "ae", "ai", "ao", "au", "ee", "ei", ..., "uu")</li>
 * </ul>
 *
 * <p>Technique: Combinatorics / Counting Dynamic Programming over vowel states
 * (see Math.md, section "### Medium" - Count Sorted Vowel Strings).
 */
public class CountSortedVowelStrings {

    /**
     * Counts lexicographically sorted strings of length n using the 5 vowels.
     *
     * @param n length of the strings
     * @return number of valid sorted vowel strings
     */
    public static int countVowelStrings(int n) {
        // TODO: implement using DP over ending vowel counts or combinatorics C(n + 4, 4)
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("length 1 (n=1)", 5, countVowelStrings(1));
        check("length 2 (n=2)", 15, countVowelStrings(2));
        check("length 3 (n=3)", 35, countVowelStrings(3));
        check("medium length (n=33)", 66045, countVowelStrings(33));
        check("max constraint (n=50)", 316251, countVowelStrings(50));
    }
}
