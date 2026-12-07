package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Evaluate Infix Boolean Expressions (AND, OR, NOT).
 *
 * <p>Given a valid infix boolean expression containing {@code "true"}, {@code "false"},
 * logical operators {@code "AND"}, {@code "OR"}, {@code "NOT"}, parentheses {@code '('},
 * {@code ')'}, and whitespace, evaluate and return its boolean result.
 *
 * <p>Operator precedence from highest to lowest:
 * <ol>
 *   <li>Parentheses {@code (...)}</li>
 *   <li>{@code NOT} (unary prefix, right-associative, e.g., {@code "NOT NOT true"})</li>
 *   <li>{@code AND} (binary, left-associative)</li>
 *   <li>{@code OR} (binary, left-associative)</li>
 * </ol>
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 10^4}</li>
 *   <li>Keywords {@code true}, {@code false}, {@code AND}, {@code OR}, {@code NOT} are case-sensitive.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "true AND false OR NOT false"
 * Output: true
 * Explanation: Precedence evaluates NOT first (NOT false = true), then AND
 *              (true AND false = false), then OR (false OR true = true).
 *
 * Input:  "true OR false AND false"
 * Output: true
 * Explanation: AND has higher precedence than OR, so (false AND false) = false
 *              is evaluated first, then (true OR false) = true.
 * </pre>
 *
 * <p>Technique: Recursive descent or two-stack parser respecting boolean operator precedence
 * (see ExpressionEvaluation.md: "Advanced Expression Evaluation — Evaluate Boolean Expressions
 * (AND, OR, NOT)").
 */
public class EvaluateInfixBooleanExpression {

    public static boolean evaluateBoolean(String expression) {
        // TODO: Implement infix boolean evaluator supporting true, false, NOT, AND, OR, and parentheses.
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("md example", true, evaluateBoolean("true AND false OR NOT false"));
        check("AND binds tighter than OR", true, evaluateBoolean("true OR false AND false"));
        check("parentheses override precedence", false, evaluateBoolean("(true OR false) AND false"));
        check("NOT over parenthesized expr", true, evaluateBoolean("NOT (true AND false)"));
        check("double negation", true, evaluateBoolean("NOT NOT true"));
        check("single literal", false, evaluateBoolean("false"));
    }
}
