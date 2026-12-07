package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Infix to Prefix Notation Conversion.
 *
 * <p>Given a valid infix arithmetic expression containing non-negative integers (which may
 * have multiple digits), left-associative binary operators {@code '+'}, {@code '-'},
 * {@code '*'}, {@code '/'}, parentheses {@code '('}, {@code ')'}, and optional whitespace,
 * convert it into a single-space-separated prefix (Polish) expression string.
 *
 * <p>Note: When using the reverse -> postfix -> reverse method, preserve left-associativity
 * for equal-precedence operators (only pop operators with strictly higher precedence during
 * the reversed scan).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 10^4}</li>
 *   <li>All operators are left-associative; {@code '*', '/'} bind tighter than {@code '+', '-'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "3 + 5 * 2"
 * Output: "+ 3 * 5 2"
 * Explanation: '*' binds tighter than '+', so 5 * 2 converts to "* 5 2" first,
 *              and '+' is placed ahead of 3 and "* 5 2" to give "+ 3 * 5 2".
 *
 * Input:  "(3 + 5) * 2"
 * Output: "* + 3 5 2"
 * Explanation: Parentheses group 3 + 5 into "+ 3 5" first, and '*' precedes
 *              that subexpression and 2 to give "* + 3 5 2".
 * </pre>
 *
 * <p>Technique: Reverse expression (swap parentheses) -> modified Shunting-Yard -> reverse tokens
 * (see ExpressionEvaluation.md: "Intermediate Expression Evaluation — Convert Infix to Prefix Notation").
 */
public class InfixToPrefixConversion {

    public static String infixToPrefix(String expression) {
        // TODO: Implement infix-to-prefix conversion producing space-separated tokens.
        return "";
    }

    private static void check(String name, String expected, String actual) {
        String status = Objects.equals(expected, actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=\"" + expected + "\", actual=\"" + actual + "\"");
    }

    public static void main(String[] args) {
        check("precedence", "+ 3 * 5 2", infixToPrefix("3 + 5 * 2"));
        check("parentheses", "* + 3 5 2", infixToPrefix("(3 + 5) * 2"));
        check("left-associative subtraction", "- - 10 3 2", infixToPrefix("10 - 3 - 2"));
        check("multi-digit mixed ops", "- + 10 * 2 6 / 4 2", infixToPrefix("10 + 2 * 6 - 4 / 2"));
        check("single operand", "42", infixToPrefix("42"));
    }
}
