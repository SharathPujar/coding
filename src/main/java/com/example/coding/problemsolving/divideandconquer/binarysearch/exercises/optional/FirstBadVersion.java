package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.optional;

import java.util.function.IntPredicate;

/**
 * First Bad Version.
 *
 * <p>You are a product manager and currently leading a team to develop a new product. Suppose you
 * have {@code n} versions {@code [1, 2, ..., n]} and you want to find out the first bad one, which
 * causes all the following ones to be bad. You are given an {@code isBadVersion(version)} predicate
 * that returns whether {@code version} is bad. Implement a function to find the first bad version
 * while minimizing calls to {@code isBadVersion}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= bad <= n <= 2^31 - 1}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input: n = 5, bad = 4
 *   Output: 4
 *   Explanation: isBadVersion(1..3) returns false, while isBadVersion(4) and isBadVersion(5) return true, so 4 is the first bad version.
 *
 *   Input: n = 1, bad = 1
 *   Output: 1
 *   Explanation: Only version 1 exists and isBadVersion(1) returns true, so the first bad version is 1.
 * </pre>
 *
 * <p>Technique: Lower Bound on a Monotonic Boolean Predicate
 * (see {@code BinarySearch.md} — section "Binary Search", "First Bad Version").
 */
public class FirstBadVersion {

    public static int firstBadVersion(int n, IntPredicate isBadVersion) {
        // TODO: implement lower-bound binary search over [1, n] avoiding integer overflow
        return -1;
    }

    public static void main(String[] args) {
        check("standard case", 5, 4);
        check("single version", 1, 1);
        check("first version is bad", 10, 1);
        check("last version is bad", 10, 10);
        check("large n overflow guard", Integer.MAX_VALUE, 1702766719);
    }

    private static void check(String name, int n, int expectedBad) {
        IntPredicate api = version -> version >= expectedBad;
        int actual = firstBadVersion(n, api);
        boolean pass = actual == expectedBad;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expectedBad, actual);
    }
}
