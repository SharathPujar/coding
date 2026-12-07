package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

import java.util.Arrays;

/**
 * Corporate Flight Bookings (LeetCode 1109).
 *
 * <p>There are {@code n} flights that are labeled from {@code 1} to {@code n}.
 * You are given an array of flight bookings {@code bookings}, where
 * {@code bookings[i] = [first, last, seats]} represents a booking for flights
 * {@code first} through {@code last} (inclusive) with {@code seats} seats
 * reserved for each flight in the range.
 * Return an array {@code answer} of length {@code n}, where {@code answer[i]}
 * is the total number of seats reserved for flight {@code i + 1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 2 * 10^4}</li>
 *   <li>{@code 0 <= bookings.length <= 2 * 10^4}</li>
 *   <li>{@code 1 <= first <= last <= n}</li>
 *   <li>{@code 1 <= seats <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: bookings = [[1, 2, 10], [2, 3, 20], [2, 5, 25]], n = 5
 * Output: [10, 55, 45, 25, 25]
 * Explanation: Flight totals accumulate overlapping bookings: [10, 10+20+25, 20+25, 25, 25] = [10, 55, 45, 25, 25].
 *
 * Input: bookings = [[1, 2, 10], [2, 2, 15]], n = 2
 * Output: [10, 25]
 * Explanation: Flight 1 gets 10 seats from booking [1, 2, 10]; flight 2 gets 10 + 15 = 25 seats from both bookings.
 * </pre>
 *
 * <p>Technique: Difference Array with Prefix Sum reconstruction
 * ({@code PrefixSum.md} section: "Basic > Range Updates - No need for Interviews > Difference Arrays").
 */
public class CorporateFlightBookings {

    /**
     * Computes total reserved seats per flight using range updates.
     *
     * @param bookings array of [first, last, seats] reservations (1-indexed flights)
     * @param n        total number of flights
     * @return array of length n with total seats per flight
     */
    public static int[] corpFlightBookings(int[][] bookings, int n) {
        // TODO: Apply +seats at (first - 1) and -seats at (last) in a difference array, then take prefix sum.
        return new int[0];
    }

    private static void check(String name, int[] expected, int[] actual) {
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("example 1",
                new int[]{10, 55, 45, 25, 25},
                corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5));
        check("example 2",
                new int[]{10, 25},
                corpFlightBookings(new int[][]{{1, 2, 10}, {2, 2, 15}}, 2));
        check("empty bookings",
                new int[]{0, 0, 0},
                corpFlightBookings(new int[][]{}, 3));
        check("single flight",
                new int[]{7},
                corpFlightBookings(new int[][]{{1, 1, 7}}, 1));
    }
}
