# Monotonic Deque

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/79527956

## Concept

Monotonic deque is a powerful tool for solving various coding problems, especially those involving sliding windows or range queries where you need to maintain a sequence of elements in either increasing or decreasing order

<https://www.youtube.com/watch?v=29OnjVQ-fk4>

### Template

```java
for (int i = 0; i < k; i++) {
    while (!dq.isEmpty() && nums[i] >= nums[dq.peekLast()]) {
        dq.pollLast();
    }
    dq.offerLast(i);
}
res[0]  = nums[dq.peekFirst()];

for (int i = k; i < nums.length; i++) {
    // remove numbers out of range k
    if (dq.peekFirst() == i - k) {
        dq.pollFirst();
    }

    while (!dq.isEmpty() && nums[i] >= nums[dq.peekLast()]) {
        dq.pollLast();
    }

    dq.offerLast(i);

    res[i-k+1] = nums[dq.peekFirst()];
}
```

## Patterns

### Sliding Window Maximum

#### Sliding Window Maximum

##### Example

```
Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
```

##### Approach

A very efficient way to solve this problem is to use a **Deque** (double-ended queue). The idea is to maintain a deque that stores the indices of elements in the current window. The deque is maintained in such a way that the maximum element's index is always at the front, and the deque only stores useful elements (i.e., those that might be the maximum in the current or upcoming windows).

1. Initialize a Deque**:**

   - The deque will store the indices of elements in the array `nums`. The front of the deque will hold the index of the maximum element for the current window.
2. Iterate Through the Array:

   - For each element `nums[i]`:

     - Remove indices that are out of the current window (i.e., indices less than `i - k + 1`).
     - Remove indices from the back of the deque while the current element is greater than the element corresponding to those indices (because the current element is a better candidate for maximum in future windows).
     - Add the current index `i` to the deque.
     - If the window has formed (i.e., `i >= k - 1`), add the element at the front of the deque (which is the maximum for the current window) to the result list.
3. Return the Result:

   - The result list will contain the maximums for all sliding windows.

```java
public int[] maxSlidingWindow(int[] nums, int k) {
    if (nums == null || nums.length == 0) {
        return new int[0];
    }

    int n = nums.length;
    int[] result = new int[n - k + 1];
    int resultIndex = 0;

    Deque<Integer> deque = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
        // Remove indices that are out of bounds for the current window
        if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
            deque.pollFirst();
        }

        // Remove elements that are less than the current element
        while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
            deque.pollLast();
        }

        // Add the current element's index to the deque
        deque.offerLast(i);

        // If the window has formed, add the front of the deque to the result
        if (i >= k - 1) {
            result[resultIndex++] = nums[deque.peekFirst()];
        }
    }

    return result;
}
```

### with Prefix Sum

#### Shortest Subarray with Sum at Least K

Given an integer array `nums` and an integer `K`, find the length of the shortest, non-empty subarray of `nums` with a sum of at least `K`. If there is no such subarray, return `-1`.

##### Example

```
Input: nums = [2, -1, 2], K = 3
Output: 3
```

##### Approach

To solve this problem efficiently, we use a prefix sum array and a deque. The key idea is to maintain a deque that helps us find the smallest subarray with a sum of at least `K` in a single pass through the array.

1. Prefix Sum Array:

   - Compute the prefix sum array `P`, where `P[i]` represents the sum of the elements from the start of the array up to, but not including, the `i-th` element.
   - For an array `nums`, `P[i] = P[i-1] + nums[i-1]` (with `P[0] = 0`).
2. Deque for Indices:

   - Use a deque to store indices of the prefix sum array. The deque will help maintain the indices in a way that the prefix sums corresponding to those indices are increasing.
   - As you iterate through the prefix sum array, for each `i`:

     - Check for Valid Subarrays: While there are indices in the deque and `P[i] - P[deque[0]] >= K`, calculate the subarray length `i - deque[0]`, and update the minimum length found.
     - Maintain Increasing Order: While there are indices in the deque and `P[i] <= P[deque.back()]`, pop the back of the deque (this maintains the increasing order of prefix sums in the deque).
     - Push the current index `i` into the deque.
3. Return Result:

   - If a valid subarray was found, return the minimum length. Otherwise, return `-1`.

```java
public int shortestSubarray(int[] nums, int K) {
    int n = nums.length;
    long[] P = new long[n + 1];  // Prefix sum array
    for (int i = 0; i < n; i++) {
        P[i + 1] = P[i] + nums[i];
    }

    int minLength = n + 1;  // Initialize to an impossible large length
    Deque<Integer> deque = new LinkedList<>();

    for (int i = 0; i <= n; i++) {
        // Check if we can remove elements from the front
        while (!deque.isEmpty() && P[i] - P[deque.peekFirst()] >= K) {
            minLength = Math.min(minLength, i - deque.pollFirst());
        }

        // Maintain the deque increasing order
        while (!deque.isEmpty() && P[i] <= P[deque.peekLast()]) {
            deque.pollLast();
        }

        // Add current index to the deque
        deque.offerLast(i);
    }

    return minLength < n + 1 ? minLength : -1;
}
```

### with Dynamic Programming

#### Constrained Subsequence Sum

##### Problem Description

Given an integer array `nums` and an integer `k`, return the maximum sum of a non-empty subsequence of `nums` such that the difference between the indices of any two elements in the subsequence is at most `k`.

##### Example

- `Input: nums = [10, 2, -10, 5, 20], k = 2 Output: 37`

The subsequence \[10, 5, 20\] has a sum of `10 + 5 + 20 = 35`, and the subsequence \[10, 2, 20\] has a sum of `10 + 2 + 20 = 32`. However, the optimal subsequence includes skipping the negative number, leading to the subsequence `[10, 20]` with a sum of `10 + 20 = 30`.

- `Input: nums = [-1, -2, -3], k = 1 Output: -1`

The best subsequence is just the first element `[-1]` as any subsequence that includes more than one element will have a smaller sum.

##### Approach

The problem can be efficiently solved using dynamic programming combined with a monotonic deque to optimize the calculation of the maximum sum of valid subsequences.

1. Dynamic Programming Definition**:**

   - Let `dp[i]` be the maximum sum of a subsequence ending at index `i`. The formula for updating `dp[i]` is:

     - `dp[i] = nums[i] + max(dp[j])`, where `i - k <= j < i`.
   - Here, `dp[j]` is the maximum sum of subsequences ending at some index within the range of `k` elements before `i`.
2. Optimize with Monotonic Deque:

   - To efficiently find the maximum value of `dp[j]` within the last `k` elements, use a deque.
   - The deque will store indices of the `dp` array in decreasing order of their values.
3. Iterate Through the Array:

   - For each element in `nums`, compute `dp[i]` using the maximum value from the deque (which corresponds to the maximum sum of valid subsequences ending before `i`).
   - Add `nums[i]` to the maximum value found and update `dp[i]`.
   - Maintain the deque by removing elements that are out of the valid range and ensure it only stores the indices of the most useful `dp` values.
4. Return the Maximum Value:

   - The answer is the maximum value in the `dp` array.

```java
public int constrainedSubsetSum(int[] nums, int k) {
    int n = nums.length;
    int[] dp = new int[n];
    int maxSum = nums[0]; // Initialize maxSum to the first element
    Deque<Integer> deque = new LinkedList<>();

    for (int i = 0; i < n; i++) {
        // If the deque is not empty, get the maximum value from the front of the deque
        if (!deque.isEmpty()) {
            dp[i] = Math.max(nums[i], nums[i] + dp[deque.peekFirst()]);
        } else {
            dp[i] = nums[i];
        }

        // Update the maximum sum found so far
        maxSum = Math.max(maxSum, dp[i]);

        // Maintain the deque: remove indices that are out of range (i - k)
        while (!deque.isEmpty() && deque.peekFirst() < i - k) {
            deque.pollFirst();
        }

        // Maintain the decreasing order in the deque
        while (!deque.isEmpty() && dp[deque.peekLast()] <= dp[i]) {
            deque.pollLast();
        }

        // Add the current index to the deque
        deque.offerLast(i);
    }

    return maxSum;
}
```

## Summary

Monotonic deques are highly useful in problems involving sliding windows, range queries, and dynamic programming, where you need to efficiently maintain and query a sequence of elements in sorted order. By ensuring that elements within the deque adhere to a strict order, you can optimize both time and space complexity in these scenarios, making it a vital tool in competitive programming and algorithm design.

