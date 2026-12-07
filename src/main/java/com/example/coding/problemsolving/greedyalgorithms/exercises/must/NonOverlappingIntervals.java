package com.example.coding.problemsolving.greedyalgorithms.exercises.must;

import java.util.Arrays;

/**
 * Non-Overlapping Intervals.
 *
 * <p>Given an array of intervals {@code intervals[i] = [start_i, end_i]}, return the minimum
 * number of intervals you need to remove to make the rest of the intervals non-overlapping.
 * Intervals that only touch at an endpoint (e.g., {@code [1, 2]} and {@code [2, 3]}) are
 * considered non-overlapping.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= intervals.length <= 10^5}</li>
 *   <li>{@code intervals[i].length == 2}</li>
 *   <li>{@code -5 * 10^4 <= start_i < end_i <= 5 * 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *       Input: {@code intervals = [[1,2], [2,3], [3,4], [1,3]]}<br>
 *       Output: {@code 1}<br>
 *       Explanation: Sort by end time: {@code [1,2], [2,3], [1,3], [3,4]}. Keep {@code [1,2]}
 *       (end=2) and {@code [2,3]} (end=3), skip {@code [1,3]} (1 &lt; 3), and keep {@code [3,4]}
 *       (3 &gt;= 3). Keeping 3 of 4 intervals leaves 1 removal ({@code [1,3]}).
 *   </li>
 *   <li>
 *       Input: {@code intervals = [[1,2], [1,2], [1,2]]}<br>
 *       Output: {@code 2}<br>
 *       Explanation: Keep the first {@code [1,2]} (end=2); both remaining {@code [1,2]} intervals
 *       start at 1 &lt; 2 and overlap it, so 3 - 1 = 2 intervals must be removed.
 *   </li>
 * </ul>
 *
 * <p>Technique: Interval Scheduling / Earliest Finish Time — "1. Selection &amp; Scheduling
 * Problems" in GreedyAlgorithms.md.
 */
public class NonOverlappingIntervals {

    /**
     * Returns the minimum number of intervals to remove so remaining intervals do not overlap.
     *
     * @param intervals array of [start, end] intervals
     * @return minimum removals required
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        // TODO: Sort by end time, count max non-overlapping intervals, and subtract from total.
        return 0;
    }

    private static void check(String name, int[][] intervals, int expected) {
        int actual = eraseOverlapIntervals(intervals);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("remove one", new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}, 1);
        check("identical intervals", new int[][]{{1, 2}, {1, 2}, {1, 2}}, 2);
        check("already non-overlapping", new int[][]{{1, 2}, {2, 3}}, 0);
        check("nested and overlapping", new int[][]{{1, 100}, {11, 22}, {1, 11}, {2, 12}}, 2);
        check("single interval", new int[][]{{1, 5}}, 0);
        check("empty input", new int[][]{}, 0);
    }
}
