package com.example.coding.graphs.exercises.must;

/**
 * Course Schedule
 *
 * There are a total of numCourses courses you have to take, labeled from
 * 0 to numCourses - 1. You are given an array prerequisites
 * where prerequisites[i] = [ai, bi] indicates that you must take course bi
 * first if you want to take course ai.
 * Return true if you can finish all courses, or false otherwise.
 *
 * Constraints:
 * - 1 <= numCourses <= 2000
 * - 0 <= prerequisites.length <= 5000
 * - All pairs [ai, bi] are unique.
 *
 * Examples:
 * Input: numCourses = 2, prerequisites = [[1,0]]
 * Output: true
 * Explanation: Course 0 has no prerequisites, and course 1 requires course 0 first (edge 0 -> 1).
 * Taking course 0 then course 1 finishes both with no cycle.
 *
 * Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
 * Output: false
 * Explanation: Course 1 requires course 0 and course 0 requires course 1, forming a directed cycle
 * (0 -> 1 -> 0) so neither can be taken first.
 *
 * Technique: Directed Graph Cycle Detection (3-color DFS or Kahn's Topological Sort).
 * (Graphs.md: "# Directed Graphs")
 */
public class P04_CourseSchedule {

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
