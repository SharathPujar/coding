# Dynamic Programming

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/4522395

<https://www.youtube.com/watch?v=oBt53YbR9Kk>

## Categories

Generally, a problem suited for dynamic programming will fall into one of three categories:

### Optimization problems

Determining the maximum or minimum solution.

#### Example:

Given a set of coin values coins = {c1, c2,..., ck} and a target sum of money n, return minimum number of coins needed to form sum n.

```java
int[] value = new int[target+1];
value[0] = 0; // number of coins for target i.

for (int i = 1; i <= target; i++) {
    value[i] = target+1;
    for (int coin : coins) {
        if (i-coin >= 0)
            value[i] = Math.min(value[i], value[i-coin]+1);
    }
}
return value[target];
```

### Counting problems

Calculating the number of possible solutions.

#### Example:

For the above problem, return number of possible solutions

```java
int[] count = new int[target+1];
count[0] = 1;
double mod = Math.pow(10, 9)+7;
for (int i = 1; i <= target; i++) {
    for (int coin : coins) {
        if (i-coin >= 0) {
            count[i] += count[i-coin];
            count[i] %= mod; // counts are usually large, so it is normal to do modulo 10^9 + 7;
        }
    }
}
return count[target];
```

### Possibility problems

Determining if a solution exists or if some task is achievable.

#### Example

Given a list of weights {w1, w2, w3... wn}, determine all sums that can be constructed using the weights.

```java
int N = weights.length;
int W = Arrays.stream(weights).sum();
boolean[][] possible = new boolean[N+1][W+1];
possible[0][0] = true;
for (int k = 1; k <= N; k++) {
    for (int x = 0; x <= W ; x++) {
        if (x-weights[k-1] >= 0) possible[k][x] |= possible[k-1][x-weights[k-1]];
        possible[k][x] |= possible[k-1][x];
    }
}
return possible[N];
```

## Observations

### 1\. DP size - why n+1?

It looks like there was some confusion earlier. Here is a focused explanation for why the size of the DP array is often `n+1` in general:

#### General Reason for `n+1` Size in DP Arrays

1. **Handling Base Cases:**

   - In dynamic programming, it's common to have a base case that represents the scenario where no elements have been considered yet, such as an empty prefix or an empty subset.
   - For example, in a problem involving a string or array of length `n`, `dp[0]` typically represents the state before any elements have been included, which is often crucial for initializing the DP table correctly.
2. **Indexing Convenience:**

   - By using an array of size `n+1`, the index `i` directly corresponds to considering the first `i` elements of the sequence. This allows `dp[i]` to naturally represent the state after considering exactly `i` elements, and `dp[0]` represents the state with zero elements.
   - This indexing approach simplifies both the implementation and the understanding of the transition between states, as you don’t need to shift indices or deal with off-by-one errors.
3. **Inclusion of Empty Subproblems:**

   - The extra space (`dp[0]`) allows for representing subproblems that involve an empty subsequence, substring, or set. This is especially useful when solving problems that build up from smaller subproblems, where starting from an "empty" case is necessary.
4. **Simplifying Recurrence Relations:**

   - When defining recurrence relations in DP, starting from `dp[0]` can simplify the logic. For example, in problems like calculating the Fibonacci sequence or finding the number of ways to reach a target sum, initializing `dp[0]` to a known value (like 0 or 1) serves as a base from which other values are computed.

#### Example: Fibonacci Sequence

If you want to compute the Fibonacci sequence up to `F(n)`, you define `dp[i]` to represent `F(i)`. Here:

- `dp[0]` = 0 (the 0th Fibonacci number)
- `dp[1]` = 1 (the 1st Fibonacci number)
- `dp[2]` = `dp[1] + dp[0]`, and so on.

Thus, you need a DP array of size `n+1` to store results up to `dp[n]`, including `dp[0]`.

#### Conclusion

Using an array of size `n+1` in dynamic programming allows you to:

- Represent the base case where no elements are considered.
- Align array indices with the number of elements or the length of the sequence considered, which makes the DP transitions easier to implement and understand.
- Simplify the handling of recurrence relations and ensure that all relevant subproblems (including the empty case) are accounted for.

This practice leads to cleaner, more intuitive DP solutions.

### 2\. Order of looping in dynamic programming

The order of looping in dynamic programming (DP)—whether left to right or right to left—depends on the specific problem and how the DP state transitions are defined. The direction of the loop determines the order in which you compute and fill in the DP table, which directly affects the correctness of your solution.

#### When to Loop Left to Right

##### 1\. **Forward Dependencies (Left to Right):**

- **Scenario:** When each state `dp[i]` depends on one or more previous states such as `dp[i-1]`, `dp[i-2]`, etc., you should loop from left to right (from the start towards the end).
- **Example:** Fibonacci sequence, where `dp[i] = dp[i-1] + dp[i-2]`.
- **Loop Order:**

  - `for (int i = 1; i <= n; i++)` ensures that `dp[i-1]` and `dp[i-2]` are already computed when you calculate `dp[i]`.

##### Example:

**Climbing Stairs Problem**

In this problem, each state `dp[i]` represents the number of ways to reach the `i`th step. It depends on `dp[i-1]` (one step before) and `dp[i-2]` (two steps before).

```java
int[] dp = new int[n + 1];
dp[0] = 1; // base case: one way to stay on the ground
dp[1] = 1; // base case: one way to reach the first step

for (int i = 2; i <= n; i++) {
    dp[i] = dp[i - 1] + dp[i - 2];
}
```

##### 2\. **Processing from Start to End (e.g., Subarrays):**

- **Scenario:** When you are processing problems like finding subarrays or substrings, where each subproblem builds on the previous elements.
- **Example:** In problems like "Maximum Subarray," where you accumulate results as you move from the start to the end.
- **Loop Order:** Left to right is natural and necessary.

#### When to Loop Right to Left

##### 1\. **Backward Dependencies (Right to Left):**

- **Scenario:** When each state `dp[i]` depends on future states, such as `dp[i+1]`, `dp[i+2]`, etc., you should loop from right to left (from the end towards the start).
- **Example:** Problems like "House Robber" or "Jump Game," where the decision at each step may depend on decisions that will be made later (or you are trying to minimize or maximize a value with future considerations).
- **Loop Order:**

  - `for (int i = n-1; i >= 0; i--)` ensures that future states like `dp[i+1]` are already computed when you calculate `dp[i]`.

##### Example:

**House Robber Problem**

In this problem, each state `dp[i]` represents the maximum amount of money you can rob up to house `i`, and you might need to consider skipping houses, which means looking ahead.

```java
int[] dp = new int[n];
dp[n-1] = nums[n-1];  // Base case: only one house to rob

for (int i = n-2; i >= 0; i--) {
    dp[i] = Math.max(nums[i] + dp[i+2], dp[i+1]);
}
```

##### 2\. **Processing from End to Start (e.g., Suffix Problems):**

- **Scenario:** When dealing with problems involving suffixes or where decisions made at the end affect earlier decisions.
- **Example:** Some variations of the "Longest Palindromic Subsequence" problem.
- **Loop Order:** Right to left ensures that future subproblems are solved before earlier ones.

#### Summary of Loop Directions in DP

- **Left to Right (Forward Looping):**

  - Used when current states depend on previously computed states.
  - Common in problems where the solution builds incrementally as you move from the start to the end (e.g., subarrays, subsequences).
- **Right to Left (Backward Looping):**

  - Used when current states depend on future states.
  - Common in problems where decisions at the end of the sequence affect those at the start (e.g., minimizing/maximizing future values, suffix-based problems).

#### Choosing the Loop Direction

- **Analyze Dependencies:** Determine whether `dp[i]` depends on previous states (left to right) or future states (right to left).
- **Consider the Problem Type:**

  - If the problem naturally builds as you move through the sequence, loop left to right.
  - If the problem requires you to consider the impact of future decisions, loop right to left.

Understanding the dependencies in your DP recurrence relation will guide you in selecting the correct loop order, ensuring that all necessary subproblems are solved in the proper sequence.

