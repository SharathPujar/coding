package com.example.coding.graphs.directedgraphs.exercises.optional;

import java.util.Arrays;

/**
 * Course Schedule
 *
 * <p>There are a total of {@code numCourses} courses you have to take, labeled from {@code 0} to
 * {@code numCourses - 1}. You are given an array {@code prerequisites} where
 * {@code prerequisites[i] = [a, b]} indicates that you must take course {@code b} first if you
 * want to take course {@code a} (a directed edge {@code b -> a}).
 *
 * <p>Return {@code true} if you can finish all courses, or {@code false} otherwise (i.e. if the
 * prerequisite graph contains a directed cycle).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= numCourses <= 2000}</li>
 *   <li>{@code 0 <= prerequisites.length <= 5000}</li>
 *   <li>{@code prerequisites[i].length == 2}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  numCourses = 2, prerequisites = [[1, 0]]
 * Output: true
 * Explanation: Take course 0, then course 1.
 *
 * Input:  numCourses = 2, prerequisites = [[1, 0], [0, 1]]
 * Output: false
 * Explanation: Course 0 and course 1 depend on each other, forming a cycle.
 * </pre>
 *
 * <p>Technique: Cycle Detection in Directed Graphs (DFS with {@code visited} and {@code inStack},
 * or checking topological ordering) — see {@code DirectedGraphs.md} section
 * "Topological Sort -> Cycle detection".
 */
public class CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: Build adjacency list and detect whether a directed cycle exists.
        return false;
    }

    private static void checkCase(String name, int numCourses, int[][] prerequisites, boolean expected) {
        boolean actual = canFinish(numCourses, prerequisites);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%s, actual=%s (n=%d, prereqs=%s)%n",
                status, name, expected, actual, numCourses, Arrays.deepToString(prerequisites));
    }

    public static void main(String[] args) {
        checkCase("simple valid chain", 2, new int[][]{{1, 0}}, true);
        checkCase("two-node cycle", 2, new int[][]{{1, 0}, {0, 1}}, false);
        checkCase("diamond DAG", 4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, true);
        checkCase("cycle in larger graph", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}, false);
        checkCase("no prerequisites", 3, new int[][]{}, true);
        checkCase("self-loop", 1, new int[][]{{0, 0}}, false);
        checkCase("disconnected DAG", 5, new int[][]{{1, 0}, {2, 1}, {4, 3}}, true);
    }
}
