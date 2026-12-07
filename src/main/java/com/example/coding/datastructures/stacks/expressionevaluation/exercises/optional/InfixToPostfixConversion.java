package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Infix to Postfix (Reverse Polish Notation) Conversion.
 *
 * <p>Given a valid infix arithmetic expression containing non-negative integers (which may
 * have multiple digits), binary operators {@code '+'}, {@code '-'}, {@code '*'}, {@code '/'},
 * parentheses {@code '('}, {@code ')'}, and optional whitespace, convert it into a
 * single-space-separated postfix (RPN) expression string.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 10^4}</li>
 *   <li>All binary operators are left-associative, with {@code '*', '/'} having higher
 *       precedence than {@code '+', '-'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "3 + 5 * 2"
 * Output: "3 5 2 * +"
 * Explanation: Operands 3, 5, 2 are emitted in order; '*' has higher precedence
 *              than '+', so '*' is popped before '+' at the end.
 *
 * Input:  "(3 + 5) * 2"
 * Output: "3 5 + 2 *"
 * Explanation: Parentheses force '+' to pop at ')' yielding "3 5 +",
 *              before 2 and '*' are appended to form "3 5 + 2 *".
 * </pre>
 *
 * <p>Technique: Shunting-Yard Algorithm with an operator stack
 * (see ExpressionEvaluation.md: "Intermediate Expression Evaluation — Convert Infix Expression
 * to Postfix (Reverse Polish Notation - RPN)").
 */
public class InfixToPostfixConversion {

    public static String infixToPostfix(String expression) {
        // TODO: Implement Shunting-Yard conversion from infix to space-separated postfix.
        return "";
    }

    private static void check(String name, String expected, String actual) {
        String status = Objects.equals(expected, actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=\"" + expected + "\", actual=\"" + actual + "\"");
    }

    public static void main(String[] args) {
        check("precedence", "3 5 2 * +", infixToPostfix("3 + 5 * 2"));
        check("parentheses override", "3 5 + 2 *", infixToPostfix("(3 + 5) * 2"));
        check("multi-digit and left-assoc", "10 2 6 * + 4 2 / -", infixToPostfix("10 + 2 * 6 - 4 / 2"));
        check("nested parentheses", "1 2 + 3 4 - * 5 /", infixToPostfix("((1 + 2) * (3 - 4)) / 5"));
        check("single operand", "42", infixToPostfix("42"));
    }
}
