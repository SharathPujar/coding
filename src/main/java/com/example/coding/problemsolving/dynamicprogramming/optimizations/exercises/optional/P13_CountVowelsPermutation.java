package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Count Vowels Permutation (Large N)
 *
 * Given a non-negative integer n, return how many strings of length n can be
 * formed consisting only of lowercase vowels ('a', 'e', 'i', 'o', 'u') under the rules:
 * - 'a' may only be followed by 'e'
 * - 'e' may only be followed by 'a' or 'i'
 * - 'i' may not be followed by another 'i'
 * - 'o' may only be followed by 'i' or 'u'
 * - 'u' may only be followed by 'a'
 * Return the answer modulo 1_000_000_007. Return 0 when n == 0.
 *
 * Constraints:
 * - 0 <= n <= 10^{12}
 * - Target time complexity: O(log n) using 5 x 5 matrix exponentiation.
 *
 * Examples:
 * -
 * Input: n = 1
 * Output: 5
 * Explanation: Each of the 5 vowels forms a valid length-1 string: "a", "e",
 * "i", "o", and "u".
 *
 * -
 * Input: n = 2
 * Output: 10
 * Explanation: Valid 2-letter strings by starting vowel are "ae" (1), "ea", "ei" (2),
 * "ia", "ie", "io", "iu" (4), "oi", "ou" (2), and "ua" (1), totaling 10.
 *
 * -
 * Input: n = 5
 * Output: 68
 * Explanation: Counts ending in (a, e, i, o, u) evolve from length 1: (1, 1, 1, 1, 1)
 * -> length 2: (3, 2, 2, 1, 2) -> length 3: (6, 5, 3, 2, 3)
 * -> length 4: (11, 9, 7, 3, 5) -> length 5: (21, 18, 12, 7, 10), summing to 68.
 *
 * Technique practised: Matrix Exponentiation (Optimizations.md, Section 13).
 */
public class P13_CountVowelsPermutation {

    /**
     * Counts valid vowel strings of length n modulo 1_000_000_007.
     *
     * @param n string length
     * @return number of valid strings modulo 1_000_000_007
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
