package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises.optional;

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
 * <pre>
 * Input: n = 3
 * Output: 2
 * Explanation: In binary, 3 is "11". Since bit 0 is 1, operation 2 flips bit 1 (11 -> 01),
 * then operation 1 flips bit 0 (01 -> 00), taking 2 operations.
 *
 * Input: n = 6
 * Output: 4
 * Explanation: In binary, 6 is "110". Using op 2 then op 1 alternately:
 * 110 (op 2 on bit 2) -> 010 (op 1) -> 011 (op 2 on bit 1) -> 001 (op 1) -> 000,
 * taking 4 operations total.
 * </pre>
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
