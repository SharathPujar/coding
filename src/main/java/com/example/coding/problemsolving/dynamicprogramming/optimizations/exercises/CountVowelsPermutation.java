package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises;

/**
 * Count Vowels Permutation (Large N)
 *
 * <p>Given a non-negative integer {@code n}, return how many strings of length {@code n} can be
 * formed consisting only of lowercase vowels ({@code 'a', 'e', 'i', 'o', 'u'}) under the rules:
 * <ul>
 *   <li>{@code 'a'} may only be followed by {@code 'e'}</li>
 *   <li>{@code 'e'} may only be followed by {@code 'a'} or {@code 'i'}</li>
 *   <li>{@code 'i'} may not be followed by another {@code 'i'}</li>
 *   <li>{@code 'o'} may only be followed by {@code 'i'} or {@code 'u'}</li>
 *   <li>{@code 'u'} may only be followed by {@code 'a'}</li>
 * </ul>
 * Return the answer modulo {@code 1_000_000_007}. Return {@code 0} when {@code n == 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 10^{12}}</li>
 *   <li>Target time complexity: {@code O(log n)} using {@code 5 x 5} matrix exponentiation.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code n = 1} -&gt; {@code 5}</li>
 *   <li>{@code n = 2} -&gt; {@code 10}</li>
 *   <li>{@code n = 5} -&gt; {@code 68}</li>
 * </ul>
 *
 * <p>Technique practised: <b>Matrix Exponentiation</b> (Optimizations.md, Section 13).
 */
public class CountVowelsPermutation {

    /**
     * Counts valid vowel strings of length {@code n} modulo {@code 1_000_000_007}.
     *
     * @param n string length
     * @return number of valid strings modulo {@code 1_000_000_007}
     */
    public static int countVowelPermutation(long n) {
        // TODO: Express the vowel transitions as a 5x5 matrix and raise it to power (n - 1).
        return 0;
    }

    private static void check(String name, long n, int expected) {
        int actual = countVowelPermutation(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("n=0 empty", 0L, 0);
        check("n=1", 1L, 5);
        check("n=2", 2L, 10);
        check("n=3", 3L, 19);
        check("n=5", 5L, 68);
        check("n=6", 6L, 129);
    }
}
