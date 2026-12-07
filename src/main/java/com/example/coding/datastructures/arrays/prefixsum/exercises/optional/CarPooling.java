package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Car Pooling (LeetCode 1094).
 *
 * <p>There is a car with {@code capacity} empty seats. The vehicle only drives
 * east. You are given the integer {@code capacity} and an array {@code trips}
 * where {@code trips[i] = [numPassengers, from, to]} indicates that the
 * {@code i}-th trip has {@code numPassengers} passengers and the locations to
 * pick them up and drop them off are {@code from} and {@code to} respectively.
 * Return {@code true} if it is possible to pick up and drop off all passengers
 * for all the given trips without ever exceeding {@code capacity}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= trips.length <= 1000}</li>
 *   <li>{@code 1 <= numPassengers <= 100}</li>
 *   <li>{@code 0 <= from < to <= 1000}</li>
 *   <li>{@code 1 <= capacity <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: trips = [[2, 1, 5], [3, 3, 7]], capacity = 4
 * Output: false
 * Explanation: Trip 1 carries 2 passengers on [1, 5) and trip 2 carries 3 on [3, 7); on [3, 5) they overlap for 2 + 3 = 5 passengers > capacity 4.
 *
 * Input: trips = [[2, 1, 5], [3, 3, 7]], capacity = 5
 * Output: true
 * Explanation: Occupancy is 2 on [1, 3), peaks at 2 + 3 = 5 on [3, 5), and drops to 3 on [5, 7) after stop 5 drops off; peak 5 <= capacity 5.
 * </pre>
 *
 * <p>Technique: Difference Array for interval occupancy updates
 * ({@code PrefixSum.md} section: "Basic > Range Updates - No need for Interviews > Difference Arrays").
 */
public class CarPooling {

    /**
     * Checks whether all trips can be served within the vehicle capacity.
     *
     * @param trips    array of [numPassengers, from, to]
     * @param capacity maximum passenger capacity
     * @return true if capacity is never exceeded, false otherwise
     */
    public static boolean carPooling(int[][] trips, int capacity) {
        // TODO: Track net passenger changes at each stop using a difference array and verify prefix sums <= capacity.
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("exceeds capacity on overlap", false, carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4));
        check("exact capacity on overlap", true, carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5));
        check("drop off before pick up at stop 7", true, carPooling(new int[][]{{3, 2, 7}, {3, 7, 9}, {8, 3, 9}}, 11));
        check("single trip exceeds capacity", false, carPooling(new int[][]{{5, 0, 2}}, 4));
    }
}
