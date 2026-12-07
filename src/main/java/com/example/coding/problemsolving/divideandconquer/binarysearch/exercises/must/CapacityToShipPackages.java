package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.must;

/**
 * Capacity To Ship Packages Within D Days.
 *
 * <p>A conveyor belt has packages that must be shipped from one port to another within {@code days}
 * days. The {@code i}-th package on the conveyor belt has a weight of {@code weights[i]}. Each day,
 * we load the ship with packages in the order given by {@code weights}. We may not load more weight
 * than the maximum weight capacity of the ship. Return the least weight capacity of the ship that
 * will result in all the packages being shipped within {@code days} days.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= days <= weights.length <= 5 * 10^4}</li>
 *   <li>{@code 1 <= weights[i] <= 500}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input: weights = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], days = 5
 *   Output: 15
 *   Explanation: Capacity 15 ships in 5 days: [1..5] (15), [6, 7] (13), [8], [9], [10].
 *   Capacity 14 needs 6 days ([1..4], [5, 6], [7], [8], [9], [10]), so 15 is minimal.
 *
 *   Input: weights = [3, 2, 2, 4, 1, 4], days = 3
 *   Output: 6
 *   Explanation: Capacity 6 ships in 3 days: [3, 2] (5), [2, 4] (6), [1, 4] (5).
 *   Capacity 5 needs 4 days ([3, 2], [2], [4, 1], [4]), so 6 is the minimum capacity.
 * </pre>
 *
 * <p>Technique: Binary Search on Answer — Minimum Feasible Capacity
 * (see {@code BinarySearch.md} — section "Binary Search", monotonic feasibility search pattern
 * demonstrated in "Koko Eating Bananas").
 */
public class CapacityToShipPackages {

    public static int shipWithinDays(int[] weights, int days) {
        // TODO: implement binary search over [max(weights), sum(weights)]
        return -1;
    }

    public static void main(String[] args) {
        check("1 to 10 in 5 days", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5, 15);
        check("3 days mixed weights", new int[]{3, 2, 2, 4, 1, 4}, 3, 6);
        check("capacity bounded by max weight", new int[]{1, 2, 3, 1, 1}, 4, 3);
        check("single package", new int[]{10}, 1, 10);
        check("one package per day", new int[]{5, 5, 5, 5}, 4, 5);
    }

    private static void check(String name, int[] weights, int days, int expected) {
        int actual = shipWithinDays(weights, days);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
