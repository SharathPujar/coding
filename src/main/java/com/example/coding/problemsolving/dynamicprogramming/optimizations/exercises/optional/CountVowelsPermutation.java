package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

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
 *   <li>
 *     Input: {@code n = 1}<br>
 *     Output: {@code 5}<br>
 *     Explanation: Each of the 5 vowels forms a valid length-1 string: {@code "a"}, {@code "e"},
 *     {@code "i"}, {@code "o"}, and {@code "u"}.
 *   </li>
 *   <li>
 *     Input: {@code n = 2}<br>
 *     Output: {@code 10}<br>
 *     Explanation: Valid 2-letter strings by starting vowel are {@code "ae"} (1), {@code "ea", "ei"} (2),
 *     {@code "ia", "ie", "io", "iu"} (4), {@code "oi", "ou"} (2), and {@code "ua"} (1), totaling 10.
 *   </li>
 *   <li>
 *     Input: {@code n = 5}<br>
 *     Output: {@code 68}<br>
 *     Explanation: Counts ending in {@code (a, e, i, o, u)} evolve from length 1: {@code (1, 1, 1, 1, 1)}
 *     -&gt; length 2: {@code (3, 2, 2, 1, 2)} -&gt; length 3: {@code (6, 5, 3, 2, 3)}
 *     -&gt; length 4: {@code (11, 9, 7, 3, 5)} -&gt; length 5: {@code (21, 18, 12, 7, 10)}, summing to 68.
 *   </li>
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
