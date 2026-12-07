package com.example.coding.graphs.exercises.optional;

/**
 * Find the Town Judge
 *
 * <p>In a town, there are {@code n} people labeled from {@code 1} to {@code n}.
 * There is a rumor that one of these people is secretly the town judge.
 * If the town judge exists, then:
 * <ol>
 *   <li>The town judge trusts nobody.</li>
 *   <li>Everybody (except for the town judge) trusts the town judge.</li>
 *   <li>There is exactly one person that satisfies properties 1 and 2.</li>
 * </ol>
 * Given an edge list {@code trust} where {@code trust[i] = [a, b]} represents that person
 * {@code a} trusts person {@code b}, return the label of the town judge if they exist
 * and can be identified, or {@code -1} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 1000</li>
 *   <li>0 &lt;= trust.length &lt;= 10^4</li>
 *   <li>All pairs in trust are unique and {@code a != b}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 2, trust = [[1,2]]
 * Output: 2
 * Explanation: Person 2 trusts nobody (out-degree 0) and is trusted by everyone else
 * (person 1, in-degree 1 = n - 1), so person 2 is the judge.
 *
 * Input: n = 3, trust = [[1,3],[2,3],[3,1]]
 * Output: -1
 * Explanation: Person 3 is trusted by both 1 and 2, but trusts person 1 ([3,1], out-degree 1),
 * while 1 and 2 each trust 3, so nobody satisfies both conditions.
 * </pre>
 *
 * <p>Technique: Edge List representation and in-degree / out-degree counting in a directed graph.
 * (Graphs.md: "# Representation")
 */
public class FindTownJudge {

    public static int findJudge(int n, int[][] trust) {
        // TODO: Compute net trust degree (in-degree - out-degree) from the edge list.
        return -1;
    }

    private static void runTest(String name, int n, int[][] trust, int expected) {
        int actual = findJudge(n, trust);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Two people", 2, new int[][]{{1, 2}}, 2);
        runTest("Three people valid judge", 3, new int[][]{{1, 3}, {2, 3}}, 3);
        runTest("Judge trusts someone", 3, new int[][]{{1, 3}, {2, 3}, {3, 1}}, -1);
        runTest("Chain without universal trust", 3, new int[][]{{1, 2}, {2, 3}}, -1);
        runTest("Single person no trust edges", 1, new int[][]{}, 1);
        runTest("Two people no trust edges", 2, new int[][]{}, -1);
    }
}
