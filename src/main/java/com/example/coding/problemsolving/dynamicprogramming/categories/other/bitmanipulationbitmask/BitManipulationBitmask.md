# Bit manipulation/ Bitmask

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/54296613

Bit Manipulation and Bit Mask DP are powerful techniques often used in dynamic programming to efficiently solve problems that involve subsets, combinations, or permutations of a set. By representing subsets as binary numbers, you can use bitwise operations to manipulate and compute results effectively.

### Key Concepts

1. **Bit Manipulation**: This involves using bitwise operators (like AND `&`, OR `|`, XOR `^`, NOT `~`, left shift `<<`, and right shift `>>`) to manipulate individual bits of a number. These operations are very efficient, making them suitable for problems where you need to manage subsets or combinations.
2. **Bit Mask**: A bit mask is a binary number where each bit represents whether an element is included in a subset. For example, if you have a set of 3 elements `{A, B, C}`, the binary number `101` (5 in decimal) can represent the subset `{A, C}`.
3. **Bit Mask DP**: This is a dynamic programming approach where the state is represented by a bitmask, with each bit in the mask indicating whether a particular element is included in the current subset. This technique is particularly useful for solving problems involving combinatorial optimization, such as the Traveling Salesman Problem, subset selection problems, and more.

### Example Problems

#### Traveling Salesman Problem (TSP) - Bit Mask DP

#### Problem

- Given a set of cities and the distances between each pair of cities, find the shortest possible route that visits each city exactly once and returns to the origin city.

#### State

##### State Representation (Bit Masking):

- Use an integer (bitmask) to represent a subset of cities visited so far.
- Each bit in the integer indicates whether a particular city has been visited.
- For example, if n=4n = 4n=4 (4 cities), the bitmask `0110` (binary) represents that cities 1 and 2 have been visited

##### State Definition:

- Let `dp[mask][i]` represent the minimum cost to visit the set of cities indicated by `mask`, ending at city `i`.

#### Base Case:

- The base case is when only the starting city (say city 0) has been visited.
- `dp[1 << 0][0] = 0`: The cost to visit only the starting city and end there is 0.

#### Transition

1. For each state `dp[mask][i]`, consider moving to the next city `j` that has not been visited (i.e., `mask & (1 << j) == 0`).
2. The transition formula is: `dp[mask∣(1<<j)][j] = min(dp[mask∣(1<<j)][j], dp[mask][i] + graph[i][j])`. This equation states that the cost of visiting city `j` next is the minimum of its current value or the cost of visiting all cities in `mask`, then moving from city `i` to city `j`.

#### Solution

- The final solution is found by returning to the starting city after visiting all cities: `final_answer = min(dp[(1<<n)−1][i] + graph[i][0])` where `dp[(1 << n) - 1][i]` represents the cost of visiting all cities and ending at city `i`.

```java
public int tsp(int[][] graph) {
        int n = graph.length;
        int[][] dp = new int[1 << n][n];

        // Initialize the dp table with INF (high cost)
        for (int i = 0; i < (1 << n); i++) {
            Arrays.fill(dp[i], INF);
        }

        // Base case: start at city 0, with only city 0 visited
        dp[1][0] = 0;

        // Fill the dp table
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) { // If city i is in the current set
                    for (int j = 0; j < n; j++) {
                        if ((mask & (1 << j)) == 0) { // If city j is not in the current set
                            int nextMask = mask | (1 << j);
                            dp[nextMask][j] = Math.min(dp[nextMask][j], dp[mask][i] + graph[i][j]);
                        }
                    }
                }
            }
        }

        // Find the minimum cost to return to the starting city
        int finalResult = INF;
        for (int i = 1; i < n; i++) {
            finalResult = Math.min(finalResult, dp[(1 << n) - 1][i] + graph[i][0]);
        }

        return finalResult;
    }
```

```
int[][] graph = {
        {0, 10, 15},
        {10, 0, 35},
        {15, 35, 0}
};

mask: 1
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]]
mask: 2
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]]
mask: 3
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 45]]
mask: 4
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 45]]
mask: 5
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 50, 45]]
mask: 6
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 50, 45]]
mask: 7
[[1073741823, 1073741823, 1073741823]
[0, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 10, 1073741823]
[1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 15]
[1073741823, 1073741823, 1073741823]
[1073741823, 50, 45]]
The minimum cost to complete the tour is: 60
```

#### Subset Sum Problem with Bitmask

#### Problem

- **Objective**: Given an array of integers, determine if there is a subset whose sum is equal to a given target sum.

#### State

- **State Definition**: Use a bitmask to represent the subset and iterate through all possible subsets to check their sums.

#### Transition

- **Transition Relation**:

  - Iterate over all possible subsets using bit manipulation, and for each subset, calculate the sum of its elements.
  - If the sum equals the target, return `true`.

#### Base Cases

- **Empty Subset**: The sum of an empty subset is 0.

#### Solution

- **Final Answer**: Return `true` if any subset has a sum equal to the target, otherwise `false`.

```java
public static boolean subsetSum(int[] nums, int target) {
    int n = nums.length;
    int totalSubsets = 1 << n; // 2^n subsets

    // Iterate over all possible subsets
    for (int mask = 0; mask < totalSubsets; mask++) {
        int sum = 0;

        // Calculate the sum of the current subset
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) { // Check if the ith element is included in the subset
                sum += nums[i];
            }
        }

        // Check if the sum matches the target
        if (sum == target) {
            return true;
        }
    }

    return false;
}
```

```
int[] nums = {3, 34, 4, 12, 5, 2};
int target = 9;

mask: 0
0
mask: 1
3
mask: 2
34
mask: 3
37
mask: 4
4
mask: 5
7
mask: 6
38
mask: 7
41
mask: 8
12
mask: 9
15
mask: 10
46
mask: 11
49
mask: 12
16
mask: 13
19
mask: 14
50
mask: 15
53
mask: 16
5
mask: 17
8
mask: 18
39
mask: 19
42
mask: 20
9
A subset with the given sum exists.
```

#### Partition Equal Subset Sum - Bitmask DP

#### Problem

- **Objective**: Given an array of positive integers, determine if it can be partitioned into two subsets such that the sum of elements in both subsets is equal.

#### State

- **State Definition**: Similar to the subset sum problem, use a bitmask to explore all subsets and see if a subset with half of the total sum exists.

#### Transition

- **Transition Relation**:

  - As you iterate through each possible subset, check if its sum equals `total_sum / 2`.

#### Base Cases

- **Total Sum is Odd**: If the total sum is odd, it’s impossible to partition into two equal subsets, so return `false`.

#### Solution

- **Final Answer**: Return `true` if a subset with sum equal to `total_sum / 2` is found, otherwise `false`.

```java
public boolean canPartition(int[] nums) {
      int totalSum = 0;
      for (int num : nums) {
          totalSum += num;
      }

      // If the total sum is odd, we cannot split it into two equal parts
      if (totalSum % 2 != 0) {
          return false;
      }

      int targetSum = totalSum / 2;

      // Bitmask DP initialization
      int dp = 1;  // Initially, we can only achieve a sum of 0 (dp[0] = 1)

      // Update the bitmask for each number in the array
      for (int num : nums) {
          dp |= (dp << num);  // Shift the current bitmask to the left by num and update
      }

      // Check if the target sum is possible
      return (dp & (1 << targetSum)) != 0;
  }
```

```
int[] nums = {1, 5, 11, 5};

num: 1
3
num: 5
99
num: 11
202851
num: 5
6495331
true
```

#### Minimum XOR Sum of Two Arrays - Bitmask DP

#### Problem

- **Objective**: Given two arrays `nums1` and `nums2`, both of length `n`, find the minimum XOR sum of `nums1[i] ^ nums2[p[i]]` where `p` is a permutation of `[0, 1, ..., n-1]`.

#### State

- **State Definition**: Let `dp[mask]` represent the minimum XOR sum for the subset `mask` of elements from `nums2`.

#### Transition

- **Transition Relation**:

  - For each `mask` and for each element `i`, consider placing `nums1[i]` with an unassigned element from `nums2` and compute the XOR. Update the state as:  
    `dp[mask ∣ (1<<j)] = min(dp[mask ∣ (1<<j)], dp[mask] + (nums1[i] ^ nums2[j]))`.

#### Base Cases

- **Empty Mask**: `dp[0] = 0` because no elements have been paired.

#### Solution

- **Final Answer**: The solution is `dp[(1 << n) - 1]`, which represents the minimum XOR sum for all elements paired.

```java
public int minXORSum(int[] nums1, int[] nums2) {
    int n = nums1.length;
    int[] dp = new int[1 << n];
    Arrays.fill(dp, Integer.MAX_VALUE);
    dp[0] = 0;  // Base case: no elements paired, cost is 0

    // Iterate over all possible states
    for (int mask = 0; mask < (1 << n); mask++) {
        int i = Integer.bitCount(mask);  // Number of set bits in mask (which indicates the number of elements in nums1 paired so far)

        // Try pairing nums1[i] with all unused nums2[j]
        for (int j = 0; j < n; j++) {
            if ((mask & (1 << j)) == 0) {  // If nums2[j] is not yet used
                int newMask = mask | (1 << j);  // Create new mask by setting the j-th bit
                dp[newMask] = Math.min(dp[newMask], dp[mask] + (nums1[i] ^ nums2[j]));
            }
        }
    }

    return dp[(1 << n) - 1];  // dp[all bits set] gives the answer
}
```

```
int[] nums1 = {1, 2};
int[] nums2 = {2, 3};

mask: 0
[0, 3, 2, 2147483647]
mask: 1
[0, 3, 2, 4]
mask: 2
[0, 3, 2, 2]
mask: 3
[0, 3, 2, 2]
2
```

### Summary

- **Bit Manipulation** and **Bitmask DP** are useful in efficiently solving problems involving subsets, permutations, or combinatorial optimization.
- **State**: The state is often defined by a bitmask representing a subset or a partial solution.
- **Transition**: Transitions are handled by manipulating bits to explore new states.
- **Base Cases**: Typically involve the empty subset or initial configurations.
- **Solution**: The solution is usually found by examining the state that represents the full set or final configuration.

These techniques are particularly effective for problems with constraints

Problems List

### Medium

- [Can I Win](https://leetcode.com/problems/can-i-win/) - Medium
- [Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) - Medium
- [Non-negative Integers without Consecutive Ones](https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/) - Medium
- [Numbers At Most N Given Digit Set](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/) - Medium
- [Numbers With Repeated Digits](https://leetcode.com/problems/numbers-with-repeated-digits/) - Medium

### Hard

- [Stickers to Spell Word](https://leetcode.com/problems/stickers-to-spell-word/) - Hard
- [Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) - Hard
- [Smallest Sufficient Team](https://leetcode.com/problems/smallest-sufficient-team/) - Hard
- [Maximum Students Taking Exam](https://leetcode.com/problems/maximum-students-taking-exam/) - Hard
- [Number of Ways to Wear Different Hats to Each Other](https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/) - Hard
- [Minimum Cost to Connect Two Groups of Points](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/) - Hard
- [Maximum Number of Achievable Transfer Requests](https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/) - Hard
- [Distribute Repeating Integers](https://leetcode.com/problems/distribute-repeating-integers/) - Hard
- [Maximize Grid Happiness](https://leetcode.com/problems/maximize-grid-happiness/) - Hard

