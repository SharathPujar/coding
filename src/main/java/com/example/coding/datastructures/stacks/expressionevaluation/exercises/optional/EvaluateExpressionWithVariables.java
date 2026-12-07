package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Evaluate Arithmetic Expression with Variables.
 *
 * <p>Given a valid infix arithmetic expression string containing integer literals, variable
 * names (alphanumeric identifiers starting with a letter or {@code '_'}), operators
 * {@code '+'}, {@code '-'}, {@code '*'}, {@code '/'}, parentheses {@code '('}, {@code ')'},
 * and whitespace, together with a {@code Map<String, Integer>} mapping each variable name to
 * its integer value, evaluate the expression and return its integer result.
 * Integer division truncates toward zero.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 10^4}</li>
 *   <li>Every variable appearing in {@code expression} is present in {@code variables}.</li>
 *   <li>Variable values may be negative, zero, or positive; division by zero does not occur.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "a + b * c", variables = {a=2, b=3, c=4}
 * Output: 14
 * Explanation: Substituting variables gives 2 + 3 * 4; '*' binds tighter
 *              than '+', so 3 * 4 = 12 runs first, then 2 + 12 = 14.
 *
 * Input:  "(a + b) * c", variables = {a=2, b=3, c=4}
 * Output: 20
 * Explanation: Substituting variables gives (2 + 3) * 4; parentheses force
 *              2 + 3 = 5 first, then 5 * 4 = 20.
 * </pre>
 *
 * <p>Technique: Tokenization + HashMap variable resolution + Infix-to-Postfix (or stack) evaluation
 * (see ExpressionEvaluation.md: "Advanced Expression Evaluation — Implement a Custom Expression
 * Evaluator (with Variables)").
 */
public class EvaluateExpressionWithVariables {

    public static int evaluate(String expression, Map<String, Integer> variables) {
        // TODO: Tokenize expression, resolve variables via map, and evaluate respecting precedence and parentheses.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("md example", 14, evaluate("a + b * c", Map.of("a", 2, "b", 3, "c", 4)));
        check("parentheses with variables", 20, evaluate("(a + b) * c", Map.of("a", 2, "b", 3, "c", 4)));
        check("subtraction and division", 15, evaluate("x * y - z / 2", Map.of("x", 5, "y", 4, "z", 10)));
        check("multi-char vars and literals", 22,
                evaluate("alpha + beta * (gamma - 1)", Map.of("alpha", 10, "beta", 3, "gamma", 5)));
        check("negative variable value", -7, evaluate("a", Map.of("a", -7)));
        check("mixed negative variable arithmetic", -1, evaluate("a + b * 2", Map.of("a", -7, "b", 3)));
    }
}
