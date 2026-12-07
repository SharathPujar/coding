# Classic

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/51281930

### Kadane's algorithm

| **Problem** | **Approach** |
| --- | --- |
| [Maximum Subarray](https://leetcode.com/problems/maximum-subarray) | **1\. State Parameters**<br>- `i` - max subarray sum ending at i<br>**2\. Base**<br>- `sum = nums[0]` - if length is 1, maximum subarray sum ending at index i is first number.<br>- `max = nums[0]` - if length is 1, maximum subarray sum so far is first number.<br>**3\. State and Transition**<br>- Calculate max sum ending at i, and update max if it is max.<br>- `sum = Math.max(nums[i], sum+ nums[i])` for i in 1 → n.<br>- `max = Math.max(max, sum)`<br>**4\. Optimization**<br>- Time complexity: *O*(*N*)<br>- Space complexity: *O*(1) |
| [Longest Turbulent Subarray](https://leetcode.com/problems/longest-turbulent-subarray) | **1\. State Parameters**<br>- `i` - max turbulent size ending at i.<br>**2\. Base**<br>- `count = 1` - turbulent array size is 1 for array size 1.<br>- `max = 1` - max turbulent array size is 1 for array size 1.<br>**3\. State and Transition**<br>- Update count<br>- if there was a change - `if(flag && arr[i] > arr[i - 1] \|\| !flag && arr[i] < arr[i - 1])`, increment count - `count++`<br>- if no change, reset count - `count = arr[i] == arr[i - 1] ? 1 : 2`<br>- Update `flag` - true if current num is smaller than previous - `change = arr[i] < arr[i - 1] ? true : false`<br>- Update `max` - `max = Math.max(max, count)`<br>**4\. Optimization**<br>- Time complexity: *O*(*N*)<br>- Space complexity: *O*(1) |
| [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Bitwise ORs of Subarrays](https://leetcode.com/problems/bitwise-ors-of-subarrays) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Subarray Sum with One Deletion](https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [K-Concatenation Maximum Sum](https://leetcode.com/problems/k-concatenation-maximum-sum) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Largest Divisible Subset](https://leetcode.com/problems/largest-divisible-subset) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Length of Longest Fibonacci Subsequence](https://leetcode.com/problems/length-of-longest-fibonacci-subsequence) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

### Longest Common Subsequence

| **Problem** | **Approach** |
| --- | --- |
| [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence) | **1\. State Parameters**<br>`i, j` - index of text 1 and 2.<br>**2\. State and Transition**<br>- If characters match - `dp[i][j] = dp[i - 1][j - 1] + 1`<br>- If characters do not match - `dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1])`<br>**3\. Optimization**<br>- Time complexity: *O*(*MN*)<br>- Space complexity: *O(MN)* |
| [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring) | **1\. State Parameters**<br>- `i, j` - starting and ending index of the substring<br>**2\. Base**<br>- `dp[i][i] = true` - A single character alone is a Palindrome<br>- `dp(i,i+1)=true` `if si​=si+1`\- Double letter substrings composed of same letter are palindromes<br>**3\. State and Transition**<br>- `dp(i,j)=true` `if si​=sj && dp(i+1, j-1)` - A string is considered a palindrome if:<br>- Its first and last characters are equal, and<br>- The rest of the string (excluding the boundary characters) is also a palindrome.<br>**4\. Optimization**<br>- Time Complexity: *O*(*N*2)<br>- Space Complexity: *O*(*N*2) - Space can be optimized to *O*(1) by using a different approach - “Expand Around Possible Centers” |
| [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Wildcard Matching](https://leetcode.com/problems/wildcard-matching) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Edit Distance](https://leetcode.com/problems/edit-distance) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Interleaving String](https://leetcode.com/problems/interleaving-string) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Shortest Common Super sequence](https://leetcode.com/problems/shortest-common-supersequence) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Minimum Insertion Steps to Make a String Palindrome](https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Max Dot Product of Two Subsequences](https://leetcode.com/problems/max-dot-product-of-two-subsequences) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Length of Repeated Subarray](https://leetcode.com/problems/maximum-length-of-repeated-subarray) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

### Longest Increasing Subsequence

| **Problem** | **Approach** |
| --- | --- |
| [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence) | **1\. State Parameters**<br>- `i` - longest increasing subsequence ending at i.<br>**2\. State and Transition**<br>- `dp[i] = Math.max(dp[i], dp[j] + 1)` `if (nums[i] > nums[j])` - for j < i<br>- `longest = Math.max(longest, dp[i])`<br>**3\. Optimization**<br>- Time Complexity: *O*(*N*2)<br>- Space Complexity: *O*(*N*) |
| [Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes) | **1\. State Parameters**<br>- `i` - longest increasing subsequence ending at i.<br>**2\. Prep**<br>- Sort the array by first dimension<br>**3\. State and Transition**<br>- `dp[i] = Math.max(dp[i], dp[j] + 1)` `if (envelopes[i][0] != envelopes[j][0] && envelopes[i][1] > envelopes[j][1])` - for j < i<br>- `longest = Math.max(longest, dp[i])`<br>**3\. Optimization**<br>- Time Complexity: *O*(*N*2) - Can be achieved O(*NlogN*) by using binary search<br>- Space Complexity: *O*(*N*) |
| [Number of Longest Increasing Subsequence](https://leetcode.com/problems/number-of-longest-increasing-subsequence) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Delete Columns to Make Sorted III](https://leetcode.com/problems/delete-columns-to-make-sorted-iii) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Make Array Strictly Increasing](https://leetcode.com/problems/make-array-strictly-increasing) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Minimum Number of Removals to Make Mountain Array](https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Height by Stacking Cuboids](https://leetcode.com/problems/maximum-height-by-stacking-cuboids) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

### 2D Grid Traversal - Just use DFS?

| **Problem** | **Approach** |
| --- | --- |
| [Where Will the Ball Fall](https://leetcode.com/problems/where-will-the-ball-fall) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Non Negative Product in a Matrix](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Dungeon Game](https://leetcode.com/problems/dungeon-game) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Cherry Pickup](https://leetcode.com/problems/cherry-pickup) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Number of Paths with Max Score](https://leetcode.com/problems/number-of-paths-with-max-score) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Cherry Pickup II](https://leetcode.com/problems/cherry-pickup-ii) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Kth Smallest Instructions](https://leetcode.com/problems/kth-smallest-instructions) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Unique Paths](https://leetcode.com/problems/unique-paths) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Unique Paths II](https://leetcode.com/problems/unique-paths-ii) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

### Cumulative Sum

| **Problem** | **Approach** |
| --- | --- |
| [Count Submatrices With All Ones](https://leetcode.com/problems/count-submatrices-with-all-ones) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Ways to Make a Fair Array](https://leetcode.com/problems/ways-to-make-a-fair-array) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Points You Can Obtain from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards) | **1\. State Parameters**<br>- `i` - index in the array<br>**2\. State and Transition**<br>- Select all cards from the beginning.<br>- Select all cards from the end.<br>- Select some cards from the beginning and the rest from the end.<br>- Calculate prefix sum for first and last k card points.<br>`frontSetOfCards[i + 1] = cardPoints[i] + frontSetOfCards[i];`<br>`rearSetOfCards[i + 1] = cardPoints[n - i - 1] + rearSetOfCards[i];` for all i < k<br>- Let `i` be the number of cards we take from front.<br>`int currentScore = frontSetOfCards[i] + rearSetOfCards[k - i];`<br>`maxScore = Math.max(maxScore, currentScore);` for all i < k<br>**3\. Optimization**<br>- Time complexity: *O*(*k*).<br>- Space complexity: *O*(*k*). Can be improved to O(1) |
| [Max Sum of Rectangle No Larger Than K](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Super Washing Machines](https://leetcode.com/problems/super-washing-machines) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximum Sum of 3 Non-Overlapping Subarrays](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Number of Submatrices That Sum to Target](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Get the Maximum Score](https://leetcode.com/problems/get-the-maximum-score) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Maximal Square](https://leetcode.com/problems/maximal-square) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Largest Plus Sign](https://leetcode.com/problems/largest-plus-sign) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Push Dominoes](https://leetcode.com/problems/push-dominoes) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Largest 1-Bordered Square](https://leetcode.com/problems/largest-1-bordered-square) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Count Square Submatrices with All Ones](https://leetcode.com/problems/count-square-submatrices-with-all-ones) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |
| [Matrix Block Sum](https://leetcode.com/problems/matrix-block-sum) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

### HashMap (sub-array)

| **Problem** | **Approach** |
| --- | --- |
| [Maximum Number of Non-Overlapping Subarrays With Sum Equals Target](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target) | **1\. State Variables**<br>- `i` - index in the array<br>**2\. State Parameters**<br>- `prefixMap` - contains prefix sum at index i.<br>- `availableIndex` - left most index available.<br>- `remain` - `prefixSum - target`<br>**2\. State and Transition**<br>- For `i` in `[0, n-1]`, calculate `remain` and check if `prefixMap` contains remain whose index is available - inclusive<br>- `int remain = prefixSum - target;`<br>- `res++; availableIdx=i;` `if (map.containsKey(remain) && map.get(remain)>=availableIdx)`<br>- `map.put(prefixSum, i);`<br>**3\. Optimization**<br>- Time complexity: *O*(*N*).<br>- Space complexity: *O*(*N*). |
| [Find Two Non-overlapping Sub-arrays Each With Target Sum](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum) | **1\. State Variables**<br>- `i` - index in the array<br>**2\. State Parameters**<br>- `left[i]` - the size of the min size subarray in `arr[0, i]` that sums up to target<br>- `right[i]` - the size of the min size subarray in `arr[i, n - 1]` that sums up to target.<br>**3\. State and Transition**<br>- For `i` in `[0, n-1]`, calculate left<br>- `best = Math.min(best, i - map.get(sum - target))` `if (map.containsKey(sum - target))`<br>- `left[i] = best;`<br>- `map.put(sum, i);`<br>- Reset map and sum. For `i` in `[0, n-1]`, calculate right.<br>- `best = Math.min(best, map.get(sum - target) - i);` `if (map.containsKey(sum - target))`<br>- `right[i] = best;`<br>- `map.put(sum, i);`<br>- Combine the two subarrays and find the min. For `i` in `[1, n-1]`<br>- `result = Math.min(result, left[i - 1] + right[i])` `if (left[i - 1] != Integer.MAX_VALUE && right[i] != Integer.MAX_VALUE)`<br>**4\. Optimization**<br>- Time complexity: *O*(*N*).<br>- Space complexity: *O*(*N*). |
| [Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum) | **1\. State Parameters**<br>**2\. State and Transition**<br>**3\. Optimization** |

