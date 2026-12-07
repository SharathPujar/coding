# Linear

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/53968944

### Characteristics

- **Linear Recurrence Relation**: The relation between the current state and previous states forms a linear chain.
- **Sequential Dependency**: The problem can be solved by iterating over the sequence and building the solution step-by-step.
- **Optimal Substructure**: The optimal solution to the problem can be constructed from the optimal solutions of its subproblems.

### Examples

#### Fibonacci Sequence:

- **Problem**: Each number is the sum of the two preceding ones, starting from `0` and `1`. Calculate the `n`\-th Fibonacci number.
- **State**: `dp[i]` represents the `i`\-th Fibonacci number.
- **Base Cases**: `dp[0] = 0`, `dp[1] = 1`.
- **Transition**: `dp[i] = dp[i-1] + dp[i-2]`.
- **Solution**: The `n`\-th Fibonacci number is `dp[n]`.

#### Longest Increasing Subsequence (LIS):

- **Problem**: Find the length of the longest increasing subsequence in an array.
- Input: `[10,9,2,5,3,7,101,18]` Output: 4 `[2,3,7,101]`
- **State**: `dp[i]` represents the length of the longest increasing subsequence that ends at index `i`.
- **Base Case**: `dp[i] = 1` for all `i` (each element alone is an increasing subsequence).
- **Transition**: For each `j < i`, if `arr[j] < arr[i]`, then `dp[i] = max(dp[i], dp[j] + 1)`.
- **Solution**: The length of the LIS is the maximum value in `dp`.

### Problems List

### Easy

- [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) - Easy
- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) - Easy
- [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) - Easy
- [Divisor Game](https://leetcode.com/problems/divisor-game/) - Easy
- [Counting Bits](https://leetcode.com/problems/counting-bits/) - Easy

### Medium

- [Greatest Sum Divisible by Three](https://leetcode.com/problems/greatest-sum-divisible-by-three/) - Medium
- [Decode Ways](https://leetcode.com/problems/decode-ways/) - Medium
- [Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) - Medium
- [House Robber](https://leetcode.com/problems/house-robber/) - Medium
- [Perfect Squares](https://leetcode.com/problems/perfect-squares/) - Medium
- [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) - Medium
- [Coin Change](https://leetcode.com/problems/coin-change/) - Medium
- [Integer Break](https://leetcode.com/problems/integer-break/) - Medium
- [Count Numbers with Unique Digits](https://leetcode.com/problems/count-numbers-with-unique-digits/) - Medium
- [Wiggle Subsequence](https://leetcode.com/problems/wiggle-subsequence/) - Medium
- [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) - Medium
- [Maximum Length of Pair Chain](https://leetcode.com/problems/maximum-length-of-pair-chain/) - Medium
- [Best Time to Buy and Sell Stock with Transaction Fee](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) - Medium
- [Delete and Earn](https://leetcode.com/problems/delete-and-earn/) - Medium
- [Domino and Tromino Tiling](https://leetcode.com/problems/domino-and-tromino-tiling/) - Medium
- [Knight Dialer](https://leetcode.com/problems/knight-dialer/) - Medium
- [Minimum Cost For Tickets](https://leetcode.com/problems/minimum-cost-for-tickets/) - Medium
- [Partition Array for Maximum Sum](https://leetcode.com/problems/partition-array-for-maximum-sum/) - Medium
- [Filling Bookcase Shelves](https://leetcode.com/problems/filling-bookcase-shelves/) - Medium
- [Longest Arithmetic Subsequence of Given Difference](https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/) - Medium

### Hard

- [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) - Hard
- [Student Attendance Record II](https://leetcode.com/problems/student-attendance-record-ii/) - Hard
- [Decode Ways II](https://leetcode.com/problems/decode-ways-ii/) - Hard
- [Triples with Bitwise AND Equal To Zero](https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/) - Hard
- [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/) - Hard
- [Minimum Number of Taps to Open to Water a Garden](https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/) - Hard
- [Count All Valid Pickup and Delivery Options](https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/) - Hard
- [Stone Game III](https://leetcode.com/problems/stone-game-iii/) - Hard
- [Restore The Array](https://leetcode.com/problems/restore-the-array/) - Hard
- [Form Largest Integer With Digits That Add up to Target](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/) - Hard
- [Stone Game IV](https://leetcode.com/problems/stone-game-iv/) - Hard

