package com.example.coding.graphs.directedgraphs.exercises.optional;

import java.util.Arrays;

/**
 * Parallel Courses III
 *
 * <p>You are given an integer {@code n}, indicating there are {@code n} courses labeled from
 * {@code 1} to {@code n}. You are also given a 2D integer array {@code relations} where
 * {@code relations[j] = [prevCourse, nextCourse]} denotes that {@code prevCourse} must be completed
 * before {@code nextCourse} (forming a DAG). Furthermore, you are given a 0-indexed integer array
 * {@code time} where {@code time[i]} indicates how many months it takes to complete the
 * {@code (i + 1)}-th course.
 *
 * <p>You may start taking a course at any time if all its prerequisites have been completed, and any
 * number of courses can be taken concurrently. Return the minimum number of months needed to
 * complete all the courses.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 5 * 10^4}</li>
 *   <li>{@code 0 <= relations.length <= min(n * (n - 1) / 2, 5 * 10^4)}</li>
 *   <li>{@code time.length == n}, {@code 1 <= time[i] <= 10^4}</li>
 *   <li>The directed graph is guaranteed to be a DAG.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 3, relations = [[1, 3], [2, 3]], time = [3, 2, 5]
 * Output: 8
 * Explanation: Courses 1 and 2 start at month 0 and finish at months 3 and 2.
 *              Course 3 starts at month 3 and finishes at month 3 + 5 = 8.
 *
 * Input:  n = 5, relations = [[1, 5], [2, 5], [3, 5], [3, 4], [4, 5]], time = [1, 2, 3, 4, 5]
 * Output: 12
 * Explanation: Courses 1, 2, 3 finish at months 1, 2, 3; course 4 waits for 3 and finishes at 3 + 4 = 7.
 *              Course 5 waits for max(1, 2, 3, 7) = 7 and finishes at 7 + 5 = 12.
 * </pre>
 *
 * <p>Technique: Dynamic Programming on a DAG (Longest Weighted Path over Topological Order) — see
 * {@code DirectedGraphs.md} section "Dynamic Programming".
 */
public class ParallelCoursesIII {

    public static int minimumTime(int n, int[][] relations, int[] time) {
        // TODO: Relax longest completion time along topological order in the prerequisite DAG.
        return 0;
    }

    private static void checkCase(String name, int n, int[][] relations, int[] time, int expected) {
        int actual = minimumTime(n, relations, time);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d (n=%d, time=%s, relations=%s)%n",
                status, name, expected, actual, n, Arrays.toString(time), Arrays.deepToString(relations));
    }

    public static void main(String[] args) {
        checkCase("join after parallel courses", 3,
                new int[][]{{1, 3}, {2, 3}}, new int[]{3, 2, 5}, 8);
        checkCase("mixed chain and direct edges", 5,
                new int[][]{{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}}, new int[]{1, 2, 3, 4, 5}, 12);
        checkCase("single course", 1,
                new int[][]{}, new int[]{7}, 7);
        checkCase("all independent courses", 4,
                new int[][]{}, new int[]{2, 8, 3, 5}, 8);
        checkCase("linear chain", 4,
                new int[][]{{1, 2}, {2, 3}, {3, 4}}, new int[]{1, 2, 3, 4}, 10);
        checkCase("disconnected components", 5,
                new int[][]{{1, 2}, {2, 3}, {4, 5}}, new int[]{2, 4, 1, 10, 1}, 11);
    }
}
