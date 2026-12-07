package com.example.coding.problemsolving.greedyalgorithms.exercises.must;

import java.util.Arrays;

/**
 * Activity Selection (N Meetings in One Room).
 *
 * <p>Given {@code n} activities with start times {@code start[i]} and end times {@code end[i]},
 * find the maximum number of non-overlapping activities that can be performed by a single person
 * (or in a single meeting room). Two activities {@code i} and {@code j} do not overlap if
 * {@code start[j] >= end[i]} (when {@code i} finishes before or at the start of {@code j}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= start.length == end.length <= 10^5}</li>
 *   <li>{@code 0 <= start[i] < end[i] <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *       Input: {@code start = [1, 3, 0, 5, 8, 5]}, {@code end = [2, 4, 6, 7, 9, 9]}<br>
 *       Output: {@code 4}<br>
 *       Explanation: Sort by end time: {@code [1,2], [3,4], [0,6], [5,7], [8,9], [5,9]}. Pick
 *       {@code [1,2]} (end=2), pick {@code [3,4]} (3 &gt;= 2, end=4), skip {@code [0,6]} (0 &lt; 4),
 *       pick {@code [5,7]} (5 &gt;= 4, end=7), pick {@code [8,9]} (8 &gt;= 7, end=9), skip {@code [5,9]}.
 *   </li>
 *   <li>
 *       Input: {@code start = [10, 12, 20]}, {@code end = [20, 25, 30]}<br>
 *       Output: {@code 2}<br>
 *       Explanation: Already sorted by end time: {@code [10,20], [12,25], [20,30]}. Pick
 *       {@code [10,20]} (end=20), skip {@code [12,25]} (12 &lt; 20), and pick {@code [20,30]}
 *       (20 &gt;= 20, touching endpoints do not overlap).
 *   </li>
 * </ul>
 *
 * <p>Technique: Greedy Sorting by Finish Time — "1. Selection &amp; Scheduling Problems" in
 * GreedyAlgorithms.md.
 */
public class ActivitySelection {

    /**
     * Returns the maximum number of mutually non-overlapping activities.
     *
     * @param start array of activity start times
     * @param end   array of activity end times
     * @return maximum count of non-overlapping activities
     */
    public static int maxActivities(int[] start, int[] end) {
        // TODO: Sort activities by end time and greedily select non-overlapping activities.
        return 0;
    }

    private static void check(String name, int[] start, int[] end, int expected) {
        int actual = maxActivities(start, end);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard example", new int[]{1, 3, 0, 5, 8, 5}, new int[]{2, 4, 6, 7, 9, 9}, 4);
        check("touching boundaries", new int[]{10, 12, 20}, new int[]{20, 25, 30}, 2);
        check("all overlapping", new int[]{1, 2, 3}, new int[]{10, 10, 10}, 1);
        check("unsorted input", new int[]{5, 1, 8, 3}, new int[]{7, 2, 9, 4}, 4);
        check("single activity", new int[]{5}, new int[]{8}, 1);
        check("empty input", new int[]{}, new int[]{}, 0);
    }
}
