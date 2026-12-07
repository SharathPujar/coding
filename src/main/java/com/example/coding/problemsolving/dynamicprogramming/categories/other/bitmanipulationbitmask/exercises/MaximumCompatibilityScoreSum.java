package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises;

/**
 * Maximum Compatibility Score Sum
 *
 * <p>There is a survey that consists of {@code n} questions where each question's answer is either
 * {@code 0} or {@code 1}. The survey was given to {@code m} students and {@code m} mentors. The
 * compatibility score between a student and a mentor is the number of answers that are the same
 * for both of them. Each student must be assigned to one unique mentor. Return the maximum
 * compatibility score sum that can be achieved.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= m <= 8}, {@code 1 <= n <= 8}</li>
 *   <li>{@code students[i][k]} and {@code mentors[j][k]} are either {@code 0} or {@code 1}.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code students = [[1,1,0],[1,0,1],[0,0,1]], mentors = [[1,0,0],[0,0,1],[1,1,0]]}
 *       -&gt; Output: {@code 8}</li>
 *   <li>Input: {@code students = [[0,0],[0,0],[0,0]], mentors = [[1,1],[1,1],[1,1]]}
 *       -&gt; Output: {@code 0}</li>
 * </ul>
 *
 * <p>Technique practised: Assignment / Matching Bitmask DP using {@code Integer.bitCount(mask)}
 * (see {@code BitManipulationBitmask.md} - "Minimum XOR Sum of Two Arrays - Bitmask DP").
 */
public class MaximumCompatibilityScoreSum {

    public static int maxCompatibilitySum(int[][] students, int[][] mentors) {
        // TODO: Implement dp[mask] pairing student i = Integer.bitCount(mask) with unused mentor j.
        return 0;
    }

    private static void runTest(String name, int[][] students, int[][] mentors, int expected) {
        int actual = maxCompatibilitySum(students, mentors);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | m=%d | expected=%d | actual=%d%n",
                status, name, students.length, expected, actual);
    }

    public static void main(String[] args) {
        runTest("3 students 3 mentors",
                new int[][]{{1, 1, 0}, {1, 0, 1}, {0, 0, 1}},
                new int[][]{{1, 0, 0}, {0, 0, 1}, {1, 1, 0}},
                8);
        runTest("Zero compatibility",
                new int[][]{{0, 0}, {0, 0}, {0, 0}},
                new int[][]{{1, 1}, {1, 1}, {1, 1}},
                0);
        runTest("Single pair",
                new int[][]{{1, 0, 1}},
                new int[][]{{1, 1, 1}},
                2);
    }
}
