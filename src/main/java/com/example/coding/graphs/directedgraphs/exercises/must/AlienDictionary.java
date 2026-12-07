package com.example.coding.graphs.directedgraphs.exercises.must;

import java.util.Arrays;

/**
 * Alien Dictionary
 *
 * <p>There is a new alien language that uses the English alphabet, though the order among the
 * letters is unknown. You are given a list of strings {@code words} from the alien language's
 * dictionary, where the strings in {@code words} are sorted lexicographically by the rules of this
 * new language.
 *
 * <p>Derive the order of letters in this language and return a string of all unique letters
 * appearing in {@code words} sorted in lexicographically increasing order. If there is no valid
 * solution (e.g. a cyclic ordering or a longer word appearing before its prefix), return {@code ""}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= words.length <= 100}</li>
 *   <li>{@code 1 <= words[i].length <= 100}</li>
 *   <li>{@code words[i]} consists of only lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  words = ["wrt", "wrf", "er", "ett", "rftt"]
 * Output: "wertf"
 * Explanation: Adjacent pairs give edges t -> f ("wrt"/"wrf"), w -> e ("wrf"/"er"),
 *              r -> t ("er"/"ett"), and e -> r ("ett"/"rftt"). Topological sort yields "wertf".
 *
 * Input:  words = ["z", "x", "z"]
 * Output: ""
 * Explanation: The order is invalid because z &lt; x and x &lt; z form a cycle.
 * </pre>
 *
 * <p>Technique: Topological Sort on Derived Precedence Graph — see {@code DirectedGraphs.md}
 * section "Topological Sort".
 */
public class AlienDictionary {

    public static String alienOrder(String[] words) {
        // TODO: Extract directed character edges from adjacent words and return a topological order.
        return "";
    }

    private static void checkCase(String name, String[] words, String expected) {
        String actual = alienOrder(words);
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=\"%s\", actual=\"%s\" (words=%s)%n",
                status, name, expected, actual, Arrays.toString(words));
    }

    public static void main(String[] args) {
        checkCase("classic five-letter alphabet",
                new String[]{"wrt", "wrf", "er", "ett", "rftt"}, "wertf");
        checkCase("two letters",
                new String[]{"z", "x"}, "zx");
        checkCase("cyclic contradiction",
                new String[]{"z", "x", "z"}, "");
        checkCase("invalid prefix ordering",
                new String[]{"abc", "ab"}, "");
        checkCase("three-letter order",
                new String[]{"ba", "bc", "ac", "cab"}, "bac");
        checkCase("caa aaa aab",
                new String[]{"caa", "aaa", "aab"}, "cab");
        checkCase("single-letter single word",
                new String[]{"z"}, "z");
    }
}
