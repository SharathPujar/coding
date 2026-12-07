package com.example.coding.datastructures.stacks.exercises.must;

import java.util.Arrays;

/**
 * Evaluate Reverse Polish Notation (Postfix Expression Evaluation).
 *
 * <p>Given an array of strings {@code tokens} representing an arithmetic expression in Reverse
 * Polish Notation (postfix), evaluate the expression and return an integer representing its value.
 *
 * <p>Valid operators are {@code "+"}, {@code "-"}, {@code "*"}, and {@code "/"}. Each operand may
 * be an integer or another expression. Division between two integers truncates toward zero. The
 * input is guaranteed to be a valid RPN expression with no division by zero.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= tokens.length <= 10^4}</li>
 *   <li>{@code tokens[i]} is an operator or an integer in {@code [-200, 200]}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  tokens = ["2", "1", "+", "3", "*"]
 * Output: 9
 * Explanation: Push 2 and 1; "+" pops them for 2 + 1 = 3. Push 3; "*" pops 3 and 3 for ((2 + 1) * 3) = 9.
 *
 * Input:  tokens = ["4", "13", "5", "/", "+"]
 * Output: 6
 * Explanation: Push 4, 13, 5; "/" pops 13 and 5 for 13 / 5 = 2 (truncating toward zero), then "+" computes 4 + 2 = 6.
 * </pre>
 *
 * <p>Technique: Expression evaluation (Stacks.md -> Patterns -> Expression evaluation).
 */
public class EvaluateReversePolishNotation {

    /**
     * Evaluates an arithmetic expression given in Reverse Polish Notation.
     *
     * @param tokens array of operand and operator tokens
     * @return evaluated integer result
     */
    public static int evalRPN(String[] tokens) {
        // TODO: Implement RPN expression evaluation using a stack.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Basic addition and multiplication",
                new String[]{"2", "1", "+", "3", "*"}, 9);
        runTest("Division truncating toward zero",
                new String[]{"4", "13", "5", "/", "+"}, 6);
        runTest("Complex expression",
                new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}, 22);
        runTest("Single number (edge case)",
                new String[]{"42"}, 42);
        runTest("Negative numerator division",
                new String[]{"-7", "3", "/"}, -2);
        runTest("Negative denominator division",
                new String[]{"7", "-3", "/"}, -2);
        runTest("Subtraction operand order",
                new String[]{"5", "3", "-"}, 2);
    }

    private static void runTest(String name, String[] tokens, int expected) {
        int actual = evalRPN(tokens);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | input=%s | expected=%d | actual=%d%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(tokens), expected, actual);
    }
}
