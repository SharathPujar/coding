package com.example.coding.graphs.exercises.must;

import java.util.Arrays;

/**
 * Course Schedule II
 *
 * There are a total of numCourses courses you have to take, labeled from
 * 0 to numCourses - 1. You are given an array prerequisites
 * where prerequisites[i] = [ai, bi] indicates that you must take course bi
 * first if you want to take course ai.
 * Return the ordering of courses you should take to finish all courses. If there are many
 * valid answers, return any of them. If it is impossible to finish all courses, return an
 * empty array.
 *
 * Constraints:
 * - 1 <= numCourses <= 2000
 * - 0 <= prerequisites.length <= numCourses * (numCourses - 1)
 * - All pairs [ai, bi] are distinct.
 *
 * Examples:
 * Input: numCourses = 2, prerequisites = [[1,0]]
 * Output: [0,1]
 * Explanation: Course 0 has in-degree 0 and must be taken before course 1 (prerequisite [1,0]),
 * giving the unique valid ordering [0, 1].
 *
 * Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
 * Output: []
 * Explanation: Courses 0 and 1 mutually depend on each other (cycle 0 -> 1 -> 0), so no valid
 * topological ordering exists and an empty array is returned.
 *
 * Technique: Topological Sort in a Directed Acyclic Graph (Kahn's BFS or DFS post-order).
 * (Graphs.md: "# Directed Graphs")
 */
public class P05_CourseScheduleII {

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        // TODO: Compute a topological ordering of the directed graph, or empty array if cyclic.
        return new int[0];
    }

    private static void runTest(String name, int numCourses, int[][] prerequisites, int[] expected) {
        int[] actual = findOrder(numCourses, prerequisites);
        String status = Arrays.equals(expected, actual) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%s, actual=%s%n",
                status, name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runTest("Two courses", 2, new int[][]{{1, 0}}, new int[]{0, 1});
        runTest("Three courses unique order", 3, new int[][]{{1, 0}, {2, 0}, {2, 1}}, new int[]{0, 1, 2});
        runTest("Four-course chain", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}}, new int[]{0, 1, 2, 3});
        runTest("Cycle returns empty", 2, new int[][]{{1, 0}, {0, 1}}, new int[]{});
        runTest("Single course", 1, new int[][]{}, new int[]{0});
    }
}
