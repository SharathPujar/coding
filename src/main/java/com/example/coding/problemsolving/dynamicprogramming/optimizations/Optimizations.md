# Optimizations

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/83296616

### 1\. **Memoization**

- **What it is:** Memoization is a technique where you store the results of expensive function calls and return the cached result when the same inputs occur again. It is typically implemented using a recursive approach with a cache to store results.
- **When to use:** Use memoization when a problem can be solved recursively, but the recursive solution has overlapping subproblems that are computed multiple times.
- **Example:** Fibonacci sequence, where the naive recursive approach would recompute Fibonacci numbers multiple times.

### 2\. **Tabulation**

- **What it is:** Tabulation is the opposite of memoization; it involves filling up a table iteratively. Start by solving the smallest subproblems first and use their results to build up solutions to larger problems.
- **When to use:** When you can break down the problem into smaller subproblems and solve them iteratively from the bottom up.
- **Example:** Dynamic programming table for the knapsack problem or longest common subsequence.

### 3\. **Space Optimization using Rolling Arrays**

- **What it is:** Many DP problems only require information from the previous step or a few steps before. Instead of storing the entire DP table, you can store only the necessary information using a smaller array (often called "rolling arrays").
- **When to use:** When your DP solution only depends on the last row or a fixed number of previous rows.
- **Example:** Reducing the space complexity of the Fibonacci sequence from \\(O(n)\\) to \\(O(1)\\).

### 4\. **Bitmasking**

- **What it is:** Bitmasking is used in DP when the state of the problem can be represented by a set of elements, where each element can either be included or excluded (a boolean choice). Bitmasks can efficiently represent subsets.
- **When to use:** When you need to keep track of a subset of elements, such as in the Traveling Salesman Problem (TSP) or problems involving subsets of elements.
- **Example:** Solving the Traveling Salesman Problem (TSP) using Bitmask DP.

### 5\. **Divide and Conquer DP (DP with Monotonicity)**

- **What it is:** This technique leverages the monotonicity of the optimal decision to reduce the number of transitions in a DP solution. If the optimal decision for a certain range in your DP table is monotonic, you can reduce the problem size using a divide and conquer approach.
- **When to use:** When the transition function satisfies the quadrangle inequality or the Monge property.
- **Example:** Optimization of DP in problems like the "Convex Hull Trick" for optimizing DP transitions in problems related to finding the minimum/maximum of linear functions.

### 6\. **Knuth Optimization**

- **What it is:** This optimization technique applies to DP problems where the recurrence is of the form:  
  \\\[  
  dp\[i\]\[j\] = \\min\_{k=i}^{j} (dp\[i\]\[k\] + dp\[k+1\]\[j\]) + C(i, j)  
  \\\]  
  Knuth's optimization is applicable when the optimal split point `k` is non-decreasing, which means if `k` is the optimal split for `[i, j]`, then `k` is also the optimal split for `[i, j+1]`.
- **When to use:** When your DP recurrence can be formulated in a way that allows for the monotonicity condition (Knuth-Yao quadrangle inequality).
- **Example:** The optimal merge pattern in matrix chain multiplication.

### 7\. **Convex Hull Trick**

- **What it is:** The Convex Hull Trick is used to optimize dynamic programming problems where the transitions involve linear functions, and you need to find the minimum/maximum value at each step.
- **When to use:** When you have a DP where the cost function is a linear function of a previous DP state, and you want to optimize the choice of the previous state.
- **Example:** Optimizing the cost in problems like "Li Chao Tree" or "Convex Hull Trick" in minimizing the cost functions with linear transitions.

### 8\. **Sliding Window Optimization**

- **What it is:** This technique is used when the recurrence relation of a DP can be simplified by narrowing down the range of states to consider, reducing the time complexity by iterating through a smaller window of possible transitions.
- **When to use:** When your DP state transition is constrained to a small, contiguous range of indices.
- **Example:** Optimizing problems like the "Monotonic Queue" approach for problems involving a sliding window.

### 9\. **Sparse Table / Segment Tree in DP**

- **What it is:** Instead of recalculating or storing the results for the entire range of subproblems, you can use data structures like sparse tables or segment trees to preprocess information and query it efficiently during the DP process.
- **When to use:** When you need to frequently query or update a range of DP states and want to optimize the query time.
- **Example:** Range minimum query (RMQ) optimizations in problems like "RMQ in DP" or "Segment Tree DP".

### 10\. **Meet-in-the-Middle**

- **What it is:** Meet-in-the-middle reduces the complexity of a problem by splitting it into two halves, solving each half independently, and then combining the results.
- **When to use:** When a problem's search space is too large to solve directly but can be split into smaller parts.
- **Example:** Solving subset-sum-like problems where brute force would be too slow.

### 11\. **Four Russians Method**

- **What it is:** This method speeds up DP problems by precomputing solutions for small blocks and then using these precomputed blocks to solve larger problems.
- **When to use:** When your DP problem can be broken down into independent small blocks that can be solved efficiently.
- **Example:** Optimization of dynamic programming algorithms like the "Four Russians Algorithm" for Boolean matrix multiplication.

### 12\. **Dynamic Programming with Suffix/Prefix Optimization**

- **What it is:** This technique uses precomputed suffixes or prefixes to optimize the range-based queries in dynamic programming.
- **When to use:** When your DP problem involves range queries that can benefit from precomputed cumulative sums.
- **Example:** Prefix sum optimizations in problems like "maximum subarray" or "range sum queries".

### 13\. **Matrix Exponentiation**

- **What it is:** Matrix exponentiation is used to solve linear recurrence relations efficiently by converting the problem into matrix multiplication, which can be solved in \\(O(\\log n)\\) time using exponentiation by squaring.
- **When to use:** When the DP problem involves linear recurrences over large indices.
- **Example:** Solving Fibonacci-like recurrences in \\(O(\\log n)\\).

### 14\. **Slope Trick**

- **What it is:** The Slope Trick is an advanced technique used to optimize DP transitions that involve piecewise linear functions, by maintaining and manipulating the slope of the function.
- **When to use:** When your DP problem involves minimizing or maximizing piecewise linear functions.
- **Example:** Optimizing transitions in certain min-cost flow problems or scheduling problems.

### 15\. **Bitwise Manipulation in DP**

- **What it is:** Efficient use of bitwise operations in DP to represent states or perform state transitions.
- **When to use:** When states in your DP problem can be efficiently represented as bits (like subsets).
- **Example:** Problems involving subsets, bitmask DP, or problems like "minimum number of flips to make binary strings equal".

