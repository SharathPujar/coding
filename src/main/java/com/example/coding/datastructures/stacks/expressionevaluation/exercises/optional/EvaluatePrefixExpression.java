package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Evaluate a Prefix Expression.
 *
 * <p>Given a valid space-separated prefix (Polish notation) arithmetic expression string
 * containing integers (possibly negative) and binary operators {@code "+"}, {@code "-"},
 * {@code "*"}, {@code "/"}, evaluate the expression and return its integer result.
 * Division between two integers truncates toward zero.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 10^4}</li>
 *   <li>Tokens are separated by single spaces.</li>
 *   <li>The expression is always valid and division by zero never occurs.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "+ 3 * 5 2"
 * Output: 13
 * Explanation: Scanning right-to-left pushes 2, 5; '*' pops 5 and 2 to push
 *              5 * 2 = 10; then '+' pops 3 and 10 to produce 3 + 10 = 13.
 *
 * Input:  "- - 10 3 2"
 * Output: 5
 * Explanation: Right-to-left pushes 2, 3, 10; inner '-' pops 10 then 3
 *              (10 - 3 = 7), and outer '-' pops 7 then 2 (7 - 2 = 5).
 * </pre>
 *
 * <p>Technique: Right-to-left traversal with an operand stack
 * (see ExpressionEvaluation.md: "Intermediate Expression Evaluation — Evaluate a Prefix Expression").
 */
public class EvaluatePrefixExpression {

    public static int evaluatePrefix(String expression) {
        // TODO: Implement right-to-left stack-based prefix expression evaluation.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("md example", 13, evaluatePrefix("+ 3 * 5 2"));
        check("addition inside multiplication", 16, evaluatePrefix("* + 3 5 2"));
        check("non-commutative subtraction", 5, evaluatePrefix("- - 10 3 2"));
        check("multi-digit mixed ops", 20, evaluatePrefix("- + 10 * 2 6 / 4 2"));
        check("negative division truncating toward zero", -2, evaluatePrefix("/ -13 5"));
        check("single operand", 42, evaluatePrefix("42"));
    }
}
