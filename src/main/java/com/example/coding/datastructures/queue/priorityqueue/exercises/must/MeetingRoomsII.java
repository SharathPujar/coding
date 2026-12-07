package com.example.coding.datastructures.queue.priorityqueue.exercises.must;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Meeting Rooms II.
 *
 * <p>Given an array of meeting time intervals {@code intervals} where
 * {@code intervals[i] = [start_i, end_i]}, return the minimum number of conference rooms required.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= intervals.length &lt;= 10^4</li>
 *   <li>0 &lt;= start_i &lt; end_i &lt;= 10^6</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: intervals = [[0, 30], [5, 10], [15, 20]]
 * Output: 2
 * Explanation: [0, 30] uses room 1; [5, 10] overlaps so it needs room 2; [15, 20] starts after
 * [5, 10] ends at 10 and reuses room 2, requiring 2 rooms total.
 *
 * Input: intervals = [[7, 10], [2, 4]]
 * Output: 1
 * Explanation: Sorted by start time, [2, 4] finishes at 4 before [7, 10] starts at 7, so both
 * meetings share 1 room.
 * </pre>
 *
 * <p>Technique: Minimum Number (PriorityQueue.md &rarr; Patterns &rarr; Minimum Number) by sorting
 * intervals by start time and tracking active room end times in a min-heap.
 */
public class MeetingRoomsII {

    public static int minMeetingRooms(int[][] intervals) {
        // TODO: Sort intervals by start time and use a min-heap of end times to reuse earliest freed rooms.
        return 0;
    }

    private static int[][] copy2D(int[][] intervals) {
        int[][] copy = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            copy[i] = Arrays.copyOf(intervals[i], intervals[i].length);
        }
        return copy;
    }

    private static void verify(String name, int[][] intervals, int expected) {
        int actual = minMeetingRooms(copy2D(intervals));
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        verify("overlapping intervals", new int[][]{{0, 30}, {5, 10}, {15, 20}}, 2);
        verify("disjoint intervals", new int[][]{{7, 10}, {2, 4}}, 1);
        verify("empty intervals", new int[][]{}, 0);
        verify("back-to-back meetings", new int[][]{{1, 5}, {5, 10}, {10, 15}}, 1);
        verify(
                "multiple concurrent meetings",
                new int[][]{{1, 10}, {2, 7}, {3, 19}, {8, 12}, {10, 20}, {11, 30}},
                4);
    }
}
