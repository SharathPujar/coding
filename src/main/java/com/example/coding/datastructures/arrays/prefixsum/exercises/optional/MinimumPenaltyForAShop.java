package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Minimum Penalty for a Shop (LeetCode 2483).
 *
 * <p>You are given the customer visit log of a shop represented by a 0-indexed
 * string {@code customers} consisting only of characters {@code 'N'} and
 * {@code 'Y'}:
 * <ul>
 *   <li>{@code 'Y'} indicates customers come at the {@code i}-th hour.</li>
 *   <li>{@code 'N'} indicates no customers come at the {@code i}-th hour.</li>
 * </ul>
 * If the shop closes at the {@code j}-th hour ({@code 0 <= j <= n}), the
 * penalty is the number of hours before {@code j} with {@code 'N'} (open with
 * no customers) plus the number of hours at or after {@code j} with {@code 'Y'}
 * (closed with customers arriving). Return the earliest hour at which the shop
 * must be closed to incur a minimum penalty.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= customers.length <= 10^5}</li>
 *   <li>{@code customers} consists only of {@code 'Y'} and {@code 'N'}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: customers = "YYNY"
 * Output: 2
 * Explanation: Penalties for j = 0..4 are [3, 2, 1, 2, 1] (at j=2: 0 'N's before hour 2 plus 1 'Y' at/after hour 2 = 1); earliest minimum is j = 2.
 *
 * Input: customers = "NNNNN"
 * Output: 0
 * Explanation: With no 'Y' visits, closing at j = 0 incurs 0 penalty, while each later hour adds 1 'N' penalty.
 * </pre>
 *
 * <p>Technique: Prefix/Suffix Penalty Balance + Greedy Minimum Tracking
 * ({@code PrefixSum.md} section: "Applied > With Greedy").
 */
public class MinimumPenaltyForAShop {

    /**
     * Returns the earliest closing hour yielding the minimum penalty.
     *
     * @param customers string of 'Y' and 'N' hourly visit flags
     * @return earliest optimal closing hour in [0, customers.length]
     */
    public static int bestClosingTime(String customers) {
        // TODO: Track running prefix/suffix penalty (or relative score) greedily to find the earliest minimum.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example YYNY", 2, bestClosingTime("YYNY"));
        check("all N closes at 0", 0, bestClosingTime("NNNNN"));
        check("all Y closes at n", 4, bestClosingTime("YYYY"));
        check("tie prefers earliest hour", 1, bestClosingTime("YN"));
    }
}
