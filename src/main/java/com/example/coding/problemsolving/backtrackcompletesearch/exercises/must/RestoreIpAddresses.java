package com.example.coding.problemsolving.backtrackcompletesearch.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Restore IP Addresses (LeetCode 93).
 *
 * <p>A valid IP address consists of exactly four integers separated by single dots. Each integer is
 * between {@code 0} and {@code 255} (inclusive) and cannot have leading zeros. Given a string
 * {@code s} containing only digits, return all possible valid IP addresses that can be formed by
 * inserting dots into {@code s}. You may not reorder or remove any digits in {@code s}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length <= 20}</li>
 *   <li>{@code s} consists of digits only.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "25525511135"
 * Output: ["255.255.11.135", "255.255.111.35"]
 * Explanation: To partition 11 digits into 4 octets <= 255, the first two octets must be "255"
 * and "255" (shorter prefixes like "25" leave "525..." > 255), leaving "11135" as "11"."135" or "111"."35".
 *
 * Input: s = "0000"
 * Output: ["0.0.0.0"]
 * Explanation: Each '0' must form its own single-digit octet because multi-digit octets
 * starting with '0' (such as "00") have invalid leading zeros.
 * </pre>
 *
 * <p>Technique practised: String partitioning backtracking with prefix validity checks
 * ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Palindrome Partitioning pattern).
 */
public class RestoreIpAddresses {

    public static List<String> restoreIpAddresses(String s) {
        // TODO: partition s into 4 valid segments (0..255 without leading zeros) via backtracking
        return new ArrayList<>();
    }

    private static List<String> normalize(List<String> raw) {
        if (raw == null) {
            return null;
        }
        List<String> copy = new ArrayList<>(raw);
        Collections.sort(copy);
        return copy;
    }

    private static void check(String name, String s, List<String> expected) {
        List<String> actual = normalize(restoreIpAddresses(s));
        List<String> normExpected = normalize(expected);
        boolean pass = normExpected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + normExpected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("25525511135", "25525511135", List.of("255.255.11.135", "255.255.111.35"));
        check("0000", "0000", List.of("0.0.0.0"));
        check("101023", "101023", List.of(
                "1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"));
        check("leading zeros check", "010010", List.of("0.10.0.10", "0.100.1.0"));
        check("too short", "111", List.of());
        check("empty", "", List.of());
    }
}
