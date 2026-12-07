package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Satisfiability of Equality Equations.
 *
 * <p>Problem: You are given an array of strings {@code equations} that represent relationships
 * between variables where each string {@code equations[i]} has length 4 and takes one of two forms:
 * {@code "xi==yi"} or {@code "xi!=yi"}, where {@code xi} and {@code yi} are lowercase English letters.
 * Return {@code true} if it is possible to assign integers to variable names so as to satisfy all
 * the given equations, or {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= equations.length <= 500}</li>
 *   <li>{@code equations[i].length == 4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: equations = ["a==b","b!=a"]
 * Output: false
 * Explanation: "a==b" places a and b in the same equivalence class, which directly contradicts "b!=a".
 *
 * Input: equations = ["b==a","a==b"]
 * Output: true
 * Explanation: Both equations merge a and b into one class {a,b}, and there are no "!=" constraints
 * to contradict it.
 * </pre>
 *
 * <p>Technique: Usages &gt; Checking Equivalence Relations.
 */
public class SatisfiabilityOfEqualityEquations {

    /**
     * Determines whether all equality and inequality equations can be simultaneously satisfied.
     *
     * @param equations array of 4-character equations
     * @return {@code true} if satisfiable; {@code false} on contradiction
     */
    public static boolean equationsPossible(String[] equations) {
        // TODO: First union all '==' variable pairs, then verify no '!=' pair shares a representative.
        return false;
    }

    public static void main(String[] args) {
        check("Direct contradiction", new String[]{"a==b", "b!=a"}, false);
        check("Consistent equality", new String[]{"b==a", "a==b"}, true);
        check("Transitive equality", new String[]{"a==b", "b==c", "a==c"}, true);
        check("Transitive contradiction", new String[]{"a==b", "b!=c", "c==a"}, false);
        check("Self inequality", new String[]{"a!=a"}, false);
        check("Independent variables", new String[]{"c==c", "b==d", "x!=z"}, true);
    }

    private static void check(String name, String[] equations, boolean expected) {
        boolean actual = equationsPossible(equations);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (equations=%s): expected=%b, actual=%b%n",
                status, name, Arrays.toString(equations), expected, actual);
    }
}
