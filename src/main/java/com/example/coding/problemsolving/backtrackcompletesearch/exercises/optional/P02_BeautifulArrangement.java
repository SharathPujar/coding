package com.example.coding.problemsolving.backtrackcompletesearch.exercises.optional;

/**
 * Beautiful Arrangement (LeetCode 526).
 *
 * Suppose you have n integers labeled 1 through n. A permutation of
 * those n integers perm (1-indexed) is considered a beautiful arrangement if for
 * every i (1 <= i <= n), either perm[i] is divisible by i or
 * i is divisible by perm[i]. Given an integer n, return the number of
 * beautiful arrangements that you can construct.
 *
 * Constraints:
 * - 1 <= n <= 15 (return 0 if n <= 0)
 *
 * Examples:
 * Input: n = 2
 * Output: 2
 * Explanation: Both [1, 2] (i=1: 1%1=0, i=2: 2%2=0) and [2, 1] (i=1: 2%1=0, i=2: 2%1=0)
 * satisfy the divisibility condition at every 1-based index.
 *
 * Input: n = 3
 * Output: 3
 * Explanation: Only [1, 2, 3], [2, 1, 3], and [3, 2, 1] satisfy divisibility at every 1-based index;
 * the other 3 permutations place 2 at index 3 or 3 at index 2 (neither divides the other).
 *
 * Technique practised: Permutation backtracking with visited tracking and constraint pruning
 * (BacktrackCompleteSearch.md, section "Backtracking" — Permutations pattern).
 */
public class P02_BeautifulArrangement {

    public static int countArrangement(int n) {
        // TODO: implement permutation backtracking with boolean[] used and divisibility pruning
        return 0;
    }

    private static void check(String name, int n, int expected) {
        int actual = countArrangement(n);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("n=1", 1, 1);
        check("n=2", 2, 2);
        check("n=3", 3, 3);
        check("n=4", 4, 8);
        check("n=5", 5, 10);
        check("edge: n=0", 0, 0);
    }
}
