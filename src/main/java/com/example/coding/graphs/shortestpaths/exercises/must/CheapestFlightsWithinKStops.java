package com.example.coding.graphs.shortestpaths.exercises.must;

/**
 * Cheapest Flights Within K Stops (LeetCode 787).
 *
 * <p>There are {@code n} cities connected by some number of flights. You are given an array
 * {@code flights} where {@code flights[i] = [from_i, to_i, price_i]} indicates that there is a
 * flight from city {@code from_i} to city {@code to_i} with cost {@code price_i}.
 *
 * <p>Given three integers {@code src}, {@code dst}, and {@code k}, return the cheapest price from
 * {@code src} to {@code dst} with at most {@code k} stops. If there is no such route, return
 * {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 100}</li>
 *   <li>{@code 0 <= flights.length <= (n * (n - 1) / 2)}</li>
 *   <li>{@code 1 <= price_i <= 10^4}, no multiple flights between same pair, no self-loops</li>
 *   <li>{@code 0 <= src, dst, k < n}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
 * Output: 700
 * Explanation: With at most k = 1 stop (2 flights), route 0 -> 1 -> 3 costs 100 + 600 = 700;
 *              cheaper route 0 -> 1 -> 2 -> 3 (cost 400) uses 2 stops, exceeding k = 1.
 *
 * Input: n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
 * Output: 200
 * Explanation: Route 0 -> 1 -> 2 uses 1 stop (within k = 1) and costs 100 + 100 = 200,
 *              beating direct flight 0 -> 2 (cost 500).
 * </pre>
 *
 * <p>Technique: Bellman-Ford (bounded to {@code k + 1} relaxation rounds) — see
 * {@code ShortestPaths.md}, section "Bellman-Ford".
 */
public class CheapestFlightsWithinKStops {

    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // TODO: Implement using Bellman-Ford with at most k + 1 edge relaxation iterations
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("at most 1 stop picks costlier valid path", 700,
                findCheapestPrice(4,
                        new int[][]{{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}},
                        0, 3, 1));

        check("1 stop beats direct flight", 200,
                findCheapestPrice(3,
                        new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}},
                        0, 2, 1));

        check("k=0 allows only direct flights", 500,
                findCheapestPrice(3,
                        new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}},
                        0, 2, 0));

        check("unreachable within k stops", -1,
                findCheapestPrice(3,
                        new int[][]{{0, 1, 100}, {1, 2, 100}},
                        0, 2, 0));

        check("disconnected graph with cycle", -1,
                findCheapestPrice(4,
                        new int[][]{{0, 1, 50}, {1, 0, 50}, {2, 3, 50}},
                        0, 3, 2));

        check("source equals destination", 0,
                findCheapestPrice(2,
                        new int[][]{{0, 1, 100}},
                        0, 0, 0));
    }
}
