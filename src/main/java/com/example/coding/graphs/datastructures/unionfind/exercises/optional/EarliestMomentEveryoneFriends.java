package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * The Earliest Moment When Everyone Become Friends.
 *
 * <p>Problem: There are {@code n} people in a social group labeled from {@code 0} to {@code n - 1}.
 * You are given an array {@code logs} where {@code logs[i] = [timestamp, xi, yi]} indicates that
 * {@code xi} and {@code yi} will be friends at the time {@code timestamp} (logs may be unsorted).
 * Friendship is symmetric and acquaintance is transitive. Return the earliest time for which every
 * person became acquainted with every other person, or {@code -1} if there is no such earliest time.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 2 <= n <= 100}</li>
 *   <li>{@code 0 <= logs.length <= 10^4}</li>
 *   <li>All {@code timestamp} values are distinct non-negative integers</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: logs = [[9,0,3],[0,2,0],[3,1,2]], n = 4
 * Output: 9
 * Explanation: Sorted by time: t=0 unions (2,0) (3 groups), t=3 unions (1,2) (2 groups),
 * and t=9 unions (0,3) into 1 group {0,1,2,3}, so everyone is connected at t = 9.
 *
 * Input: logs = [[1,0,1],[2,2,3]], n = 4
 * Output: -1
 * Explanation: After t=1 and t=2, two separate groups {0,1} and {2,3} remain, so not everyone
 * becomes acquainted.
 * </pre>
 *
 * <p>Technique: Usages &gt; Dynamic Connectivity.
 */
public class EarliestMomentEveryoneFriends {

    /**
     * Finds the earliest timestamp at which all n people belong to a single connected component.
     *
     * @param logs friendship logs {@code [timestamp, x, y]}
     * @param n    number of people
     * @return earliest timestamp or {@code -1}
     */
    public static int earliestAcq(int[][] logs, int n) {
        // TODO: Sort logs by timestamp and union friends until component count reaches 1.
        return 0;
    }

    public static void main(String[] args) {
        check("Standard social logs",
                new int[][]{
                        {20190101, 0, 1}, {20190104, 3, 4}, {20190107, 2, 3}, {20190211, 1, 5},
                        {20190224, 2, 4}, {20190301, 0, 3}, {20190312, 1, 2}, {20190322, 4, 5}
                },
                6, 20190301);
        check("Unsorted logs",
                new int[][]{{9, 0, 3}, {0, 2, 0}, {3, 1, 2}},
                4, 9);
        check("Never all connected",
                new int[][]{{1, 0, 1}, {2, 2, 3}},
                4, -1);
        check("Two people single log",
                new int[][]{{5, 0, 1}},
                2, 5);
        check("No logs",
                new int[][]{},
                2, -1);
    }

    private static void check(String name, int[][] logs, int n, int expected) {
        int actual = earliestAcq(logs, n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, logs=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(logs), expected, actual);
    }
}
