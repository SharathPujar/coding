package com.example.coding.datastructures.hashtable.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Group Anagrams.
 *
 * <p>Given an array of strings {@code strs}, group the anagrams together. You can return the answer
 * in any order, and the strings within each group can also be in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= strs.length &lt;= 10^4</li>
 *   <li>0 &lt;= strs[i].length &lt;= 100</li>
 *   <li>{@code strs[i]} consists of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Output: [["bat"], ["nat", "tan"], ["ate", "eat", "tea"]]
 * Explanation: Grouping by sorted letters gives "abt" -> ["bat"], "ant" -> ["nat", "tan"],
 * and "aet" -> ["ate", "eat", "tea"].
 *
 * Input: strs = [""]
 * Output: [[""]]
 * Explanation: The single empty string "" forms one group containing itself.
 * </pre>
 *
 * <p>Technique: 4. Grouping Pattern (HashTable.md).
 */
public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        // TODO: Map canonical signature (e.g. sorted characters) -> list of original words.
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        check(
                "standard groups",
                groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}),
                List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea")));
        check("single empty string", groupAnagrams(new String[] {""}), List.of(List.of("")));
        check("single char", groupAnagrams(new String[] {"a"}), List.of(List.of("a")));
        check("empty array", groupAnagrams(new String[0]), List.of());
    }

    private static void check(
            String name, List<List<String>> actual, List<List<String>> expected) {
        List<List<String>> normActual = normalize(actual);
        List<List<String>> normExpected = normalize(expected);
        boolean pass = normActual != null && normActual.equals(normExpected);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(
                status + " [" + name + "] expected=" + normExpected + " actual=" + normActual);
    }

    private static List<List<String>> normalize(List<List<String>> groups) {
        if (groups == null) {
            return null;
        }
        List<List<String>> result = new ArrayList<>();
        for (List<String> group : groups) {
            List<String> copy = new ArrayList<>(group);
            Collections.sort(copy);
            result.add(copy);
        }
        result.sort(
                Comparator.comparingInt((List<String> g) -> g.size())
                        .thenComparing(g -> g.isEmpty() ? "" : g.get(0)));
        return result;
    }
}
