package com.example.coding.problemsolving.dynamicprogramming.exercises;

/**
 * Fibonacci Number
 *
 * <p>The Fibonacci numbers, commonly denoted {@code F(n)}, form a sequence such that each number is
 * the sum of the two preceding ones, starting from {@code 0} and {@code 1}. Given {@code n},
 * calculate {@code F(n)} where {@code F(0) = 0}, {@code F(1) = 1}, and
 * {@code F(n) = F(n - 1) + F(n - 2)} for {@code n > 1}.
 *
 * <p>Practice allocating a DP array of size {@code n + 1} so {@code dp[0]} holds the base case and
 * {@code dp[i]} aligns directly with {@code F(i)}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= n &lt;= 30</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: n = 2 -&gt; Output: 1</li>
 *   <li>Input: n = 4 -&gt; Output: 3</li>
 * </ul>
 *
 * <p>Technique: DP array sizing {@code n + 1} (base case handling &amp; indexing alignment) — see
 * {@code DynamicProgramming.md} section "Observations -&gt; 1. DP size - why n+1?".
 */
public class FibonacciNumber {

    public static int fib(int n) {
        // TODO: Implement Fibonacci using an n+1 sized DP array
        return 0;
    }

    public static void main(String[] args) {
        check(0, 0);
        check(1, 1);
        check(2, 1);
        check(4, 3);
        check(10, 55);
        check(15, 610);
    }

    private static void check(int n, int expected) {
        int actual = fib(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | n=%d | expected=%d, actual=%d%n",
                status, n, expected, actual);
    }
}
