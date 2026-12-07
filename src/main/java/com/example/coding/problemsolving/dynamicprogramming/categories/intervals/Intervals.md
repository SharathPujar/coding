# Intervals

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/53968954

### Characteristics:

- **Interval Definition**: Interval DP is a type of dynamic programming that deals with problems where the solution involves making decisions on intervals or segments of a sequence.
- **Overlapping Subproblems**: These problems typically require considering overlapping subproblems, making the solution dependent on the combination of smaller intervals to form larger ones.
- **States:** It has states on every possible subarray within the given sequence. So, there are `O(n^2)` potential states for a sequence of length `n`. It's important to note that while there are `O(n^2)` potential states, only about half will be valid since `l` cannot exceed `r` for the interval to have positive length.
- **Order of Processing**: For most of these problems (may be all), typically base case is `dp[i][i] = 0 or true`. Now, to find the entries for segments of length `2`, we need all the entries for segments of length `1`. Thus, in general, to find entries for segments of length `len`, we need all the entries of length `len−1` and below to be already filled. Thus, we need to fill the entries in the order of their segment lengths. Thus, we fill the entries of *dp* **diagonally**. So, we loop through the length of the array and calculate `j` using `len` i.e. `j = i + length - 1`.

#### Shared Skeleton

```java
int n = arr.length;
int[][] dp = new int[n][n];

for (int i = 0; i < n; i++)
    dp[i][i] = BASE;                       // length 1

for (int len = 2; len <= n; len++) {       // shortest to longest
    for (int i = 0; i + len - 1 < n; i++) {
        int j = i + len - 1;
        // ---- fill dp[i][j] using the template below ----
    }
}
return dp[0][n - 1];
```

### Non-Merging Intervals

- It involves problems where the solution requires analyzing and optimizing intervals within the range `[i, j]`.

#### Template (shrink the ends)

```java
// look only at the ends i and j, then fall back to a smaller interval
dp[i][j] = COMBINE( dp[i + 1][j],        // drop left end
                    dp[i][j - 1],        // drop right end
                    dp[i + 1][j - 1],    // drop both (when both ends matter)
                    arr[i], arr[j] );
```

**Filled in: Stone Game** (take from either end, keep the lead)

```
dp[i][j] = Math.max(piles[i] - dp[i + 1][j], piles[j] - dp[i][j - 1]);
// base dp[i][i] = piles[i]; answer: dp[0][n-1] > 0
// [5,3,4,5] -> dp[0][3] = 1 > 0 -> true
```

**Filled in: Palindromic Substrings**

```java
dp[i][j] = s.charAt(i) == s.charAt(j) && (len <= 2 || dp[i + 1][j - 1]);
if (dp[i][j]) count++;
// base dp[i][i] = true; the len <= 2 check covers the two-character case
```

**Filled in (pivot): Guess Number II**

```java
dp[i][j] = Math.min(dp[i][j], k + Math.max(dp[i][k - 1], dp[k + 1][j]));
// size the table (n+2) x (n+2) so dp[i][k-1] and dp[k+1][j] stay in range; empty intervals stay 0
```

### Examples

#### Stone Game

**Problem:** Two players, Alex and Lee, are playing a game with a row of piles of stones, where each pile has a certain number of stones. The game is played in turns, with each player picking a pile from either end of the row. Alex always goes first, and both players play optimally. Determine if Alex can win the game (i.e., collect more stones than Lee).

```
Input: piles = [5,3,4,5]
Output: true
Explanation: 
Alice starts first, and can only take the first 5 or the last 5.
Say she takes the first 5, so that the row becomes [3, 4, 5].
If Bob takes 3, then the board is [4, 5], and Alice takes 5 to win with 10 points.
If Bob takes the last 5, then the board is [3, 4], and Alice takes 4 to win with 9 points.
This demonstrated that taking the first 5 was a winning move for Alice, so we return true.
```

**State:** Let `dp[i][j]` represent the maximum number of stones that the current player can collect more than the other player from the subarray of piles from index `i` to `j` (inclusive).

**Base Cases:** When `i == j`, there’s only one pile to take, so `dp[i][i] = piles[i]`.

**Transition:**

- If Alex picks the leftmost pile `piles[i]`, the remaining game is `dp[i+1][j]`, but now it's Lee's turn, so the result will be `piles[i] - dp[i+1][j]`.
- If Alex picks the rightmost pile `piles[j]`, the remaining game is `dp[i][j-1]`, and the result will be `piles[j] - dp[i][j-1]`.
- The recurrence relation is:  
  `dp[i][j] = max(piles[i] - dp[i+1][j], piles[j] - dp[i][j-1])`
- This equation means that Alex will choose the option that maximizes his lead over Lee.

**Solution:** Alex wins if `dp[0][n-1] > 0`, where `n` is the total number of piles.

#### Palindromic Substrings

**Problem:** Given a string `s`, return the number of palindromic substrings in `s`. A substring is considered palindromic if it reads the same forwards and backwards.

**State:** Let `dp[i][j]` be `true` if the substring `s[i...j]` is a palindrome, otherwise `false`.

**Base Cases:**

- Single Character: Every single character is a palindrome, so `dp[i][i] = true` for all `i`.
- Two Consecutive Characters: If `s[i] == s[i+1]`, then `dp[i][i+1] = true`.

**Transition:**

- `s[i...j]` is a palindrome if `s[i] == s[j]` and the substring `s[i+1...j-1]` is a palindrome (i.e., `dp[i+1][j-1] == true`). So the transition is: `dp[i][j] = dp[i + 1][j - 1] && (s.charAt(i) == s.charAt(j))`

**Solution:** To count the number of palindromic substrings, sum up all `true` values in the `dp` table.

#### Guess Number Higher or Lower II

**Problem:** Given a range from `1` to `n`, you are to guess a number. Each time you guess wrong, you pay the cost equal to the number you guessed. The objective is to find out the minimum amount of money you need to guarantee a win regardless of which number is chosen.

```
Input: n = 10
Output: 16
Explanation: The winning strategy is as follows:
- The range is [1,10]. Guess 7.
    - If this is my number, your total is $0. Otherwise, you pay $7.
    - If my number is higher, the range is [8,10]. Guess 9.
        - If this is my number, your total is $7. Otherwise, you pay $9.
        - If my number is higher, it must be 10. Guess 10. Your total is $7 + $9 = $16.
        - If my number is lower, it must be 8. Guess 8. Your total is $7 + $9 = $16.
    - If my number is lower, the range is [1,6]. Guess 3.
        - If this is my number, your total is $7. Otherwise, you pay $3.
        - If my number is higher, the range is [4,6]. Guess 5.
            - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $5.
            - If my number is higher, it must be 6. Guess 6. Your total is $7 + $3 + $5 = $15.
            - If my number is lower, it must be 4. Guess 4. Your total is $7 + $3 + $5 = $15.
        - If my number is lower, the range is [1,2]. Guess 1.
            - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $1.
            - If my number is higher, it must be 2. Guess 2. Your total is $7 + $3 + $1 = $11.
The worst case in all these scenarios is that you pay $16. Hence, you only need $16 to guarantee a win.
```

**State:** Let `dp[i][j]` represent the minimum cost required to guarantee a win if the number to guess is between `i` and `j`.

**Base Cases:**

- Single Number: If `i == j`, `dp[i][i] = 0` because no guessing is needed (the number is already known).
- Invalid Interval: If `i > j`, then `dp[i][j] = 0` because there’s no valid number to guess.

**Transition:**

- To determine the minimum cost `dp[i][j]`, consider guessing any number `k` between `i` and `j`. The cost would be `k` plus the maximum cost of the remaining intervals:  
  `dp[i][j] = min( k + max(dp[i][k-1], dp[k+1][j]) for k in [i,j]`
- The idea is that after guessing `k`, the worst-case scenario would happen, so we take the maximum of the two possible intervals.

**Solution:** The minimum cost to guarantee a win for the entire range `1` to `n` is `dp[1][n]`.

### Merging Intervals

#### Statement

- It involves merging smaller intervals to form larger intervals optimally.
- Given a set of numbers find an optimal solution for a problem considering the current number and the best you can get from the left and right sides.

#### Approach

Find all optimal solutions for every interval and return the best possible answer.

#### Transition

```
dp[i][j] = dp[i][k] + dp[k+1][j] + result[k]
```

#### Template (split point `k`)

```java
dp[i][j] = INIT;                                    // MAX_VALUE for min, 0 or MIN_VALUE for max
for (int k = i; k < j; k++)                         // split into [i..k] and [k+1..j]
    dp[i][j] = OPT(dp[i][j], dp[i][k] + dp[k + 1][j] + cost(i, k, j));
```

**Filled in (partition): Matrix Chain**, with `p` as the dimensions array, matrix `i` being `p[i] x p[i+1]`, and `n = p.length - 1`:

```java
dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k + 1][j] + p[i] * p[k + 1] * p[j + 1]);
// base dp[i][i] = 0
// {10,30,5,60} -> dp[0][2] = 4500 (matches the page)
```

This is 0-indexed, so the cost term differs from the page’s `nums[i-1] * nums[k] * nums[j]`, which is 1-indexed.

**Filled in (pivot): Burst Balloons**, with `k` as the last balloon burst. Pad the array: `a = [1, ...nums, 1]`, and use indices 1..n.

```java
dp[i][j] = Math.max(dp[i][j], dp[i][k - 1] + dp[k + 1][j] + a[i - 1] * a[k] * a[j + 1]);
// k = i..j, dp[i][i-1] = 0 by default, answer: dp[1][n] = 167 for {3,1,5,8}
```

### Examples

#### Matrix Chain Multiplication

**Problem:** Given a sequence of matrices, determine the most efficient way to multiply these matrices together. The goal is to minimize the number of scalar multiplications. Matrix multiplication is associative, so the order of multiplication can change, but the matrices themselves cannot.

```
Input: N = 5
arr = {40, 20, 30, 10, 30}
Output: 26000
Explanation: There are 4 matrices of dimension 40x20, 20x30, 30x10, 10x30. Say the matrices are named as A,
B, C, D. Out of all possible combinations, the most efficient way is (A*(B*C))*D. 
The number of operations are - 20*30*10 + 40*20*10 + 40*10*30 = 26000.
```

**State:** Let `dp[i][j]` represent the minimum number of scalar multiplications needed to multiply the matrices from index `i` to `j` (inclusive).

**Base Cases:** `dp[i][i] = 0` for all `i`, because multiplying a single matrix requires no scalar multiplications.

**Transition:**

The transition describes how you build the solution for larger subproblems using solutions to smaller subproblems. In this problem:

- For any subchain of matrices `nums[i]​, nums[i+1]​, ... nums[j]​`​, you can split the product at every possible position `k` where i≤k<j, and calculate the cost of multiplying the two resulting matrix chains together.
- The transition relation is: `dp[i][j] = min​(dp[i][k] + dp[k+1][j] + nums[i−1] * nums[k] * nums[j])` for `i ≤ k <j`.

  - `dp[i][k]` is the cost of multiplying matrices from nums\[i\]​ to nums\[k\]​.
  - `dp[k+1][j]` is the cost of multiplying matrices from nums\[k+1\]​ to nums\[j\]​.
  - The additional cost `nums[i-1] * nums[k] * nums[j]` is the cost of multiplying the resulting matrices from the two products.

**Solution:** The minimum number of scalar multiplications required to multiply all matrices is found in `dp[0][n-1]`, where `n` is the number of matrices.

```
int[] p = {10, 30, 5, 60};  // Dimensions of matrices

length: 2
[[0, 1500, 0]
[0, 0, 9000]
[0, 0, 0]]
length: 3
[[0, 1500, 4500]
[0, 0, 9000]
[0, 0, 0]]
Minimum number of multiplications is 4500
```

#### Burst Balloons (Maximum Coins Problem)

**Problem:** You are given `n` balloons, indexed from `0` to `n - 1`. Each balloon is painted with a number on it represented by an array `nums`. You are asked to burst all the balloons.

If you burst the `ith` balloon, you will get `nums[i - 1] * nums[i] * nums[i + 1]` coins. If `i - 1` or `i + 1` goes out of bounds of the array, then treat it as if there is a balloon with a `1` painted on it.

Return *the maximum coins you can collect by bursting the balloons wisely*.

**State:** Let `dp[i][j]` represent the maximum coins you can collect by bursting all the balloons between index `i` and `j` (inclusive).

**Transition:**

- To compute `dp[i][j]`, consider each balloon `k` within the interval `[i, j]` as the last balloon to be burst:  
  `dp[i][j] = max(dp[i][j], dp[i][k-1] + dp[k+1][j] + nums[i-1]*nums[k]*nums[j+1])` for all `i <= k <= j`
- The coins collected by bursting balloon `k` are `nums[i-1] * nums[k] * nums[j+1]`, assuming `nums[-1] = nums[n] = 1`.

**Base Cases:** If `i == j`, then `dp[i][j] = nums[i-1] * nums[i] * nums[j+1]`.

**Solution:** The maximum coins that can be collected by bursting all the balloons is `dp[0][n-1]`, where `n` is the length of the balloon array.

```
int[] nums = {3, 1, 5, 8};

length: 1
[[0, 0, 0, 0, 0, 0]
[0, 3, 0, 0, 0, 0]
[0, 0, 15, 0, 0, 0]
[0, 0, 0, 40, 0, 0]
[0, 0, 0, 0, 40, 0]
[0, 0, 0, 0, 0, 0]]
length: 2
[[0, 0, 0, 0, 0, 0]
[0, 3, 30, 0, 0, 0]
[0, 0, 15, 135, 0, 0]
[0, 0, 0, 40, 48, 0]
[0, 0, 0, 0, 40, 0]
[0, 0, 0, 0, 0, 0]]
length: 3
[[0, 0, 0, 0, 0, 0]
[0, 3, 30, 159, 0, 0]
[0, 0, 15, 135, 159, 0]
[0, 0, 0, 40, 48, 0]
[0, 0, 0, 0, 40, 0]
[0, 0, 0, 0, 0, 0]]
length: 4
[[0, 0, 0, 0, 0, 0]
[0, 3, 30, 159, 167, 0]
[0, 0, 15, 135, 159, 0]
[0, 0, 0, 40, 48, 0]
[0, 0, 0, 0, 40, 0]
[0, 0, 0, 0, 0, 0]]
Maximum coins collected: 167
```

#### Minimum Cost to Merge Stones

##### Problem

- **Objective**: You are given `n` piles of stones, where each pile has a positive integer number of stones. You can merge adjacent piles into one pile, and the cost of merging is the sum of the stones in the two piles. Your goal is to minimize the cost of merging all piles into one.
- **Constraints**: The merging of piles must be done in sequential pairs.

##### State

- **State Definition**: Let `dp[i][j]` represent the minimum cost to merge the stones from index `i` to `j` into one pile.

##### Base Cases

- **Single Pile**: `dp[i][i] = 0` since no cost is required to merge a single pile.

##### Transition

The transition depends on merging the subarray `stones[i...j]` into multiple subarrays (based on the value of `K`), and then finally merging those subarrays into one pile.

To achieve this:

1. **Intermediate Costs**: First, consider merging `stones[i...j]` into exactly `K` piles. This can be done by splitting `stones[i...j]` into two parts: `stones[i...mid]` and `stones[mid+1...j]`, and ensuring that each part is reduced to exactly `K-1` piles. This is because merging `K` piles into one requires reducing other subarrays into `K-1` piles.

   1. **Final Merge Cost**: Once you have `K` piles, you can merge them into one, which costs the sum of elements in `stones[i...j]`.
2. The DP relation is:

   `dp[i][j] = min​(dp[i][mid] + dp[mid+1][j]) + sum(stones[i...j])`for all `i ≤ mid < j`

   But you only add the sum of `stones[i...j]` if you can reduce the segment into exactly one pile.

##### Solution

- **Final Answer**: The minimum cost to merge all the piles from `0` to `n-1` into one is found in `dp[0][n-1]`.

```java
 public int mergeStones(int[] stones, int k) {
    int n = stones.length;
    if ((n - 1) % (k - 1) != 0)
        return -1; // If impossible to merge into one stone

    // Initialize prefix sum array
    int[] prefixSum = new int[n + 1];
    for (int i = 0; i < n; ++i) {
        prefixSum[i + 1] = prefixSum[i] + stones[i];
    }

    // DP table to store minimum costs
    int[][] dp = new int[n][n];

    // Fill DP table
    for (int len = k; len <= n; ++len) { // Iterate over subarray lengths
        for (int i = 0; i + len - 1 < n; ++i) { // Iterate over starting index i
            int j = i + len - 1; // Ending index j
            dp[i][j] = Integer.MAX_VALUE;

            // Check possible partitions
            for (int m = i; m < j; m += (k - 1)) {
                dp[i][j] = Math.min(dp[i][j], dp[i][m] + dp[m + 1][j]);
            }

            // If the segment can be merged into one pile, add the sum
            if ((j - i) % (k - 1) == 0) {
                dp[i][j] += prefixSum[j + 1] - prefixSum[i];
            }
        }
    }

    return dp[0][n - 1]; // Minimum cost to merge the entire array into one stone
}
```

```
int[] stones = {3, 2, 4, 1};
int K = 2;

length: 2
[[0, 5, 0, 0]
[0, 0, 6, 0]
[0, 0, 0, 5]
[0, 0, 0, 0]]
length: 3
[[0, 5, 14, 0]
[0, 0, 6, 12]
[0, 0, 0, 5]
[0, 0, 0, 0]]
length: 4
[[0, 5, 14, 20]
[0, 0, 6, 12]
[0, 0, 0, 5]
[0, 0, 0, 0]]
Minimum cost to merge stones: 20
```

### Checklist for a new problem

1. **State:** What does `dp[i][j]` mean for the subarray `i..j`?
2. **Base:** What is `dp[i][i]`? Do you also need a length-2 base?
3. **Transition:** Does the answer depend only on the ends (A), or on a split point (B)? For B, is `k` a boundary or a chosen element?
4. **Order:** Loop by `len`, then `i`, with `j = i + len - 1`.
5. **Bounds:** Watch `dp[i+1][j-1]` at `len = 2`, and `dp[k+1][j]` or `dp[i][k-1]` at the edges. Pad the array or add a base case.
6. **Answer:** `dp[0][n-1]`, or something derived from the whole table, like counting the `true` cells.

**Cases that need extra care**

- **Merge Stones with** `K`**:** The page’s solution steps `m` by `k - 1` and only adds the range sum when `(j - i) % (k - 1) == 0`.
- **Sums over a range:** Use a prefix-sum array, as in the page’s Merge Stones code.

### Problems List

### Medium

- [Arithmetic Slices](https://leetcode.com/problems/arithmetic-slices/) - Medium
- [Predict the Winner](https://leetcode.com/problems/predict-the-winner/) - Medium
- [Minimum Score Triangulation of Polygon](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/) - Medium
- [Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) - Medium
- [Minimum Cost Tree From Leaf Values](https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/) - Medium
- [Stone Game VII](https://leetcode.com/problems/stone-game-vii/) - Medium

### Hard

- [Number of Sets of K Non-Overlapping Line Segments](https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/) - Hard
- [Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) - Hard
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/) - Hard
- [Remove Boxes](https://leetcode.com/problems/remove-boxes/) - Hard
- [Strange Printer](https://leetcode.com/problems/strange-printer/) - Hard
- [Valid Permutations for DI Sequence](https://leetcode.com/problems/valid-permutations-for-di-sequence/) - Hard
- [Minimum Cost to Merge Stones](https://leetcode.com/problems/minimum-cost-to-merge-stones/) - Hard
- [Allocate Mailboxes](https://leetcode.com/problems/allocate-mailboxes/) - Hard
- [Minimum Cost to Cut a Stick](https://leetcode.com/problems/minimum-cost-to-cut-a-stick/) - Hard
- [Stone Game V](https://leetcode.com/problems/stone-game-v/) - Hard

