package com.example.coding.graphs.directedgraphs.exercises.optional;

import java.util.Arrays;

/**
 * Course Schedule II
 *
 * <p>There are a total of {@code numCourses} courses you have to take, labeled from {@code 0} to
 * {@code numCourses - 1}. You are given an array {@code prerequisites} where
 * {@code prerequisites[i] = [a, b]} indicates that you must take course {@code b} first if you
 * want to take course {@code a} (directed edge {@code b -> a}).
 *
 * <p>Return the ordering of courses you should take to finish all courses. If there are many valid
 * answers, return any of them. If it is impossible to finish all courses, return an empty array.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= numCourses <= 2000}</li>
 *   <li>{@code 0 <= prerequisites.length <= numCourses * (numCourses - 1)}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  numCourses = 2, prerequisites = [[1, 0]]
 * Output: [0, 1]
 * Explanation: Edge 0 -> 1 requires taking course 0 before course 1, yielding [0, 1].
 *
 * Input:  numCourses = 4, prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]
 * Output: [0, 1, 2, 3] (or [0, 2, 1, 3])
 * Explanation: Course 0 has no prerequisites and unlocks courses 1 and 2 (taken in either order),
 *              and course 3 requires both 1 and 2 to be completed first.
 *
 * Input:  numCourses = 2, prerequisites = [[1, 0], [0, 1]]
 * Output: []
 * Explanation: Courses 0 and 1 form a cycle (0 -> 1 -> 0), so no valid ordering exists.
 * </pre>
 *
 * <p>Technique: Topological Sort (DFS post-order stack or Kahn's BFS with cycle check) — see
 * {@code DirectedGraphs.md} section "Topological Sort".
 */
public class CourseScheduleII {

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        // TODO: Compute a valid topological ordering of courses, or return new int[0] on a cycle.
        return new int[0];
    }

    private static boolean isValidTopologicalOrder(int numCourses, int[][] prerequisites, int[] order) {
        if (order == null || order.length != numCourses) {
            return false;
        }
        int[] pos = new int[numCourses];
        Arrays.fill(pos, -1);
        for (int i = 0; i < numCourses; i++) {
            int course = order[i];
            if (course < 0 || course >= numCourses || pos[course] != -1) {
                return false;
            }
            pos[course] = i;
        }
        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            if (pos[prereq] > pos[course]) {
                return false;
            }
        }
        return true;
    }

    private static void checkCase(String name, int numCourses, int[][] prerequisites,
                                  boolean expectPossible, String expectedDesc) {
        int[] actual = findOrder(numCourses, prerequisites);
        boolean passed = expectPossible
                ? isValidTopologicalOrder(numCourses, prerequisites, actual)
                : (actual != null && actual.length == 0);
        String status = passed ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%s, actual=%s%n",
                status, name, expectedDesc, Arrays.toString(actual));
    }

    public static void main(String[] args) {
        checkCase("two courses", 2, new int[][]{{1, 0}}, true, "[0, 1]");
        checkCase("diamond DAG", 4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}},
                true, "valid topological order (e.g. [0, 1, 2, 3])");
        checkCase("two-node cycle", 2, new int[][]{{1, 0}, {0, 1}}, false, "[]");
        checkCase("single course", 1, new int[][]{}, true, "[0]");
        checkCase("independent courses", 3, new int[][]{},
                true, "valid topological order of [0, 1, 2]");
        checkCase("three-node cycle", 3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, false, "[]");
        checkCase("linear chain", 5, new int[][]{{1, 0}, {2, 1}, {3, 2}, {4, 3}},
                true, "[0, 1, 2, 3, 4]");
    }
}
