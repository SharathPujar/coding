package com.example.coding.graphs.flowsandcuts.exercises.optional;

/**
 * Problem: Student School Assignment
 *
 * You are given numStudents students (labeled 0 to numStudents - 1),
 * an integer array schoolCapacities of length m where schoolCapacities[s]
 * is the maximum number of students school s can admit, and a 2D array
 * eligibleSchools where eligibleSchools[i] lists the indices of schools that
 * student i is eligible to attend.
 *
 * Each student can be admitted to at most one eligible school, and each school s can
 * admit at most schoolCapacities[s] students. Return the maximum total number of
 * students that can be placed.
 *
 * Constraints:
 * - 0 <= numStudents <= 200
 * - 0 <= schoolCapacities.length <= 200
 * - schoolCapacities[s] >= 0
 *
 * Examples:
 * Example 1:
 * numStudents = 4
 * schoolCapacities = [2, 1]
 * eligibleSchools = [[0, 1], [0], [0], [0, 1]]
 * Output: 3
 * Explanation: Total seats across both schools is 2 + 1 = 3. Assign students 1 and 2 (only
 * eligible for school 0) to school 0's 2 seats, and either student 0 or 3 to school 1's 1 seat.
 *
 * Example 2:
 * numStudents = 4
 * schoolCapacities = [1, 3]
 * eligibleSchools = [[0], [0], [0, 1], [1]]
 * Output: 3
 * Explanation: Students 0 and 1 can only attend school 0 (capacity 1), so only one of them
 * can be placed there; students 2 and 3 both go to school 1 (capacity 3), leaving 1 seat unused.
 *
 * Technique: Maximum Bipartite Flow (source -> students capacity 1, student -> school
 * capacity 1, school -> sink capacity schoolCapacities[s])
 * (FlowsAndCuts.md: "Applications - Maximum Bipartite Flow", "Ford-Fulkerson Algorithm").
 */
public class P04_StudentSchoolAssignment {

    /**
     * Computes the maximum number of students that can be placed in eligible schools without
     * exceeding any school's seat capacity.
     *
     * @param numStudents      number of students
     * @param schoolCapacities seat capacity of each school
     * @param eligibleSchools  eligibleSchools[i] lists schools student i can attend
     * @return maximum number of placed students
     */
    public static int maxStudentsPlaced(
            int numStudents, int[] schoolCapacities, int[][] eligibleSchools) {
        // TODO: Build the capacitated bipartite flow network and compute maximum flow.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("Multi-seat schools reach full capacity", 3, maxStudentsPlaced(
                4,
                new int[]{2, 1},
                new int[][]{{0, 1}, {0}, {0}, {0, 1}}
        ));

        check("All four students placed across two schools", 4, maxStudentsPlaced(
                4,
                new int[]{2, 2},
                new int[][]{{0, 1}, {0}, {1}, {0, 1}}
        ));

        check("One school over-subscribed despite spare capacity elsewhere", 3, maxStudentsPlaced(
                4,
                new int[]{1, 3},
                new int[][]{{0}, {0}, {0, 1}, {1}}
        ));

        check("School with zero capacity", 1, maxStudentsPlaced(
                2,
                new int[]{0, 2},
                new int[][]{{0}, {0, 1}}
        ));

        check("Student with no eligible schools", 2, maxStudentsPlaced(
                3,
                new int[]{2, 2},
                new int[][]{{}, {0}, {1}}
        ));

        check("Zero students", 0, maxStudentsPlaced(
                0,
                new int[]{2},
                new int[][]{}
        ));
    }
}
