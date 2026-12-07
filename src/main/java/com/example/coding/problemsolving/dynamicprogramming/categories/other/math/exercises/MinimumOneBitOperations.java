package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises;

/**
 * Minimum One Bit Operations to Make Integers Zero
 *
 * <p>Given a non-negative integer {@code n}, you may transform it into {@code 0} using any
 * number of the following two operations:
 * <ol>
 *   <li>Flip the rightmost (0-th) bit in the binary representation of {@code n}.</li>
 *   <li>Flip the {@code i}-th bit ({@code i > 0}) if the {@code (i - 1)}-th bit is 1 and
 *       all bits from {@code (i - 2)} down to {@code 0} are 0.</li>
 * </ol>
 * Return the minimum number of operations to transform {@code n} into {@code 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= n &lt;= 10^9</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>n = 3 -&gt; 2 (11 -&gt; 01 -&gt; 00)</li>
 *   <li>n = 6 -&gt; 4 (110 -&gt; 010 -&gt; 011 -&gt; 001 -&gt; 000)</li>
 * </ul>
 *
 * <p>Technique: Bit-manipulation Dynamic Programming / Gray code inversion recurrence
 * (see Math.md, section "### Hard" - Minimum One Bit Operations to Make Integers Zero).
 */
public class MinimumOneBitOperations {

    /**
     * Returns the minimum number of allowed bit-flip operations to reduce n to 0.
     *
     * @param n non-negative integer
     * @return minimum operations to reach 0
     */
    public static int minimumOneBitOperations(int n) {
        // TODO: implement using Gray-code recurrence or recursive bit DP
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("already zero (n=0)", 0, minimumOneBitOperations(0));
        check("single bit (n=1)", 1, minimumOneBitOperations(1));
        check("power of two (n=2)", 3, minimumOneBitOperations(2));
        check("example n=3", 2, minimumOneBitOperations(3));
        check("example n=6", 4, minimumOneBitOperations(6));
        check("larger value (n=9)", 14, minimumOneBitOperations(9));
    }
}
