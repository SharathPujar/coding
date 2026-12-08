package com.example.coding.graphs.directedgraphs.exercises.optional;

import java.util.Arrays;

/**
 * Course Schedule
 *
 * There are a total of numCourses courses you have to take, labeled from 0 to
 * numCourses - 1. You are given an array prerequisites where
 * prerequisites[i] = [a, b] indicates that you must take course b first if you
 * want to take course a (a directed edge b -> a).
 *
 * Return true if you can finish all courses, or false otherwise (i.e. if the
 * prerequisite graph contains a directed cycle).
 *
 * Constraints:
 * - 1 <= numCourses <= 2000
 * - 0 <= prerequisites.length <= 5000
 * - prerequisites[i].length == 2
 *
 * Examples:
 * Input:  numCourses = 2, prerequisites = [[1, 0]]
 * Output: true
 * Explanation: Take course 0, then course 1.
 *
 * Input:  numCourses = 2, prerequisites = [[1, 0], [0, 1]]
 * Output: false
 * Explanation: Course 0 and course 1 depend on each other, forming a cycle.
 *
 * Technique: Cycle Detection in Directed Graphs (DFS with visited and inStack,
 * or checking topological ordering) — see DirectedGraphs.md section
 * "Topological Sort -> Cycle detection".
 */
public class P02_CourseSchedule {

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
