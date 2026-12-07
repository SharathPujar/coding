package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.optional;

/**
 * Minimum Difficulty of a Job Schedule.
 *
 * <p>You want to schedule a list of jobs in {@code d} days. Jobs are dependent: to work on the
 * {@code i}-th job, you must finish all jobs {@code j} with {@code 0 <= j < i}. You must finish at
 * least one job every day. The difficulty of a job schedule is the sum of difficulties of each of
 * the {@code d} days, where the difficulty of a day is the maximum difficulty of any job done on
 * that day. Return the minimum difficulty of a job schedule, or {@code -1} if no valid schedule
 * exists.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= jobDifficulty.length <= 300}</li>
 *   <li>{@code 0 <= jobDifficulty[i] <= 1000}</li>
 *   <li>{@code 1 <= d <= 10}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: jobDifficulty = [6, 5, 4, 3, 2, 1], d = 2
 * Output: 7
 * Explanation: Schedule jobs [6, 5, 4, 3, 2] on day 1 (max = 6) and job [1] on day 2 (max = 1),
 *              giving minimum total difficulty 6 + 1 = 7 (any earlier split leaves >= 2 on day 2).
 *
 * Input: jobDifficulty = [9, 9, 9], d = 4
 * Output: -1
 * Explanation: There are only 3 jobs for d = 4 days, so it is impossible to finish at least
 *              one job every day.
 * </pre>
 *
 * <p>Technique practised: 2D DP partitioning a sequence into {@code d} contiguous segments
 * ({@code dp[day][index]}), analogous to bounded-transaction partitioning (MultiDimensions.md -
 * "Best Time to Buy and Sell Stock IV" &amp; Problems List).
 */
public class MinimumDifficultyOfAJobSchedule {

    /**
     * Returns the minimum total difficulty of scheduling all jobs across {@code d} days, or
     * {@code -1} if impossible.
     *
     * @param jobDifficulty array of job difficulties in dependency order
     * @param d             number of days
     * @return minimum schedule difficulty, or {@code -1}
     */
    public static int minDifficulty(int[] jobDifficulty, int d) {
        // TODO: Implement 2D DP where dp[day][i] is the min difficulty for first i jobs over `day` days.
        return 0;
    }

    public static void main(String[] args) {
        check("two days descending", new int[] {6, 5, 4, 3, 2, 1}, 2, 7);
        check("more days than jobs", new int[] {9, 9, 9}, 4, -1);
        check("exact one job per day", new int[] {1, 1, 1}, 3, 3);
        check("alternating peaks", new int[] {7, 1, 7, 1, 7, 1}, 3, 15);
        check("group peak with prefix", new int[] {6, 5, 10, 3, 2, 1}, 3, 13);
        check("single day", new int[] {3, 8, 2, 5}, 1, 8);
    }

    private static void check(String name, int[] jobDifficulty, int d, int expected) {
        int actual = minDifficulty(jobDifficulty, d);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
