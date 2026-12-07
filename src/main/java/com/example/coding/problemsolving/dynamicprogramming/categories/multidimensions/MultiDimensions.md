# Multi dimensions

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/54263827

Multi-dimensional Dynamic Programming (DP) is an extension of the standard DP approach where the state is defined using more than one parameter, typically involving two or more dimensions in the DP table or array. This technique is especially useful in problems that involve multiple factors that contribute to the final solution, such as combinations of indices, pairs of strings, or multiple constraints.

### Examples

#### Longest Common Subsequence (2D DP Example)

#### Problem

- **Objective**: Given two strings `X` and `Y`, find the length of their longest common subsequence (LCS).

```
Input: text1 = "abcde", text2 = "ace" 
Output: 3 
```

#### State

- **State Definition**: Let `dp[i][j]` represent the length of the LCS of the substrings `X[0...i-1]` and `Y[0...j-1]`. Here, `dp` is a 2D array where each dimension corresponds to the indices of the two strings.

#### Transition

- **Transition Relation**:

  - If `X[i-1] == Y[j-1]`, then `dp[i][j] = dp[i-1][j-1] + 1` (we include this matching character in the LCS).
  - Otherwise, `dp[i][j] = max(dp[i-1][j], dp[i][j-1])` (we exclude either the current character of `X` or `Y` and take the maximum LCS length possible).

#### Base Cases

- **Empty Strings**: `dp[i][0] = 0` and `dp[0][j] = 0` for all `i` and `j`. The LCS of any string with an empty string is `0`.

#### Solution

- **Final Answer**: The length of the LCS is `dp[m][n]`, where `m` and `n` are the lengths of `X` and `Y`, respectively.

#### 3D DP Example: 0/1 Knapsack with Multiple Constraint

#### Problem

- **Objective**: Given `n` items, each with a weight `w_i`, a value `v_i`, and a volume `vol_i`, find the maximum value that can be obtained by selecting a subset of items such that the total weight does not exceed `W` and the total volume does not exceed `V`.

#### State

- **State Definition**: Let `dp[i][w][v]` represent the maximum value that can be obtained by considering the first `i` items with a maximum weight `w` and a maximum volume `v`.

#### Transition

- **Transition Relation**:

  - **Exclude the item**: `dp[i][w][v] = dp[i-1][w][v]`.
  - **Include the item**: If the item fits in the remaining weight and volume, `dp[i][w][v] = max(dp[i][w][v], dp[i-1][w-w_i][v-vol_i] + v_i)`.

#### Base Cases

- **No items**: `dp[0][w][v] = 0` for all `w` and `v` (with no items, the value is `0`).
- **Zero weight or volume**: `dp[i][0][v] = 0` and `dp[i][w][0] = 0` for all `i` (no capacity means no items can be selected).

#### Solution

- **Final Answer**: The maximum value obtainable is `dp[n][W][V]`, where `n` is the number of items, `W` is the weight capacity, and `V` is the volume capacity.

#### Best Time to Buy and Sell Stock IV

##### Problem Statement

- **Input**: An integer `k` and an array `prices` where `prices[i]` is the price of a given stock on day `i`.
- **Output**: The maximum profit you can achieve by making at most `k` transactions (buying and selling the stock).
- **Constraints**: You can only hold one share of the stock at a time (you must sell before you can buy again).

##### State

- Let `dp[i][j]` represent the maximum profit achievable up to day `j` using at most `i` transactions.

##### Transition

- On each day `j`, you have two choices:

  - Do nothing and carry forward the previous day's profit: `dp[i][j] = dp[i][j-1]`
  - Perform a transaction by selling on day `j`, and buying on some previous day `m`: `dp[i][j] = max⁡(dp[i][j], prices[j] − prices[m] + dp[i−1][m])`

    - Here, `prices[j] - prices[m]` is the profit from a single transaction where you buy on day `m` and sell on day `j`.
    - `dp[i-1][m]` is the maximum profit achievable with one less transaction up to day `m`.

This can be optimized using a variable `maxDiff` that keeps track of the maximum value of `dp[i-1][m] - prices[m]` while iterating over `m`:

`dp[i][j] = max⁡(dp[i][j−1], prices[j] + maxDiff)`

Where:

`maxDiff = max⁡(maxDiff, dp[i−1][m] − prices[m])`

##### Base Case

- `dp[0][j] = 0` for all `j` (with 0 transactions, no profit can be made).
- `dp[i][0] = 0` for all `i` (on the first day, no profit can be made).

##### Solution

- The final answer is `dp[k][n-1]`, where `n` is the number of days.

##### Special Case

- If `k >= n / 2`, the problem reduces to an unlimited transaction problem (because you can buy and sell on every possible upturn), and the solution can be computed with a simple greedy approach.

##### Example

```
int[] prices = {3,2,6,5,0,3};
int k = 2;

i: 1
[[0, 0, 0, 0, 0, 0]
[0, 0, 4, 4, 4, 4]
[0, 0, 0, 0, 0, 0]]
maxDiff: 0
i: 2
[[0, 0, 0, 0, 0, 0]
[0, 0, 4, 4, 4, 4]
[0, 0, 4, 4, 4, 7]]
maxDiff: 4
Max Profit: 7
```

### Summary

- **Multi-dimensional DP** extends the principles of dynamic programming to scenarios where multiple parameters define the state.
- **State**: The state often involves multiple indices or constraints, which need to be tracked simultaneously.
- **Transition**: The transition relation defines how to build up solutions from smaller subproblems, accounting for all relevant dimensions.
- **Base Cases**: These involve simple configurations of the problem where the result is known or can be directly computed.
- **Solution**: The final solution is found in the most comprehensive state, usually involving all elements or the full capacity.

Multi-dimensional DP is particularly powerful in problems involving multiple constraints, complex sequences, or where different combinations of states need to be evaluated simultaneously. Understanding how to set up the state space, transitions, and base cases is key to solving these problems efficiently.

### Problems List

#### Easy

- [Triangle](https://leetcode.com/problems/triangle/)

#### Medium

- [Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/)
- [Frog Jump](https://leetcode.com/problems/frog-jump/)
- [Freedom Trail](https://leetcode.com/problems/freedom-trail/)
- [Minimum Number of Refueling Stops](https://leetcode.com/problems/minimum-number-of-refueling-stops/)
- [Count Vowels Permutation](https://leetcode.com/problems/count-vowels-permutation/)
- [Minimum Distance to Type a Word Using Two Fingers](https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/)
- [Paint House III](https://leetcode.com/problems/paint-house-iii/)
- [Count All Possible Routes](https://leetcode.com/problems/count-all-possible-routes/)
- [Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/)
- [Knight Probability in Chessboard](https://leetcode.com/problems/knight-probability-in-chessboard/)
- [Champagne Tower](https://leetcode.com/problems/champagne-tower/)
- [Largest Sum of Averages](https://leetcode.com/problems/largest-sum-of-averages/)
- [Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/)
- [Video Stitching](https://leetcode.com/problems/video-stitching/)
- [Longest Arithmetic Subsequence](https://leetcode.com/problems/longest-arithmetic-subsequence/)
- [Number of Dice Rolls With Target Sum](https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/)

#### Hard

- [Minimum Falling Path Sum II](https://leetcode.com/problems/minimum-falling-path-sum-ii/)
- [Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/)
- [Create Maximum Number](https://leetcode.com/problems/create-maximum-number/)
- [Minimum Difficulty of a Job Schedule](https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/)
- [Number of Ways to Paint N × 3 Grid](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/)
- [Build Array Where You Can Find The Maximum Exactly K Comparisons](https://leetcode.com/problems/build-array-where-you-can-find-the-maximum-exactly-k-comparisons/)
- [Number of Ways of Cutting a Pizza](https://leetcode.com/problems/number-of-ways-of-cutting-a-pizza/)
- [Out of Boundary Paths](https://leetcode.com/problems/out-of-boundary-paths/)
- [Stone Game II](https://leetcode.com/problems/stone-game-ii/)
- [Dice Roll Simulation](https://leetcode.com/problems/dice-roll-simulation/)
- [Number of Sets of K Non-Overlapping Line Segments](https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/)
- [Number of Music Playlists](https://leetcode.com/problems/number-of-music-playlists/)

