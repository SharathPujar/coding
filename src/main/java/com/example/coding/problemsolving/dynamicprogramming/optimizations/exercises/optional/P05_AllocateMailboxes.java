package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Allocate Mailboxes (1D k-Medians / Post Office Problem)
 *
 * Given an integer array houses where houses[i] is the coordinate of the
 * i-th house along a street and an integer k, place k mailboxes along the
 * street to minimize the total distance between each house and its nearest mailbox.
 *
 * After sorting houses, the optimal cost for serving a contiguous group [l..r]
 * with one mailbox is achieved at the median, and the transition dp[m][i] = min_{j < i}
 * (dp[m - 1][j] + cost(j, i - 1)) has monotonic optimal split points, enabling Divide and Conquer DP.
 *
 * Constraints:
 * - 1 <= k <= houses.length <= 1000
 * - 1 <= houses[i] <= 10^4, all values distinct
 *
 * Examples:
 * -
 * Input: houses = [1, 4, 8, 10, 20], k = 3
 * Output: 5
 * Explanation: Place mailboxes at positions 4 (serving [1, 4]), 9 (serving [8, 10]), and 20
 * (serving [20]); distances are (|1 - 4| + |4 - 4|) + (|8 - 9| + |10 - 9|) + |20 - 20| = 3 + 2 + 0 = 5.
 *
 * -
 * Input: houses = [2, 3, 5, 12, 18], k = 2
 * Output: 9
 * Explanation: Place mailboxes at positions 3 (serving [2, 3, 5]) and 15 (serving [12, 18]);
 * distances are (|2 - 3| + |3 - 3| + |5 - 3|) + (|12 - 15| + |18 - 15|) = 3 + 6 = 9.
 *
 * Technique practised: Divide and Conquer DP (DP with Monotonicity) (Optimizations.md, Section 5).
 */
public class P05_AllocateMailboxes {

    /**
     * Returns the minimum sum of distances from every house to its nearest mailbox.
     *
     * @param houses house coordinates
     * @param k number of mailboxes to allocate
     * @return minimum total distance
     */
    public static int minTotalDistance(int[] houses, int k) {
        // TODO: Implement using Divide and Conquer DP optimization after sorting houses.
        return 0;
    }

    private static void check(String name, int[] houses, int k, int expected) {
        int actual = minTotalDistance(houses, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("five houses three mailboxes", new int[] {1, 4, 8, 10, 20}, 3, 5);
        check("five houses two mailboxes", new int[] {2, 3, 5, 12, 18}, 2, 9);
        check("unsorted single mailbox", new int[] {7, 4, 6, 1}, 1, 8);
        check("one mailbox per house", new int[] {3, 6, 14, 10}, 4, 0);
        check("single house", new int[] {5}, 1, 0);
    }
}
