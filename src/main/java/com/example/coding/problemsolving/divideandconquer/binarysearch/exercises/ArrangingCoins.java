package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises;

/**
 * Arranging Coins.
 *
 * <p>You have {@code n} coins and you want to build a staircase with these coins. The staircase
 * consists of {@code k} rows where the {@code i}-th row has exactly {@code i} coins. The last row
 * of the staircase may be incomplete. Given the integer {@code n}, return the number of complete
 * rows of the staircase you will build.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 2^31 - 1}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input: n = 5  ->  Output: 2  (row 1 takes 1, row 2 takes 2, row 3 needs 3 but only 2 remain)
 *   Input: n = 8  ->  Output: 3  (1 + 2 + 3 = 6 <= 8, 1 + 2 + 3 + 4 = 10 > 8)
 * </pre>
 *
 * <p>Technique: Upper Bound Binary Search on a Monotonic Math Formula
 * (see {@code BinarySearch.md} — section "Binary Search", "Arranging Coins":
 * find maximum {@code k} such that {@code k * (k + 1) / 2 <= n}).
 */
public class ArrangingCoins {

    public static int arrangeCoins(int n) {
        // TODO: implement upper-bound binary search using long arithmetic to avoid overflow
        return -1;
    }

    public static void main(String[] args) {
        check("n = 5", 5, 2);
        check("n = 8", 8, 3);
        check("exact staircase n = 6", 6, 3);
        check("single coin", 1, 1);
        check("zero coins", 0, 0);
        check("large n = 1804289383", 1804289383, 60070);
        check("max int", Integer.MAX_VALUE, 65535);
    }

    private static void check(String name, int n, int expected) {
        int actual = arrangeCoins(n);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
