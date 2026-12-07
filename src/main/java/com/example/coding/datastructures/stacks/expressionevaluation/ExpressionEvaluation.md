# Expression Evaluation

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/155516930

## Expression Evaluation Problems

#### Approach

Expression evaluation problems vary in complexity, but they generally follow a **structured approach**. Below is a **step-by-step strategy** that applies to different types of expression evaluation problems, from arithmetic to boolean and regex-based parsing.

### 1\. Understand the Expression Format

Before designing a solution, ask:

- **What types of operators are involved?** (`+, -, *, /, (), AND, OR, NOT, etc.`)
- **Does it include functions?** (`sin(x), log(x), sqrt(x)`)
- **Does it involve variables?** (`a + b * c` with `a=5, b=3`)
- **Does it contain special characters?** (`Regex-based evaluation`)
- **Is the input guaranteed to be valid?** (Do we need error handling?)

**Example Categories:**

| **Type** | **Examples** |
| --- | --- |
| Arithmetic | `3 + 5 * 2 - 8` |
| Boolean | `true AND false OR NOT false` |
| Function-Based | `sin(30) + log(10) + sqrt(25)` |
| Regex-Based | `"a*b+c?"` |

### 2\. Choose the Right Evaluation Strategy

Depending on the expression type, different evaluation techniques apply.

### **Common Strategies**

| **Technique** | **Used For** | **Example** |
| --- | --- | --- |
| **Stack-Based Evaluation (Postfix/Infix)** | Arithmetic, Boolean, Variable-based | `3 + 5 * 2` → `3 5 2 * +` |
| **Recursive Parsing (Top-Down)** | Function-based expressions | `sin(30) + log(10)` |
| **Finite Automata (Regex Processing)** | Pattern matching expressions | `"a*b+c?"` |
| **Tokenization + Abstract Syntax Tree (AST)** | Compiling complex expressions | Custom interpreters |

---

### 3\. Break Down the Expression into Tokens

Every expression needs **tokenization**, where we break the input into meaningful units (numbers, operators, variables).

**Example: Tokenizing** `3 + 5 * 2`

```
Input: "3 + 5 * 2"
Tokens: ["3", "+", "5", "*", "2"]
```

### 4\. Convert Expression (If Necessary)

Some problems require converting the expression into a format that is easier to evaluate.

### **Convert Infix to Postfix (Reverse Polish Notation - RPN)**

Many expressions in infix notation (`3 + 5 * 2`) require conversion to **postfix (RPN)** (`3 5 2 * +`) for easier stack-based evaluation.

**Java Code for Infix to Postfix Conversion**:

```java
import java.util.*;

public class InfixToPostfix {
    private static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    public static String convertToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder output = new StringBuilder();

        for (char c : infix.toCharArray()) {
            if (Character.isDigit(c)) {
                output.append(c).append(" ");
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop()).append(" ");
                }
                stack.pop();  // Remove '('
            } else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                    output.append(stack.pop()).append(" ");
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }
        
        return output.toString().trim();
    }

    public static void main(String[] args) {
        System.out.println(convertToPostfix("3+5*2"));  // Output: "3 5 2 * +"
    }
}
```

### 5\. Evaluate the Expression

Once the expression is properly **tokenized** or **converted**, we evaluate it.

### **Postfix Expression Evaluation (Stack-Based)**

**Java Code for Postfix Evaluation**:

```
import java.util.*;

public class PostfixEvaluator {
    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        for (String token : expression.split(" ")) {
            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        String postfix = "3 5 2 * +";
        System.out.println(evaluatePostfix(postfix));  // Output: 13
    }
}
```

### 6\. Handle Edge Cases

Before finalizing the solution, make sure to account for: ✅ **Parentheses Handling:** `(3 + 5) * 2`  
✅ **Operator Precedence:** `3 + 5 * 2` should not be `(3 + 5) * 2`  
✅ **Invalid Expressions:** `3 + * 5` (should be rejected)  
✅ **Divide by Zero Errors:** `10 / 0`

### 7\. Optimize for Performance

- **Use efficient data structures**: Stacks, HashMaps for variables/functions.
- **Precompute constant subexpressions**: `2 + 3 * 4` can simplify to `2 + 12`.
- **Avoid redundant parsing**: Cache results where possible.

---

## **Summary: Step-by-Step Approach**

| **Step** | **What to Do?** | **Example Code?** |
| --- | --- | --- |
| 1. **Understand Expression Type** | Identify format, operators, functions | \- |
| 2. **Choose Evaluation Strategy** | Stack-based, recursive parsing, regex | \- |
| 3. **Tokenize Expression** | Break input into numbers, operators | ✅ Yes |
| 4. **Convert Expression (if needed)** | Convert infix to postfix (RPN) | ✅ Yes |
| 5. **Evaluate Expression** | Use stack-based or recursive parsing | ✅ Yes |
| 6. **Handle Edge Cases** | Parentheses, invalid input, division by zero | \- |
| 7. **Optimize Performance** | Precompute, caching, reduce redundant parsing | \- |

## Basic Expression Evaluation

#### Evaluate a Simple Arithmetic Expression (+ and - only)

#### **Problem Statement**

Given a string **expression** containing numbers and `+`, `-` operators, evaluate the result.  
Example:

```
Input: "3+5-2"
Output: 6

Input: "10-3+2"
Output: 9
```

#### **Approach**

- Iterate through the string and maintain a running **total**.
- Track the **current number** and the last **operator (**`+` **or** `-`**)**.
- When an operator is encountered, **apply the previous operation** and update the sign.
- Ignore spaces if present.

#### **Code**

```java
public class BasicCalculator {
    public static int evaluateSimple(String expression) {
        int total = 0, num = 0, sign = 1; // sign = 1 for '+', -1 for '-'
        
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');  // Forming the number
            } 
            else if (ch == '+' || ch == '-') {
                total += sign * num;  // Apply the last stored number
                num = 0;  // Reset num
                sign = (ch == '+') ? 1 : -1; // Update sign for next number
            }
        }
        total += sign * num;  // Apply last number
        return total;
    }

    public static void main(String[] args) {
        System.out.println(evaluateSimple("3+5-2"));  // Output: 6
        System.out.println(evaluateSimple("10-3+2")); // Output: 9
    }
}
```

#### **Time Complexity**: **O(n)**

(Single pass through the string)

#### Evaluate an Arithmetic Expression with +, -, *, /

#### **Problem Statement**

Given an expression containing numbers and operators (`+`, `-`, `*`, `/`), evaluate it respecting **operator precedence** (`*` and `/` have higher precedence than `+` and `-`).

#### **Example:**

```
Input: "3+5*2"
Output: 13

Input: "10+2*6-4/2"
Output: 20
```

#### **Approach**

- Use a **stack** to store numbers.
- Traverse the string and process numbers/operators:

  - If `+` or `-`, push the number to the stack.
  - If `*` or `/`, pop the last number, apply the operation, and push the result.
- At the end, sum up the numbers in the stack.

#### **Code**

```java
import java.util.Stack;

public class AdvancedCalculator {
    public static int evaluate(String expression) {
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char sign = '+'; // Default first sign is '+'
        
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');  // Form the number
            }
            
            if (!Character.isDigit(ch) && ch != ' ' || i == expression.length() - 1) {
                if (sign == '+') {
                    stack.push(num);
                } else if (sign == '-') {
                    stack.push(-num);
                } else if (sign == '*') {
                    stack.push(stack.pop() * num);
                } else if (sign == '/') {
                    stack.push(stack.pop() / num);
                }
                sign = ch;
                num = 0;
            }
        }
        
        int total = 0;
        while (!stack.isEmpty()) {
            total += stack.pop();
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(evaluate("3+5*2"));      // Output: 13
        System.out.println(evaluate("10+2*6-4/2")); // Output: 20
    }
}
```

#### **Time Complexity**: **O(n)**

(Single pass + stack operations)

#### Evaluate an Expression with Parentheses (+, -, *, /, ())

#### **Problem Statement**

Given an expression with **parentheses**, evaluate it while maintaining correct precedence.  
**Example:**

```
Input: "(3+(5-2)*2)"
Output: 9
```

#### **Approach**

- Use **two stacks**:

  - One for numbers
  - One for operators
- When encountering `(`, push current result and operator to stacks.
- When encountering `)`, evaluate and pop values from the stack.

#### **Code**

```java
import java.util.Stack;

public class ParenthesesCalculator {
    public static int evaluateWithParentheses(String expression) {
        Stack<Integer> stack = new Stack<>();
        int num = 0, result = 0, sign = 1;
        
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            } 
            else if (ch == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } 
            else if (ch == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } 
            else if (ch == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } 
            else if (ch == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop();  // Apply sign before '('
                result += stack.pop();  // Add previous result
            }
        }
        result += sign * num;  // Apply last num
        return result;
    }

    public static void main(String[] args) {
        System.out.println(evaluateWithParentheses("(3+(5-2)*2)"));  // Output: 9
    }
}
```

#### **Time Complexity**: **O(n)**

(Stack operations are constant time)

### Summary

| **Problem** | **Approach** | **Time Complexity** |
| --- | --- | --- |
| `+`, `-` only | Traverse, track sign & sum | O(n) |
| `+`, `-`, `*`, `/` | Use a stack for precedence | O(n) |
| `+`, `-`, `*`, `/`, `()` (Parentheses) | Use two stacks (operators, values) | O(n) |

## Intermediate Expression Evaluation

These problems involve **converting and evaluating expressions** with different notations such as **infix, postfix, and prefix**. They also introduce concepts like **operator precedence**, **associativity**, and **stack-based evaluation**.

#### Convert Infix Expression to Postfix (Reverse Polish Notation - RPN)

#### **Problem Statement**

Given an arithmetic expression in **infix notation** (e.g., `"3 + 5 * 2"`), convert it to **postfix notation** (Reverse Polish Notation, RPN) where operators follow operands.

**Example:**

```
Input: "3 + 5 * 2"
Output: "3 5 2 * +"
```

#### **Approach:**

- Use the **Shunting-Yard Algorithm** (uses a stack).
- **Steps:**

  1. If the token is a **number**, append it to the output.
  2. If the token is an **operator** (`+`, `-`, `*`, `/`):

     - Pop operators from the stack **until** a lower precedence operator is found.
     - Push the current operator onto the stack.
  3. If it's a **left parenthesis** `(`, push it onto the stack.
  4. If it's a **right parenthesis** `)`, pop from the stack **until** `(` **is found**.
  5. After traversal, **pop remaining operators** from the stack.

#### **Code**

```java
import java.util.Stack;

public class InfixToPostfix {
    public static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    public static String infixToPostfix(String expression) {
        Stack<Character> stack = new Stack<>();
        StringBuilder output = new StringBuilder();

        for (char ch : expression.toCharArray()) {
            if (Character.isDigit(ch)) {
                output.append(ch).append(" ");
            } 
            else if (ch == '(') {
                stack.push(ch);
            } 
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop()).append(" ");
                }
                stack.pop(); // Pop '('
            } 
            else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
                    output.append(stack.pop()).append(" ");
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }
        return output.toString().trim();
    }

    public static void main(String[] args) {
        System.out.println(infixToPostfix("3+5*2"));  // Output: "3 5 2 * +"
    }
}
```

#### **Time Complexity**: **O(n)** (one pass through expression)

#### Convert Infix to Prefix Notation

#### **Problem Statement**

Convert an **infix expression** (e.g., `"3 + 5 * 2"`) to **prefix notation** (`+ 3 * 5 2`).

**Example:**

```
Input: "3 + 5 * 2"
Output: "+ 3 * 5 2"
```

#### **Approach**

1. **Reverse** the infix expression.
2. Replace `(` with `)` and vice versa.
3. Convert it to **postfix** using the **Shunting-Yard Algorithm**.
4. **Reverse** the resulting postfix expression to get prefix notation.

#### **Code**

```java
public class InfixToPrefix {
    public static String reverse(String expr) {
        StringBuilder sb = new StringBuilder(expr).reverse();
        return sb.toString().replace('(', '#').replace(')', '(').replace('#', ')');
    }

    public static String infixToPrefix(String expression) {
        String reversed = reverse(expression);
        String postfix = InfixToPostfix.infixToPostfix(reversed);
        return new StringBuilder(postfix).reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(infixToPrefix("3+5*2"));  // Output: "+3*52"
    }
}
```

#### **Time Complexity**: **O(n)**

#### Evaluate a Postfix Expression

#### **Problem Statement**

Evaluate an **expression in postfix notation (RPN)**.

**Example:**

```
Input: "3 5 2 * +"
Output: 13
```

#### **Approach**

- Use a **stack** to store operands.
- Traverse the expression:

  - If the token is a **number**, push it to the stack.
  - If the token is an **operator**, pop two operands, apply the operation, and push the result back.

#### **Code**

```java
public class PostfixEvaluator {
    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();

        for (String token : expression.split(" ")) {
            if (token.matches("\\d+")) {  // If token is a number
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println(evaluatePostfix("3 5 2 * +"));  // Output: 13
    }
}
```

#### **Time Complexity**: **O(n)**

#### Evaluate a Prefix Expression

#### **Problem Statement**

Evaluate an **expression in prefix notation** (operators come before operands).

**Example:**

```
Input: "+ 3 * 5 2"
Output: 13
```

#### **Approach**

- Use a **stack** and **traverse the expression from right to left**.
- If a number is found, push it onto the stack.
- If an operator is found, pop two numbers, apply the operation, and push the result.

#### **Code**

```java
public class PrefixEvaluator {
    public static int evaluatePrefix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.split(" ");
        
        for (int i = tokens.length - 1; i >= 0; i--) {
            if (tokens[i].matches("\\d+")) {
                stack.push(Integer.parseInt(tokens[i]));
            } else {
                int a = stack.pop();
                int b = stack.pop();
                switch (tokens[i]) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println(evaluatePrefix("+ 3 * 5 2"));  // Output: 13
    }
}
```

#### **Time Complexity**: **O(n)**

### Summary

| **Problem** | **Approach** | **Time Complexity** |
| --- | --- | --- |
| Infix to Postfix | Shunting Yard Algorithm + Stack | O(n) |
| Infix to Prefix | Reverse → Postfix → Reverse | O(n) |
| Evaluate Postfix | Stack-based evaluation | O(n) |
| Evaluate Prefix | Reverse traverse + Stack | O(n) |

## Advanced Expression Evaluation

These problems go beyond simple arithmetic and involve **complex parsing techniques**, **recursion**, and **data structures** like **stacks** and **hashmaps**.

#### Evaluate Expressions with Functions (sin, cos, log, etc.)

#### **Problem Statement**

Evaluate an expression that includes mathematical functions such as `sin(x)`, `cos(x)`, `log(x)`, and `sqrt(x)`.

**Example:**

```
Input: "sin(30) + log(10) + sqrt(25)"
Output: 0.5 + 1 + 5 = 6.5
```

#### **Approach**

- Use a **recursive parser** that:

  1. **Tokenizes** the input.
  2. Recognizes functions (`sin`, `cos`, etc.).
  3. Recursively evaluates function arguments.
- Use a **HashMap** to store function implementations.

#### **Code**

```java
import java.util.*;

public class FunctionEvaluator {
    private static Map<String, java.util.function.Function<Double, Double>> functions = new HashMap<>();
    
    static {
        functions.put("sin", Math::sin);
        functions.put("cos", Math::cos);
        functions.put("log", Math::log10);
        functions.put("sqrt", Math::sqrt);
    }

    public static double evaluateFunction(String expr) {
        expr = expr.replaceAll("\\s+", "");  // Remove spaces
        return parseExpression(new Scanner(expr));
    }

    private static double parseExpression(Scanner scanner) {
        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        while (scanner.hasNext()) {
            if (scanner.hasNextDouble()) {
                values.push(scanner.nextDouble());
            } else {
                String token = scanner.findInLine("[a-zA-Z]+|\\(|\\)|[-+*/]");
                if (functions.containsKey(token)) {
                    scanner.next("\\(");  // Consume '('
                    double value = parseExpression(scanner);
                    values.push(functions.get(token).apply(Math.toRadians(value))); // Convert degrees to radians
                    scanner.next("\\)");  // Consume ')'
                } else if (token.equals("(")) {
                    values.push(parseExpression(scanner));
                } else if (token.equals(")")) {
                    break;
                } else {
                    operators.push(token.charAt(0));
                }
            }
        }
        return values.pop();
    }

    public static void main(String[] args) {
        System.out.println(evaluateFunction("sin(30) + log(10) + sqrt(25)"));  // Output: 6.5
    }
}
```

#### **Time Complexity**: **O(n)**

(Each function call is processed in a single pass)

#### Evaluate Boolean Expressions (AND, OR, NOT)

#### **Problem Statement**

Evaluate a boolean expression with operators like `AND`, `OR`, and `NOT`.

**Example:**

```
Input: "true AND false OR NOT false"
Output: true
```

#### **Approach**

- Use a **recursive parser**:

  1. Parse tokens (`true`, `false`, `AND`, `OR`, `NOT`).
  2. Apply `NOT` immediately.
  3. Process `AND` and `OR` using precedence.

#### **Code**

```java
import java.util.*;

public class BooleanEvaluator {
    public static boolean evaluateBoolean(String expr) {
        expr = expr.replaceAll("\\s+", "");  // Remove spaces
        return parseExpression(new Scanner(expr));
    }

    private static boolean parseExpression(Scanner scanner) {
        Stack<Boolean> values = new Stack<>();
        Stack<String> operators = new Stack<>();

        while (scanner.hasNext()) {
            String token = scanner.findInLine("true|false|AND|OR|NOT|\\(|\\)");
            if (token.equals("true") || token.equals("false")) {
                values.push(Boolean.parseBoolean(token));
            } else if (token.equals("NOT")) {
                values.push(!parseExpression(scanner));
            } else if (token.equals("(")) {
                values.push(parseExpression(scanner));
            } else if (token.equals(")")) {
                break;
            } else {
                operators.push(token);
            }
        }

        while (!operators.isEmpty()) {
            String op = operators.pop();
            boolean b = values.pop();
            boolean a = values.pop();
            if (op.equals("AND")) values.push(a && b);
            else if (op.equals("OR")) values.push(a || b);
        }

        return values.pop();
    }

    public static void main(String[] args) {
        System.out.println(evaluateBoolean("true AND false OR NOT false"));  // Output: true
    }
}
```

#### **Time Complexity**: **O(n)**

#### Implement a Custom Expression Evaluator (with Variables)

#### **Problem Statement**

Evaluate expressions that include **variables**.

**Example:**

```
Input: "a + b * c"
Variables: {a = 2, b = 3, c = 4}
Output: 14
```

#### **Approach**

- Use a **HashMap** to store variable values.
- Replace variables with their values before evaluation.
- Convert infix to postfix, then evaluate.

#### **Code**

```java
import java.util.*;

public class ExpressionEvaluator {
    private static Map<String, Integer> variables = new HashMap<>();

    public static int evaluateWithVariables(String expr, Map<String, Integer> varMap) {
        variables = varMap;
        String postfix = infixToPostfix(expr);
        return evaluatePostfix(postfix);
    }

    private static String infixToPostfix(String expression) {
        Stack<Character> stack = new Stack<>();
        StringBuilder output = new StringBuilder();

        for (char ch : expression.toCharArray()) {
            if (Character.isLetter(ch)) {
                output.append(variables.get(String.valueOf(ch))).append(" ");
            } else if (Character.isDigit(ch)) {
                output.append(ch).append(" ");
            } else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
                    output.append(stack.pop()).append(" ");
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }
        return output.toString().trim();
    }

    private static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();

        for (String token : expression.split(" ")) {
            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            }
        }
        return stack.pop();
    }

    private static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    public static void main(String[] args) {
        Map<String, Integer> variables = new HashMap<>();
        variables.put("a", 2);
        variables.put("b", 3);
        variables.put("c", 4);

        System.out.println(evaluateWithVariables("a + b * c", variables));  // Output: 14
    }
}
```

#### **Time Complexity**: **O(n)**

### Summary

| **Problem** | **Approach** | **Time Complexity** |
| --- | --- | --- |
| **Functions (**`sin`**,** `log`**)** | Recursive parser + HashMap | O(n) |
| **Boolean Expressions (**`AND`**,** `OR`**)** | Recursive parser + Stack | O(n) |
| **Custom Variables (**`a + b * c`**)** | HashMap + Postfix evaluation | O(n) |

