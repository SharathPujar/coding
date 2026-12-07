package com.example.coding.graphs.pathsandcircuits.exercises.optional;

import java.util.HashSet;
import java.util.Set;

/**
 * Cracking the Safe (De Bruijn Sequence / Eulerian Circuit).
 *
 * <p>Problem: There is a safe protected by a password of {@code n} digits, where each digit is in
 * the range {@code [0, k - 1]}. The safe checks the most recent {@code n} digits entered whenever
 * any digit is typed.
 *
 * <p>Return any string of minimum length that is guaranteed to unlock the safe at some point
 * while typing it from start to finish (i.e., a string containing every possible {@code n}-digit
 * combination over alphabet {@code 0..k-1} as a contiguous substring).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 4}</li>
 *   <li>{@code 1 <= k <= 10}</li>
 *   <li>{@code 1 <= k^n <= 4096}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 1, k = 2
 * Output: "10"  (or "01"; minimum length is 2)
 * Explanation: With n = 1 and k = 2, the 2^1 = 2 passwords are "0" and "1".
 *              "10" has length 2 (the minimum k^n + n - 1) and its 1-digit substrings
 *              at indices 0 and 1 are "1" and "0", covering every password.
 *
 * Input:  n = 2, k = 2
 * Output: "01100"  (contains "01", "11", "10", "00"; minimum length is 5)
 * Explanation: There are 2^2 = 4 possible 2-digit passwords: "00", "01", "10", "11".
 *              Starting from "0" and appending "1", "1", "0", "0" forms 4 overlapping
 *              2-digit windows ("01", "11", "10", "00") in 5 characters (minimum k^n + n - 1).
 * </pre>
 *
 * <p>Technique practised: De Bruijn graph construction and Eulerian Circuit via Hierholzer's
 * algorithm, directly related to sequence reconstruction from overlapping fragments
 * (from {@code PathsAndCircuits.md}, sections "Eulerian Circuit" and
 * "Eulerian Path -> Applications").
 */
public class CrackingTheSafe {

    /**
     * Returns a minimum-length string containing all {@code k^n} passwords of length {@code n}
     * over digits {@code 0..(k - 1)}.
     *
     * @param n password length
     * @param k alphabet size ({@code 0} through {@code k - 1})
     * @return De Bruijn sequence of length {@code k^n + n - 1}
     */
    public static String crackSafe(int n, int k) {
        // TODO: Model (n - 1)-length strings as vertices, n-length passwords as edges, and find an Eulerian circuit.
        return "";
    }

    private static void verify(String name, int n, int k, String actual) {
        int totalCombos = 1;
        for (int i = 0; i < n; i++) {
            totalCombos *= k;
        }
        int expectedLen = totalCombos + n - 1;
        boolean pass = isValidDeBruijn(n, k, totalCombos, expectedLen, actual);
        String expectedDesc = "valid De Bruijn string of length " + expectedLen + " covering " + totalCombos + " codes";
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected: " + expectedDesc
                + " | actual: \"" + actual + "\" (len=" + (actual == null ? -1 : actual.length()) + ")");
    }

    private static boolean isValidDeBruijn(int n, int k, int totalCombos, int expectedLen, String s) {
        if (s == null || s.length() != expectedLen) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            int d = s.charAt(i) - '0';
            if (d < 0 || d >= k) {
                return false;
            }
        }
        Set<String> seen = new HashSet<>();
        for (int i = 0; i <= s.length() - n; i++) {
            seen.add(s.substring(i, i + n));
        }
        return seen.size() == totalCombos;
    }

    public static void main(String[] args) {
        // 1. Base case: single-digit alphabet
        verify("n1_k1", 1, 1, crackSafe(1, 1));

        // 2. Single-digit binary
        verify("n1_k2", 1, 2, crackSafe(1, 2));

        // 3. Length 2 binary (4 combinations -> length 5)
        verify("n2_k2", 2, 2, crackSafe(2, 2));

        // 4. Length 2 ternary (9 combinations -> length 10)
        verify("n2_k3", 2, 3, crackSafe(2, 3));

        // 5. Length 3 binary (8 combinations -> length 10)
        verify("n3_k2", 3, 2, crackSafe(3, 2));
    }
}
