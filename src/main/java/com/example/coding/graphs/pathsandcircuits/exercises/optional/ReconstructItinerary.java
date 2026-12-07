package com.example.coding.graphs.pathsandcircuits.exercises.optional;

import java.util.ArrayList;
import java.util.List;

/**
 * Reconstruct Itinerary (Classic Directed Eulerian Path).
 *
 * <p>Problem: You are given a list of airline {@code tickets} where
 * {@code tickets.get(i) = [from_i, to_i]} represents the departure and arrival airports of one
 * flight. Reconstruct the itinerary in order and return it.
 *
 * <p>All of the tickets belong to a person who departs from {@code "JFK"}, so the itinerary must
 * begin with {@code "JFK"}. If there are multiple valid itineraries, you should return the
 * itinerary that has the smallest lexical order when read as a single list.
 * You may assume all tickets form at least one valid itinerary, and you must use all tickets once
 * and only once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= tickets.size() <= 300}</li>
 *   <li>{@code from_i.length() == 3}, {@code to_i.length() == 3}, uppercase English letters</li>
 *   <li>{@code from_i != to_i}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
 * Output: ["JFK","MUC","LHR","SFO","SJC"]
 * Explanation: Starting at "JFK", each airport has at most one outgoing ticket, forcing
 *              the unique chain "JFK" -> "MUC" -> "LHR" -> "SFO" -> "SJC" using all 4 tickets.
 *
 * Input:  tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
 * Output: ["JFK","ATL","JFK","SFO","ATL","SFO"]
 * Explanation: Valid 5-ticket routes include ["JFK","ATL","JFK","SFO","ATL","SFO"],
 *              ["JFK","ATL","SFO","ATL","JFK","SFO"], and ["JFK","SFO","ATL","JFK","ATL","SFO"].
 *              Choosing "ATL" over "SFO" at JFK and then "JFK" over "SFO" at ATL gives the lexically smallest one.
 * </pre>
 *
 * <p>Technique practised: Directed Eulerian Path using Hierholzer's algorithm with a min-heap /
 * sorted adjacency list for lexicographically smallest traversal (from {@code PathsAndCircuits.md},
 * section "Eulerian Path -> Implementation").
 */
public class ReconstructItinerary {

    /**
     * Reconstructs the lexicographically smallest itinerary starting from {@code "JFK"} using all tickets.
     *
     * @param tickets list of {@code [from, to]} pairs
     * @return ordered list of airport codes representing the complete itinerary
     */
    public static List<String> findItinerary(List<List<String>> tickets) {
        // TODO: Implement Hierholzer's algorithm on directed graph with min-heap neighbors.
        return new ArrayList<>();
    }

    private static void verify(String name, List<String> expected, List<String> actual) {
        boolean pass = expected.equals(actual);
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name + " | expected: " + expected + " | actual: " + actual);
    }

    public static void main(String[] args) {
        // 1. Simple linear chain
        verify("linear_chain",
                List.of("JFK", "MUC", "LHR", "SFO", "SJC"),
                findItinerary(List.of(
                        List.of("MUC", "LHR"),
                        List.of("JFK", "MUC"),
                        List.of("SFO", "SJC"),
                        List.of("LHR", "SFO"))));

        // 2. Multiple valid itineraries -> lexicographically smallest
        verify("lexicographical_tiebreak",
                List.of("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"),
                findItinerary(List.of(
                        List.of("JFK", "SFO"),
                        List.of("JFK", "ATL"),
                        List.of("SFO", "ATL"),
                        List.of("ATL", "JFK"),
                        List.of("ATL", "SFO"))));

        // 3. Dead-end lexicographically smaller branch ("KUL" has no outgoing edge, so must be visited last)
        verify("dead_end_first_lexically",
                List.of("JFK", "NRT", "JFK", "KUL"),
                findItinerary(List.of(
                        List.of("JFK", "KUL"),
                        List.of("JFK", "NRT"),
                        List.of("NRT", "JFK"))));

        // 4. Duplicate tickets between same pair of airports
        verify("duplicate_tickets",
                List.of("JFK", "AAA", "JFK", "AAA", "BBB"),
                findItinerary(List.of(
                        List.of("JFK", "AAA"),
                        List.of("AAA", "JFK"),
                        List.of("JFK", "AAA"),
                        List.of("AAA", "BBB"))));

        // 5. Edge case: single ticket
        verify("single_ticket",
                List.of("JFK", "LAX"),
                findItinerary(List.of(List.of("JFK", "LAX"))));
    }
}
