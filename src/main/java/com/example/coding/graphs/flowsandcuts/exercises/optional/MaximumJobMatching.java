package com.example.coding.graphs.flowsandcuts.exercises.optional;

/**
 * Problem: Maximum Job Matching
 *
 * <p>You are given {@code numWorkers} workers (labeled {@code 0} to {@code numWorkers - 1}),
 * {@code numJobs} jobs (labeled {@code 0} to {@code numJobs - 1}), and a boolean matrix
 * {@code qualified} of size {@code numWorkers x numJobs} where {@code qualified[w][j]} is
 * {@code true} if worker {@code w} is qualified for job {@code j}.
 *
 * <p>Each worker can be assigned to at most one job, and each job can be assigned to at most
 * one worker. Return the maximum number of jobs that can be assigned.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= numWorkers, numJobs <= 200}</li>
 *   <li>{@code qualified.length == numWorkers}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Example 1:
 *   numWorkers = 3, numJobs = 3
 *   qualified = [
 *     [true, true, false],
 *     [true, false, false],
 *     [false, true, true]
 *   ]
 *   Output: 3
 *   Explanation: Worker 1 is only qualified for job 0, so assign worker 1 -> job 0.
 *     That forces worker 0 -> job 1 (its other option) and leaves job 2 for worker 2
 *     (worker 2 -> job 2), matching all 3 workers to distinct jobs.
 *
 * Example 2:
 *   numWorkers = 3, numJobs = 1
 *   qualified = [[true], [true], [true]]
 *   Output: 1
 *   Explanation: All three workers (0, 1, 2) are qualified for job 0, which is the only
 *     available job. Because each job can take at most one worker, only 1 job can be assigned.
 * </pre>
 *
 * <p>Technique: Bipartite Matching via Maximum Flow (unit-capacity edges from source to workers,
 * workers to qualified jobs, and jobs to sink)
 * (FlowsAndCuts.md: "Applications - Bipartite Matching", "Ford-Fulkerson Algorithm").
 */
public class MaximumJobMatching {

    /**
     * Computes the maximum cardinality matching between workers and jobs.
     *
     * @param numWorkers number of workers
     * @param numJobs    number of jobs
     * @param qualified  qualified[w][j] is true if worker w can do job j
     * @return maximum number of matched worker-job pairs
     */
    public static int maxJobsAssigned(int numWorkers, int numJobs, boolean[][] qualified) {
        // TODO: Model as a unit-capacity flow network and compute max flow from source to sink.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("Augmenting path needed for perfect matching", 3, maxJobsAssigned(
                3, 3,
                new boolean[][]{
                        {true, true, false},
                        {true, false, false},
                        {false, true, true}
                }
        ));

        check("All workers compete for single job", 1, maxJobsAssigned(
                3, 1,
                new boolean[][]{{true}, {true}, {true}}
        ));

        check("Hall condition bottleneck (3 workers want 2 jobs)", 3, maxJobsAssigned(
                4, 4,
                new boolean[][]{
                        {true, true, false, false},
                        {true, true, false, false},
                        {true, true, false, false},
                        {false, false, true, true}
                }
        ));

        check("No worker qualified for any job", 0, maxJobsAssigned(
                2, 2,
                new boolean[][]{{false, false}, {false, false}}
        ));

        check("Zero workers", 0, maxJobsAssigned(
                0, 3,
                new boolean[0][3]
        ));
    }
}
