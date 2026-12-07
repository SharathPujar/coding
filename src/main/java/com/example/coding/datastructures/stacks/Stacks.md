# Stacks

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/4980882

## Concept

A simple Last In First Out (LIFO) data structure with O(1) push and pop operations.

## Patterns

### Expression evaluation

#### Valid Parentheses

Example

```
Input: s = "()"
Output: true

Input: s = "()[]{}"
Output: true

Input: s = "(]"
Output: false

Input: s = "([)]"
Output: false

Input: s = "{[]}"
Output: true
```

##### Approach

The key idea to solve this problem efficiently is to use a **stack** data structure. The stack helps in tracking the open brackets and ensures that they are closed in the correct order.

##### Steps:

1. Iterate Through the String:

   - Traverse each character in the string.
   - If the character is an open bracket (`'('`, `'{'`, `'['`), push it onto the stack.
2. Handle Closing Brackets:

   - When encountering a closing bracket (`')'`, `'}'`, `']'`), check the top of the stack:

     - If the stack is empty, it means there's no matching open bracket, so return `false`.
     - If the top of the stack matches the type of closing bracket, pop the stack.
     - If the top of the stack doesn't match, the string is not valid, so return `false`.
3. Final Check:

   - After processing all characters, if the stack is empty, it means all open brackets were properly closed, so return `true`.
   - If the stack still contains elements, it means there are unmatched open brackets, so return `false`.

```java
 public boolean isValid(String s) {
    // Stack to keep track of opening brackets
    Stack<Character> stack = new Stack<>();

    // Iterate through the string
    for (char c : s.toCharArray()) {
        // If it's an opening bracket, push it onto the stack
        if (c == '(' || c == '{' || c == '[') {
            stack.push(c);
        }
        // If it's a closing bracket, check if it matches the top of the stack
        else {
            // If stack is empty or the top of the stack doesn't match, return false
            if (stack.isEmpty()) {
                return false;
            }
            char top = stack.pop();
            if ((c == ')' && top != '(') ||
                (c == '}' && top != '{') ||
                (c == ']' && top != '[')) {
                return false;
            }
        }
    }

    // If the stack is empty, all brackets were matched properly
    return stack.isEmpty();
}
```

#### Simplify Path

##### Problem Statement

Given a string `path`, which is an absolute path (starting with a `/`) containing directory names separated by `/`, your task is to simplify the path and return the canonical path.

- `.` refers to the current directory, so it can be ignored.
- `..` moves one level up in the directory structure.
- Multiple consecutive slashes are treated as a single slash.

##### Example

```
Input: "/home/"
Output: "/home"

Input: "/../"
Output: "/"

Input: "/home//foo/"
Output: "/home/foo"

Input: "/a/./b/../../c/"
Output: "/c"
```

##### Approach

To solve this problem, a **stack** is a natural choice because it allows us to easily manage the directory structure:

1. Split the Path:

   - Split the path by `/` to handle each component separately.
2. Process Each Component:

   - If the component is `.` or empty (because of consecutive slashes), skip it.
   - If the component is `..`, pop the top of the stack (if the stack is not empty), because it means going up one directory level.
   - Otherwise, push the component onto the stack as it represents a valid directory.
3. Rebuild the Path:

   - After processing all components, the stack will contain the canonical path.
   - Join the stack components with `/` to form the simplified path, ensuring that it starts with `/`.
4. Edge Cases:

   - If the stack is empty after processing, return `/` because that represents the root directory.

```java
public String simplifyPath(String path) {
    Stack<String> stack = new Stack<>();
    String[] components = path.split("/");

    for (String component : components) {
        if (component.equals("") || component.equals(".")) {
            // Skip empty and current directory references
            continue;
        } else if (component.equals("..")) {
            // Go one level up if possible
            if (!stack.isEmpty()) {
                stack.pop();
            }
        } else {
            // Push the valid directory onto the stack
            stack.push(component);
        }
    }

    // Build the simplified path
    StringBuilder simplifiedPath = new StringBuilder();
    for (String dir : stack) {
        simplifiedPath.append("/").append(dir);
    }

    // Return "/" if the stack is empty, otherwise return the built path
    return simplifiedPath.length() > 0 ? simplifiedPath.toString() : "/";
}
```

#### Basic Calculator

##### Problem Statement

Given a string expression `s` representing a basic mathematical expression, your task is to evaluate it and return the result. The expression might contain:

- Digits (`0-9`)
- Operators (`+` and `-`)
- Parentheses (`(` and `)`)

The expression does not contain any multiplication (`*`) or division (`/`) operators.

##### Example

```
Input: s = "1 + 1"
Output: 2

Input: s = " 2-1 + 2 "
Output: 3

Input: s = "(1+(4+5+2)-3)+(6+8)"
Output: 23
```

##### Approach

To solve this problem, you can use a **stack** to handle the parentheses and intermediate results. Here's the step-by-step approach:

1. Initialization:

   - Use a stack to store the results and operators.
   - Initialize a variable `current_result` to accumulate the ongoing result.
   - Use a variable `sign` to keep track of the current sign (`+1` for positive, `-1` for negative).
2. Iterate Over the Expression:

   - For each character in the string:

     - **Digit**: Construct the number (as digits may span multiple characters), and add or subtract it from `current_result` based on the current `sign`.
     - **Plus (**`+`): Set `sign` to `+1`.
     - **Minus (**`-`): Set `sign` to `-1`.
     - **Open Parenthesis (**`(`): Push the `current_result` and `sign` onto the stack, then reset `current_result` and `sign` for the new sub-expression inside the parentheses.
     - **Close Parenthesis (**`)`): The `current_result` is complete for this sub-expression. Pop from the stack to get the previous `sign` and previous result, and combine them.
3. Return the Final Result:

   - After the loop, `current_result` will contain the evaluated result of the expression.

```java
public int calculate(String s) {
    Stack<Integer> stack = new Stack<>();
    int currentResult = 0;
    int sign = 1; // 1 means positive, -1 means negative
    int i = 0;

    while (i < s.length()) {
        char c = s.charAt(i);

        if (Character.isDigit(c)) {
            int num = 0;
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
            }
            currentResult += num * sign;
            i--; // Step back because we've overshot one extra character
        } else if (c == '+') {
            sign = 1;
        } else if (c == '-') {
            sign = -1;
        } else if (c == '(') {
            // Push the current result and sign onto the stack, then reset them
            stack.push(currentResult);
            stack.push(sign);
            currentResult = 0;
            sign = 1;
        } else if (c == ')') {
            // Pop the sign and the previous result
            currentResult = currentResult * stack.pop(); // sign
            currentResult += stack.pop(); // previous result
        }

        i++;
    }

        return currentResult;
}
```

#### Asteroid collision

##### Example

```
Input: asteroids = [5, 10, -5]
Output: [5, 10]

Explanation: The 10 and -5 collide resulting in 10. The 5 and 10 never collide.

Input: asteroids = [8, -8]
Output: []

Explanation: The 8 and -8 collide resulting in both of them exploding.

Input: asteroids = [10, 2, -5]
Output: [10]

Explanation: The 2 and -5 collide resulting in -5. The 10 and -5 never collide.

Input: asteroids = [-2, -1, 1, 2]
Output: [-2, -1, 1, 2]

Explanation: The asteroids are moving in opposite directions, so no collisions happen.
```

##### Approach

The problem can be efficiently solved using a **stack**. The stack helps in managing the asteroids that have survived so far, as it allows you to easily "collide" asteroids by checking the most recent one added (i.e., the one on the top of the stack).

##### Steps:

1. Initialize an Empty Stack:

   - The stack will store the asteroids that are still moving after all possible collisions.
2. Iterate Through the Asteroids:

   - For each asteroid:

     - Collision Check:

       - If the current asteroid is moving left (`negative` value) and the asteroid on the top of the stack is moving right (`positive` value), a collision might occur.
       - Compare the size of the colliding asteroids:

         - If the stack's top asteroid is smaller, it explodes (pop the stack), and continue checking the next top asteroid.
         - If the stack's top asteroid is larger, the current asteroid explodes, and no further action is needed.
         - If they are equal in size, both explode (pop the stack), and no further action is needed.
     - No Collision:

       - If the stack is empty, or if the current asteroid is moving right, or if the top of the stack is also moving left, push the current asteroid onto the stack.
3. Final State:

   - The stack will contain the asteroids that survived all collisions.

```java
public int[] asteroidCollision(int[] asteroids) {
    Stack<Integer> stack = new Stack<>();
    
    for (int asteroid : asteroids) {
        boolean exploded = false;
        
        while (!stack.isEmpty() && asteroid < 0 && stack.peek() > 0) {
            if (Math.abs(asteroid) > stack.peek()) {
                stack.pop(); // Top asteroid explodes
            } else if (Math.abs(asteroid) == stack.peek()) {
                stack.pop(); // Both asteroids explode
                exploded = true;
                break;
            } else {
                exploded = true;
                break;
            }
        }
        
        if (!exploded) {
            stack.push(asteroid);
        }
    }
    
    // Convert stack to array
    int[] result = new int[stack.size()];
    for (int i = stack.size() - 1; i >= 0; i--) {
        result[i] = stack.pop();
    }
        
    return result;
}
```

### Design

#### Min Stack

### Problem Statement

You need to implement a `MinStack` class that supports the following operations:

1. `void push(int x)`: Pushes the element `x` onto the stack.
2. `void pop()`: Removes the element on the top of the stack.
3. `int top()`: Gets the top element of the stack.
4. `int getMin()`: Retrieves the minimum element in the stack.

### Approach

To achieve `O(1)` time complexity for the `getMin` operation, you can use two stacks approach

- Use one stack (`stack`) to store all the elements.
- Use another stack (`minStack`) to store the minimum values. The `minStack` keeps track of the minimum value at each level of the stack.

```java
private Stack<Integer> stack;
private Stack<Integer> minStack;

/** Initialize the data structure */
public MinStack() {
    stack = new Stack<>();
    minStack = new Stack<>();
}

/** Push element x onto the stack */
public void push(int x) {
    stack.push(x);
    // Push to minStack if it's empty or the new element is smaller or equal to the current minimum
    if (minStack.isEmpty() || x <= minStack.peek()) {
        minStack.push(x);
    }
}

/** Remove the element on top of the stack */
public void pop() {
    // If the element to pop is the current minimum, pop it from minStack too
    if (stack.peek().equals(minStack.peek())) {
        minStack.pop();
    }
    stack.pop();
}

/** Get the top element */
public int top() {
    return stack.peek();
}

/** Retrieve the minimum element in the stack */
public int getMin() {
    return minStack.peek();
}
```

#### Maximum frequency Stack

The "Maximum Frequency Stack" problem is an interesting data structure problem where you need to design a stack-like data structure that supports the following operations:

1. `push(int x)`: Pushes an integer `x` onto the stack.
2. `pop()`: Removes and returns the most frequent element in the stack. If there is a tie for the most frequent element, the element closest to the top of the stack is removed and returned.

##### Problem Breakdown

To solve this problem efficiently, we need to maintain the following:

- **Frequency of each element**: We need to track how often each element appears.
- **Stacks of elements by frequency**: For each possible frequency, maintain a stack of elements that have that frequency. This allows us to quickly access the most recent element with the highest frequency.
- **Maximum frequency**: We need to know the current highest frequency of any element in the stack.

##### Approach

1. **Data Structures**:

   - A `Map<Integer, Integer>` (`freq`) to count the frequency of each element.
   - A `Map<Integer, Stack<Integer>>` (`group`) where `group[f]` contains a stack of elements that have frequency `f`.
   - A `maxFreq` variable to keep track of the current maximum frequency.
2. **Push Operation**:

   - Increment the frequency of the element in the `freq` map.
   - Push the element onto the stack corresponding to its new frequency in the `group` map.
   - Update `maxFreq` if necessary.
3. **Pop Operation**:

   - Retrieve and remove the element from the stack corresponding to the `maxFreq`.
   - Decrement the frequency of that element in the `freq` map.
   - If the stack for the current `maxFreq` becomes empty, decrement `maxFreq`.

```java
private Map<Integer, Integer> freq;       // Map to store the frequency of elements
private Map<Integer, Stack<Integer>> group; // Map to group elements by their frequency
private int maxFreq;                     // Variable to store the current maximum frequency

public FreqStack() {
    freq = new HashMap<>();
    group = new HashMap<>();
    maxFreq = 0;
}

public void push(int x) {
    // Increment the frequency of x
    int f = freq.getOrDefault(x, 0) + 1;
    freq.put(x, f);
    
    // Update the max frequency
    if (f > maxFreq) {
        maxFreq = f;
    }
    
    // Push x onto the stack corresponding to its frequency
    group.computeIfAbsent(f, z -> new Stack<>()).push(x);
}

public int pop() {
    // Pop the element from the stack with the highest frequency
    int x = group.get(maxFreq).pop();
    
    // Decrease the frequency count in the freq map
    freq.put(x, freq.get(x) - 1);
    
    // If the stack corresponding to maxFreq is empty, decrement maxFreq
    if (group.get(maxFreq).isEmpty()) {
        maxFreq--;
    }
    
    return x;
}
```

