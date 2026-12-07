package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises.optional;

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
 * <pre>
 * Input: n = 1
 * Output: 5
 * Explanation: The 5 sorted vowel strings of length 1 are "a", "e", "i", "o", "u"
 * (C(1 + 4, 4) = 5).
 *
 * Input: n = 2
 * Output: 15
 * Explanation: Starting with 'a' gives 5 strings ("aa".."au"), 'e' gives 4 ("ee".."eu"),
 * 'i' gives 3 ("ii".."iu"), 'o' gives 2 ("oo", "ou"), and 'u' gives 1 ("uu"):
 * 5 + 4 + 3 + 2 + 1 = 15 (C(2 + 4, 4) = 15).
 * </pre>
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
