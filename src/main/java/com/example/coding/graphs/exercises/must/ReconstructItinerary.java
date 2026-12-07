package com.example.coding.graphs.exercises.must;

import java.util.List;

/**
 * Reconstruct Itinerary
 *
 * <p>You are given a list of airline {@code tickets} where {@code tickets[i] = [from, to]}
 * represent the departure and arrival airports of one flight. Reconstruct the itinerary
 * in order and return it.
 * All of the tickets belong to a man who departs from {@code "JFK"}, so the itinerary
 * must begin with {@code "JFK"}. If there are multiple valid itineraries, return the
 * itinerary that has the smallest lexical order when read as a single string.
 * You may assume all tickets form at least one valid itinerary and must use every ticket
 * exactly once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= tickets.length &lt;= 300</li>
 *   <li>{@code from} and {@code to} consist of 3 uppercase English letters, and {@code from != to}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
 * Output: ["JFK","MUC","LHR","SFO","SJC"]
 * Explanation: Starting at "JFK", each airport has a single outgoing ticket, forming the
 * unique chain JFK -> MUC -> LHR -> SFO -> SJC.
 *
 * Input: tickets = [["JFK","KUL"],["JFK","NRT"],["NRT","JFK"]]
 * Output: ["JFK","NRT","JFK","KUL"]
 * Explanation: From "JFK", taking "KUL" first strands the remaining tickets because "KUL"
 * has no outgoing flights. Visiting JFK -> NRT -> JFK first and then JFK -> KUL uses all tickets.
 * </pre>
 *
 * <p>Technique: Eulerian Path in a directed multigraph (Hierholzer's algorithm with min-heap).
 * (Graphs.md: "# Paths and Circuits")
 */
public class ReconstructItinerary {

    public static List<String> findItinerary(List<List<String>> tickets) {
        // TODO: Implement Hierholzer's algorithm to find the lexicographically smallest Eulerian path.
        return List.of();
    }

    private static void runTest(String name, List<List<String>> tickets, List<String> expected) {
        List<String> actual = findItinerary(tickets);
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%s, actual=%s%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Linear itinerary",
                List.of(List.of("MUC", "LHR"), List.of("JFK", "MUC"), List.of("SFO", "SJC"), List.of("LHR", "SFO")),
                List.of("JFK", "MUC", "LHR", "SFO", "SJC"));
        runTest("Lexicographical choice with cycle",
                List.of(List.of("JFK", "SFO"), List.of("JFK", "ATL"), List.of("SFO", "ATL"),
                        List.of("ATL", "JFK"), List.of("ATL", "SFO")),
                List.of("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"));
        runTest("Dead-end branch backtracking",
                List.of(List.of("JFK", "KUL"), List.of("JFK", "NRT"), List.of("NRT", "JFK")),
                List.of("JFK", "NRT", "JFK", "KUL"));
        runTest("Single ticket",
                List.of(List.of("JFK", "LAX")),
                List.of("JFK", "LAX"));
    }
}
