# Monotonic Stack

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/45154391

## Concept

Monotonic stacks are generally used for solving questions of the type - **next greater** element, **next smaller** element, **previous greater** element and **previous smaller** element.

_(image: ezgif-3013599f687ce0d1.mp4 - see Confluence page)_

### Template

```java
  for (int i = 0; i < N; ++i) {
      while (!s.isEmpty() && nums[i] "OPERATOR" nums[s.peek()]) {
          next[s.pop()] = i;
      }
      if (!s.isEmpty()) {
        previous[i] = stack.peek();
      }
      s.push(i);
  }
```

| **Problem** | **Monotonic stack type** | **Operator** |
| --- | --- | --- |
| next greater | decreasing | \> |
| next smaller | increasing | < |
| previous greater | decreasing (not strict) | \>= |
| previous smaller | increasing (not strict) | <= |

## Patterns

### Next/Previous Greater/Smaller element

#### Daily Temperatures

##### Problem Description

You are given an array `temperatures` where `temperatures[i]` represents the temperature on day `i`. You need to return an array `answer` such that `answer[i]` is the number of days you have to wait after the `i`\-th day to get a warmer temperature. If there is no future day for which this is possible, put `0` instead.

##### Example

```
Input: temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
Output: [1, 1, 4, 2, 1, 1, 0, 0]
```

- For `temperatures[0] = 73`, the next warmer temperature is `74` after 1 day.
- For `temperatures[1] = 74`, the next warmer temperature is `75` after 1 day.
- For `temperatures[2] = 75`, the next warmer temperature is `76` after 4 days.
- For `temperatures[3] = 71`, the next warmer temperature is `72` after 2 days.
- For `temperatures[4] = 69`, the next warmer temperature is `72` after 1 day.
- For `temperatures[5] = 72`, the next warmer temperature is `76` after 1 day.
- For `temperatures[6] = 76`, there is no warmer temperature, so the output is `0`.
- For `temperatures[7] = 73`, there is no warmer temperature, so the output is `0`.

##### Approach

To solve this problem, you can use a **monotonic decreasing stack**. The stack will store the indices of the days in decreasing order of their temperatures. The idea is to traverse the list from left to right and use the stack to keep track of temperatures that haven't yet found a warmer temperature in the future.

##### Steps:

1. Initialize an empty stack and an `answer` array filled with zeros.
2. Iterate over the `temperatures` array:

   - For each day `i`, while the stack is not empty and the current temperature is greater than the temperature at the index stored at the top of the stack:

     - Pop the index from the stack.
     - The difference between the current index `i` and the popped index is the number of days needed to wait for a warmer temperature.
     - Update `answer[popped index]` with this difference.
   - Push the current index `i` onto the stack.
3. By the end of the loop, the stack will contain indices for which no warmer day exists in the future. These will remain `0` in the `answer` array.

```java
public int[] dailyTemperatures(int[] temperatures) {
    int n = temperatures.length;
    int[] answer = new int[n];  // Initialize the answer array with 0s
    Stack<Integer> stack = new Stack<>();  // Stack to store indices of temperatures

    for (int i = 0; i < n; ++i) {
        // While stack is not empty and current temperature is higher than the temperature at the index of the top of the stack
        while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
            int prevIndex = stack.pop();
            answer[prevIndex] = i - prevIndex;  // Calculate the number of days
        }
        stack.push(i);  // Push current index onto the stack
    }

    return answer;
}
```

#### Largest Rectangle in Histogram

##### Problem Description

Given an array of integers `heights` representing the heights of bars in a histogram, find the area of the largest rectangle that can be formed within the bounds of the histogram.

##### Example

`Input: heights = [2, 1, 5, 6, 2, 3] Output: 10`

- The largest rectangle can be formed using the bars of height `5` and `6`, covering indices `2` and `3`, giving an area of `5 * 2 = 10`.

##### Approach

The idea is to use a **monotonic increasing stack** to keep track of the indices of the histogram bars in increasing order of height. By doing this, we can efficiently calculate the largest possible rectangle that ends at each bar by considering the first bar that is shorter than the current one as a boundary.

1. **Initialize** a stack to store indices and a variable to keep track of the maximum area.
2. **Iterate** through each bar in the histogram:

   - While the stack is not empty and the current bar is shorter than the bar at the top of the stack:

     - Pop the stack and calculate the area with the popped bar as the shortest (height).
     - Use the popped index to determine the width of the rectangle.
   - Push the current index onto the stack.
3. After the loop, some bars may still remain in the stack:

   - Continue to pop the stack and calculate the area for the remaining bars.
4. **Return** the maximum area found.

```java
public int largestRectangleArea(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int maxArea = 0;
    int n = heights.length;

    for (int i = 0; i <= n; i++) {
        int currentHeight = (i == n) ? 0 : heights[i]; // Handle end of array with a 0 height

        while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
            int height = heights[stack.pop()]; // Height of the bar at the popped index
            int width = stack.isEmpty() ? i : i - stack.peek() - 1; // Calculate the width
            maxArea = Math.max(maxArea, height * width); // Update max area
        }

        stack.push(i); // Push current index onto the stack
    }

    return maxArea;
}
```

#### Buildings with an Ocean View

##### Problem Description

You are given an array `heights` representing the heights of buildings aligned in a row. A building has an ocean view if all the buildings to its right are shorter than it or if there are no buildings to its right. The ocean is assumed to be to the right side of the row.

You need to return a list of indices of all buildings that have an ocean view.

##### Example

```
Input: heights = [4, 2, 3, 1]
Output: [0, 2, 3]
```

##### Approach

The idea behind using a monotonic stack is to maintain a stack of building indices in such a way that for each building, any building that is to its left and is shorter (and thus would be blocked) is removed from the stack.

1. **Initialize** an empty stack that will store the indices of the buildings.
2. **Iterate** through the `heights` array from left to right:

   - While the stack is not empty and the current building height is greater than or equal to the height of the building at the top of the stack:

     - Pop the stack because the current building would block the view of the building represented by the index at the top of the stack.
   - Push the current building's index onto the stack.
3. **Convert** the stack into a result array, as the stack will now contain only those indices of buildings that have an ocean view.

```java
public int[] findBuildings(int[] heights) {
    Stack<Integer> stack = new Stack<>();  // Stack to maintain indices

    for (int i = 0; i < heights.length; i++) {
        // Maintain a decreasing stack
        while (!stack.isEmpty() && heights[i] >= heights[stack.peek()]) {
            stack.pop();
        }
        stack.push(i);  // Push current index onto the stack
    }

    // Convert stack to array (in increasing order of indices)
    int[] result = new int[stack.size()];
    for (int i = 0; i < result.length; i++) {
        result[i] = stack.get(i);
    }

    return result;
}
```

### with Prefix Sum

#### Maximum Subarray Min-Product

##### Problem Description

Given an array of positive integers `nums`, the goal is to find the maximum value of `(min(nums[l:r+1]) * sum(nums[l:r+1]))` for any subarray `[l, r]`.

##### Example

```
Input: nums = [1, 2, 3, 2]
Output: 14
```

The subarray `[2, 3, 2]` gives a minimum value of `2` and a sum of `7`, so the product is `2 * 7 = 14`.

##### Approach

The problem can be efficiently solved by using **monotonic stacks** in combination with prefix sums. Here's the approach:

1. Monotonic Stack for Nearest Smaller Elements**:**

   - Use a monotonic stack to find the nearest smaller element to the left and the nearest smaller element to the right for each element in the array. These bounds will define the largest subarray for which the current element is the minimum.
2. Prefix Sum Array:

   - Calculate the prefix sum array to efficiently compute the sum of any subarray.
3. Calculate the Max Min-Product:

   - For each element in the array, calculate the product of the element (as the minimum) with the sum of the subarray where this element is the minimum. Track the maximum such product.

```java
public int maxSumMinProduct(int[] nums) {
    int n = nums.length;
    long[] prefixSum = new long[n + 1];

    // Arrays to store the nearest smaller to left and right
    int[] left = new int[n];
    int[] right = new int[n];

    // Initialize the nearest smaller indices to the bounds of the array
    for (int i = 0; i < n; i++) {
        left[i] = -1;
        right[i] = n;
    }

    Stack<Integer> s = new Stack<>();
    for (int i = 0; i < n; ++i) {
        prefixSum[i + 1] = prefixSum[i] + nums[i];
        while (!s.isEmpty() && nums[i] < nums[s.peek()]) {
            right[s.pop()] = i;
        }
        if (!s.isEmpty()) {
            left[i] = s.peek();
        }
        s.push(i);
    }

    // Calculate the maximum min-product
    long maxProduct = 0;
    for (int i = 0; i < n; i++) {
        long sum = prefixSum[right[i]] - prefixSum[left[i] + 1];
        maxProduct = Math.max(maxProduct, sum * nums[i]);
    }

    // Return the result modulo 10^9 + 7 as per typical constraints
    return (int) (maxProduct % 1_000_000_007);
}
```

### with Greedy

#### Remove K Digits

##### Problem Description

Given a string `num` representing a non-negative integer, and an integer `k`, remove `k` digits from the number so that the resulting number is the smallest possible. The result should not contain any leading zeros.

##### Example

`Input: num = "1432219", k = 3 Output: "1219"`

- Remove the digits `4`, `3`, and `2` to form the smallest number "1219".

`Input: num = "10200", k = 1 Output: "200"`

- Remove the digit `1` to form the smallest number "0200", which is "200" after removing leading zeros.

`Input: num = "10", k = 2 Output: "0"`

- Remove all digits, resulting in an empty string, which is treated as "0".

##### Approach

The goal is to construct the smallest possible number by removing `k` digits. We can achieve this by using a **monotonic increasing stack** where we keep pushing digits to maintain an increasing order. If a current digit is smaller than the top of the stack, it means that the top digit should be removed to get a smaller number.

1. Initialize a Stack:

   - Use a stack to build the smallest number by maintaining the digits in increasing order.
2. Iterate Through the Digits:

   - Traverse the digits of the number. For each digit:

     - While the stack is not empty and the current digit is smaller than the top digit in the stack, pop the stack (this represents removing the digit).
     - Push the current digit onto the stack.
     - Decrement `k` each time a digit is removed.
   - If `k` is still greater than 0 after the loop, it means we need to remove additional digits from the end of the stack.
3. Build the Result:

   - Convert the stack to a string to get the number.
   - Remove leading zeros from the final result.
   - If the result is empty after removing leading zeros, return "0".

```java
public String removeKdigits(String num, int k) {
    int len = num.length();
    if (k == len) return "0"; // If k equals the length of num, remove all digits

    Stack<Character> stack = new Stack<>();

    for (int i = 0; i < len; i++) {
        char digit = num.charAt(i);

        // Maintain a monotonic increasing stack
        while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
            stack.pop();
            k--;
        }

        stack.push(digit);
    }

    // If k > 0, remove remaining digits from the end
    while (k > 0) {
        stack.pop();
        k--;
    }

    // Build the final number string
    StringBuilder result = new StringBuilder();
    while (!stack.isEmpty()) {
        result.append(stack.pop());
    }
    
    result.reverse();  // Reverse to correct the order

    // Remove leading zeros
    while (result.length() > 1 && result.charAt(0) == '0') {
        result.deleteCharAt(0);
    }

    return result.toString();
}
```

### with Dynamic Programming

#### Sum of Subarray Minimums

##### Problem Description

Given an array of integers `arr`, find the sum of the minimum value of every subarray of `arr`. Since the answer can be very large, return the result modulo `10^9 + 7`.

##### Example

`Input: arr = [3, 1, 2, 4] Output: 17`

- Subarrays are `[3]`, `[1]`, `[2]`, `[4]`, `[3,1]`, `[1,2]`, `[2,4]`, `[3,1,2]`, `[1,2,4]`, `[3,1,2,4]`.
- Minimums are `3`, `1`, `2`, `4`, `1`, `1`, `2`, `1`, `1`, `1`.
- Sum = `3 + 1 + 2 + 4 + 1 + 1 + 2 + 1 + 1 + 1 = 17`.

##### Approach

To solve this problem efficiently, we can use a **monotonic stack** combined with dynamic programming ideas. The stack will help in efficiently finding how many subarrays a particular element is the minimum for.

1. Find Previous Less Element (PLE) and Next Less Element (NLE):

   - For each element in the array, determine the number of subarrays for which it is the minimum. This is done by finding:

     - **PLE (Previous Less Element):** The closest element to the left that is smaller than the current element.
     - **NLE (Next Less Element):** The closest element to the right that is smaller than the current element.
2. Calculate Contribution:

   - Each element `arr[i]` contributes to multiple subarrays as the minimum. The total contribution of `arr[i]` can be determined by the number of subarrays where it is the minimum.
   - If `PLE[i]` is the number of subarrays ending at `arr[i]` where `arr[i]` is the minimum, and `NLE[i]` is the number of subarrays starting at `arr[i]`, then the contribution of `arr[i]` is `arr[i] * PLE[i] * NLE[i]`.
3. Sum Up All Contributions:

   - Sum up all contributions and return the result modulo `10^9 + 7`.

```java
public int sumSubarrayMins(int[] arr) {
    int n = arr.length;
    int MOD = 1_000_000_007;
    
    Stack<Integer> stack = new Stack<>();
    int[] previousLess = new int[n];
    int[] nextLess = new int[n];

    // Calculate Previous Less Element (PLE)
    for (int i = 0; i < n; i++) {
        while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
            stack.pop();
        }
        previousLess[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
        stack.push(i);
    }

    // Clear the stack to reuse it for calculating Next Less Element (NLE)
    stack.clear();

    // Calculate Next Less Element (NLE)
    for (int i = n - 1; i >= 0; i--) {
        while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
            stack.pop();
        }
        nextLess[i] = stack.isEmpty() ? n - i : stack.peek() - i;
        stack.push(i);
    }

    // Calculate the result
    long result = 0;
    for (int i = 0; i < n; i++) {
        result = (result + (long) arr[i] * previousLess[i] * nextLess[i]) % MOD;
    }

    return (int) result;
}
```

#### Trapping Rain Water

##### Problem Description

Given an array of non-negative integers representing an elevation map where the width of each bar is `1`, compute how much water it can trap after raining.

##### Example

`Input: height = [0,1,0,2,1,0,1,3,2,1,2,1] Output: 6`

The water trapped is `6` units.

`Input: height = [4,2,0,3,2,5] Output: 9`

The water trapped is `9` units.

##### Approach

In this approach, we use a stack to keep track of the indices of the bars. The goal is to find the "boundaries" of the valleys that can trap water. The idea is to use the stack to identify when we encounter a bar that is taller than the bar at the top of the stack, indicating that we've found the right boundary of a potential water-trapping valley.

1. Initialize a Stack:

   - Use a stack to store the indices of the bars.
2. Iterate Through the Bars:

   - Traverse the height array using an index `i`.
   - While the stack is not empty and the current height `height[i]` is greater than the height at the index stored at the top of the stack:

     - Pop the top element from the stack, which represents the "bottom" of the valley.
     - If the stack becomes empty after popping, break out of the loop (no left boundary to trap water).
     - Otherwise, calculate the distance between the current index `i` and the new top of the stack, which gives the width of the valley.
     - Determine the height of the trapped water, which is the difference between the minimum of the heights at the current index and the new top of the stack, and the height at the index that was just popped.
     - Add the trapped water for this valley to the total amount of trapped water.
   - Push the current index `i` onto the stack.
3. Return the Result:

   - After iterating through the array, the total trapped water is stored in the variable `totalWater`.

```java
public int trap(int[] height) {
    int totalWater = 0;
    Stack<Integer> stack = new Stack<>();

    for (int i = 0; i < height.length; i++) {
        // While the current height is greater than the height at the top of the stack
        while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
            int top = stack.pop(); // The index of the valley bottom
            if (stack.isEmpty()) {
                break; // No left boundary, so break
            }
            
            int distance = i - stack.peek() - 1; // Distance between the current bar and the stack's top
            int boundedHeight = Math.min(height[i], height[stack.peek()]) - height[top]; // Height of trapped water
            
            totalWater += distance * boundedHeight; // Add to total trapped water
        }
        stack.push(i); // Push the current index onto the stack
    }

    return totalWater;
}
```

### Summary

Monotonic stacks are particularly useful when you need to process elements in a specific order and want to maintain that order efficiently. They are frequently used in problems involving finding the next or previous greater/smaller elements, calculating areas in histograms, or other similar scenarios where the relative order of elements is crucial. The stack operations (push, pop) are efficient, typically O(1), and processing each element generally requires O(n) time, making monotonic stacks a powerful tool in competitive programming.

