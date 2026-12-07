package com.example.coding.graphs.exercises;

/**
 * Course Schedule
 *
 * <p>There are a total of {@code numCourses} courses you have to take, labeled from
 * {@code 0} to {@code numCourses - 1}. You are given an array {@code prerequisites}
 * where {@code prerequisites[i] = [ai, bi]} indicates that you must take course {@code bi}
 * first if you want to take course {@code ai}.
 * Return {@code true} if you can finish all courses, or {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= numCourses &lt;= 2000</li>
 *   <li>0 &lt;= prerequisites.length &lt;= 5000</li>
 *   <li>All pairs {@code [ai, bi]} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: numCourses = 2, prerequisites = [[1,0]] -&gt; Output: true</li>
 *   <li>Input: numCourses = 2, prerequisites = [[1,0],[0,1]] -&gt; Output: false</li>
 * </ul>
 *
 * <p>Technique: Directed Graph Cycle Detection (3-color DFS or Kahn's Topological Sort).
 * (Graphs.md: "# Directed Graphs")
 */
public class CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: Detect whether the directed prerequisite graph contains a cycle.
        return false;
    }

    private static void runTest(String name, int numCourses, int[][] prerequisites, boolean expected) {
        boolean actual = canFinish(numCourses, prerequisites);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%s, actual=%s%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Simple valid prerequisite", 2, new int[][]{{1, 0}}, true);
        runTest("Two-node cycle", 2, new int[][]{{1, 0}, {0, 1}}, false);
        runTest("Linear chain of 4 courses", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}}, true);
        runTest("Self loop", 1, new int[][]{{0, 0}}, false);
        runTest("Disconnected with cycle", 4, new int[][]{{1, 0}, {2, 3}, {3, 2}}, false);
        runTest("No prerequisites", 3, new int[][]{}, true);
    }
}
