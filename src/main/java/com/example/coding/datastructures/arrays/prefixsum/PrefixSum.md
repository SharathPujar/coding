# Prefix Sum

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/77791474/Prefix+Sum

## Concept

A *prefix sum* array is an array where each element at index `i` represents the sum of all elements from the beginning of the array up to index `i`.

```java
prefix[0] = arr[0];
for (int i = 1; i < n; i++) {
    prefix[i] = prefix[i - 1] + arr[i];
}
```

## Patterns

### Basic

#### Range Queries

#### Range Sum Queries

After calculating prefix sum you can calculate sum of range as below

```
sum(l,r) = prefix[r] − prefix[l−1];
```

#### Range XOR Queries

##### Approach:

- Prefix XOR Array:

  - The prefix XOR array `prefixXOR[]` is an array where each element at index `i` represents the XOR of all elements from the start of the array up to index `i`.
  - Formally, `prefixXOR[i] = arr[0] ^ arr[1] ^ ... ^ arr[i]`.
- Range XOR Calculation:

  - The XOR of elements from index `l` to `r` can be computed as:

    - If `l > 0`: `XOR(l, r) = prefixXOR[r] ^ prefixXOR[l-1]`
    - If `l == 0`: `XOR(l, r) = prefixXOR[r]`
  - This works because XOR has the property that `A ^ A = 0` and `A ^ 0 = A`. Using this property, the prefix XOR effectively cancels out the elements before `l`, leaving only the XOR from `l` to `r`.

```java
// Function to preprocess the array and build the prefix XOR array
public static int[] buildPrefixXOR(int[] arr) {
    int n = arr.length;
    int[] prefixXOR = new int[n];

    prefixXOR[0] = arr[0];
    for (int i = 1; i < n; i++) {
        prefixXOR[i] = prefixXOR[i - 1] ^ arr[i];
    }

    return prefixXOR;
}

// Function to handle a range XOR query
public static int rangeXOR(int[] prefixXOR, int l, int r) {
    if (l == 0) {
        return prefixXOR[r];
    } else {
        return prefixXOR[r] ^ prefixXOR[l - 1];
    }
}
```

#### 2D Prefix Sum

Can be applied to higher dimensions as well

_(image: image-20240620-085559.png - see Confluence page)_

S(A) - S(B) - S(C) + S(D)

#### Checking Equilibrium Index

An equilibrium index is an index `i` such that the sum of elements before it is equal to the sum of elements after it. Using prefix sums, you can determine equilibrium indices efficiently.

##### Approach:

To find the equilibrium index, you can use the following approach:

- Compute the Total Sum: First, calculate the sum of all elements in the array.
- Iterate and Check: As you iterate through the array, keep track of the sum of elements to the left of the current index. The right sum for the current index can be derived by subtracting the left sum and the current element from the total sum. If the left sum equals the right sum, the current index is an equilibrium index.

```java
public static List<Integer> findEquilibriumIndices(int[] nums) {
    List<Integer> equilibriumIndices = new ArrayList<>();
    int totalSum = 0;
    int leftSum = 0;

    // Step 1: Calculate the total sum of the array
    for (int num : nums) {
        totalSum += num;
    }

    // Step 2: Iterate through the array and check for equilibrium index
    for (int i = 0; i < nums.length; i++) {
        // The right sum for index i
        int rightSum = totalSum - leftSum - nums[i];
        
        // If left sum equals right sum, then i is an equilibrium index
        if (leftSum == rightSum) {
            equilibriumIndices.add(i);
        }
        
        // Update left sum for the next index
        leftSum += nums[i];
    }

    return equilibriumIndices;
}
```

#### Range Updates - No need for Interviews

##### Difference Arrays

Prefix sums are also used in conjunction with difference arrays, where you perform range updates efficiently. After applying all updates, you can reconstruct the original array by taking prefix sums of the difference array.

##### Approach:

- The difference array `diff[]` is derived from the original array `arr[]`.
- For any update `(l, r, val)`, you increment `diff[l]` by `val` and decrement `diff[r + 1]` by `val`.
- To get the updated values of the original array after all operations, take the prefix sum of the difference array.

```java
// Method to perform range updates using a difference array
public static void applyRangeUpdates(int[] arr, int[][] updates) {
    int n = arr.length;
    int[] diff = new int[n + 1];  // Create the difference array

    // Apply all range updates to the difference array
    for (int[] update : updates) {
        int l = update[0];
        int r = update[1];
        int val = update[2];

        diff[l] += val;  // Increment at the start index
        if (r + 1 < n) {
            diff[r + 1] -= val;  // Decrement just after the end index
        }
    }

    // Construct the final array by applying the difference array
    arr[0] = diff[0];
    for (int i = 1; i < n; i++) {
        arr[i] = arr[i - 1] + diff[i];
    }
}

public static void main(String[] args) {
    int[] arr = {0, 0, 0, 0, 0};  // Initial array of size 5
    int[][] updates = {
        {1, 3, 2},   // Add 2 to all elements in range [1, 3]
        {2, 4, 3},   // Add 3 to all elements in range [2, 4]
        {0, 2, -2}   // Subtract 2 from all elements in range [0, 2]
    };

    applyRangeUpdates(arr, updates);

    // Output the final array after applying all updates
    System.out.println("Final array after all range updates: " + Arrays.toString(arr));
}
```

#### With HashMaps

- Count subarray sums with some condition (ex: equals/divisible by k)

#### Finding Number of Subarrays with Sum Exactly K

##### Approach:

- Use a `HashMap` to store the frequency of prefix sums encountered as we iterate through the array.
- For each element, compute the current prefix sum and check if `prefixSum - k` exists in the `HashMap`. If it does, it means that there is a subarray that sums to `k`.
- Increment the count by the frequency of `prefixSum - k` and update the `HashMap` with the current prefix sum.

_(image: subarray_sum_map.gif - see Confluence page)_

```java
public static int subarraySum(int[] nums, int k) {
    HashMap<Integer, Integer> prefixSumCount = new HashMap<>();
    int currentSum = 0;
    int count = 0;

    // Initialize with 0 sum having one occurrence
    prefixSumCount.put(0, 1);

    for (int num : nums) {
        currentSum += num;

        // Check if there is a prefix sum that we can subtract to get the sum k
        if (prefixSumCount.containsKey(currentSum - k)) {
            count += prefixSumCount.get(currentSum - k);
        }

        // Update the frequency of the current sum in the map
        prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);
    }

    return count;
}
```

#### Subarray sums divisible by k

```java
class Solution {
  public int subarraysDivByK(int[] nums, int k) {
    // remainder -> how many prefixes so far had this remainder
    Map<Integer, Integer> remainderCount = new HashMap<>();
    remainderCount.put(0, 1);   // the empty prefix has remainder 0

    int count = 0;
    int remainder = 0;          // remainder of the running total (prefix sum) so far

    for (int num : nums) {
        remainder = (remainder + num) % k;

        // Java gives negative remainders for negative numbers (-2 % 5 = -2).
        // Shift it up so that -2 and 3 are treated as the same remainder.
        if (remainder < 0) {
            remainder += k;
        }

        // Every earlier prefix with this same remainder forms a valid subarray with the current position.
        int matches = remainderCount.getOrDefault(remainder, 0);
        count += matches;

        remainderCount.put(remainder, matches + 1);
    }
    return count;
}
}
```

- Maximum length subarray sum with some condition

#### Maximum length Subarray sum equals k

```java
public int maxSubArrayLen(int[] nums, int k) {
    // Create a hashmap to store the sum up to the current index as the key
    // and the index as the value.
    Map<Long, Integer> sumToIndexMap = new HashMap<>();
    // Initialize the map with base case: a sum of 0 before index -1
    sumToIndexMap.put(0L, -1);
  
    // This will hold the maximum length of the subarray found so far
    int maxLength = 0;
  
    // This will keep track of the running sum
    long sum = 0;
  
    // Loop through every element in the array
    for (int i = 0; i < nums.length; ++i) {
        // Update the running sum with the current element
        sum += nums[i];
      
        // If a subarray ending at index i has a sum of (sum - k),
        // then a subarray with sum k exists.
        if (sumToIndexMap.containsKey(sum - k)) {
            // Compare and store the maximum length found so far
            maxLength = Math.max(maxLength, i - sumToIndexMap.get(sum - k));
        }
      
        // If the current sum has not been seen before,
        // add it to the map with the corresponding index.
        sumToIndexMap.putIfAbsent(sum, i);
    }
  
    // Return the maximum length of the subarray found
    return maxLength;
}
```

#### Minimum Operations to Reduce X to Zero

You are given an integer array `nums` and an integer `x`. In one operation, you can either remove the leftmost or the rightmost element from the array `nums` and subtract its value from `x`. Note that this **modifies** the array for future operations.

Return *the* ***minimum number*** *of operations to reduce* `x` *to* ***exactly*** `0` *if it is possible, otherwise, return* `-1`. 

**Example 1:**

```
Input: nums = [1,1,4,2,3], x = 5
Output: 2
Explanation: The optimal solution is to remove the last two elements to reduce x to zero.
```

**Example 2:**

```
Input: nums = [5,6,7,8,9], x = 4
Output: -1
```

**Example 3:**

```
Input: nums = [3,2,20,1,1,3], x = 10
Output: 5
Explanation: The optimal solution is to remove the last three elements and the first two elements (5 operations in total) to reduce x to zero.
```

  
Initially, this question might look like a DP problem: pick either left or right recursively and collect the number of operations along the way. A brute force approach would result in an `O(2^n)` complexity which isn't great. Memoization would improve this but we'll exceed the memory limit as I've tested. Besides, we can do better.

By simply reframing the question, we can come up with an `O(n)` complexity solution. The difficulty in this question arises from deciding whether to choose the left or the right element to remove at any given point. However, while we're removing elements from the array, we're definitely going to be letting some elements remain as well. In particular, the middle elements.

**Key observation:**

> The number of elements removed equals n minus the number of elements that *aren't* removed.
> 
> Therefore, to find the minimum number of elements to remove, we can find the maximum number of elements to not remove!
> 
> _(image: image-20241017-075355.png - see Confluence page)_

So, instead of trying to find the minimum number of operations, why don't we focus on finding the longest subarray in the middle. One main thing to note is that our subarray should sum to sum - x (where sum is the sum of all elements in our array).Why? because the middle elements are technically the ones we don't want. If the sum of the outer elements equals x, then we're looking for a middle sum of sum - x. If this doesn't quite make sense, pay attention to the below diagram with nums = \[1,5,3,9,1,7,1,3\], x = 12:(Keep in mind that this approach only works due to the absence of negative numbers!)

```java
public int minOperations(int[] nums, int x) {
	int sum = 0;
	for (int num: nums) sum += num;

	int maxLength = -1, currSum = 0;
	for (int l=0, r=0; r<nums.length; r++) {
		currSum += nums[r];
		while (l <= r && currSum > sum - x) currSum -= nums[l++];
		if (currSum == sum - x) maxLength = Math.max(maxLength, r-l+1);
	}

	return maxLength == -1 ? -1 : nums.length - maxLength;
}
```

### Applied

#### With Dynamic Programming

#### Kadane's Algorithm for Maximum Subarray Sum

Prefix sums can be used to understand the idea behind Kadane's algorithm, where you track the maximum subarray sum ending at each position by comparing current elements to prefix sums.

##### Approach:

Kadane’s algorithm works by iterating through the array while keeping track of the current subarray sum and the maximum subarray sum found so far. At each element, you decide whether to include the current element in the existing subarray or start a new subarray with the current element as the first element. The maximum sum found during this process is the result.

```java
public static int maxSubArray(int[] nums) {
    int maxSoFar = nums[0];   // Initialize with the first element
    int maxEndingHere = nums[0];  // Initialize with the first element

    for (int i = 1; i < nums.length; i++) {
        // Decide whether to add the current element to the existing subarray
        // or start a new subarray with the current element
        maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);

        // Update the maximum sum found so far
        maxSoFar = Math.max(maxSoFar, maxEndingHere);
    }

    return maxSoFar;
}
```

#### K-Concatenation Sum - Not needed for Interviews

Given an array `arr` and an integer `k`, find the maximum possible sum of a subarray in the array formed by concatenating `arr` `k` times.

For example, if `arr = [1, 2]` and `k = 3` then the modified array will be `[1, 2, 1, 2, 1, 2]`.

Return the maximum sub-array sum in the modified array. Note that the length of the sub-array can be `0` and its sum in that case is `0`.

##### Approach:

The solution can be broken down into a few cases based on the value of `k`:

1. Case 1: `k == 1`:

   - If `k == 1`, the problem reduces to finding the maximum subarray sum using Kadane's Algorithm.
2. Case 2: `k == 2`:

   - If `k == 2`, the maximum sum subarray could either be within one instance of `arr` or span across the boundary between the first and the second instance of `arr`.
   - This can be handled by checking the maximum subarray sum of `arr + arr` (concatenation of `arr` twice) using Kadane's Algorithm.
3. Case 3: `k > 2`:

   - For `k > 2`, the maximum subarray sum can be derived from:

     - The maximum subarray sum within a single instance of `arr`.
     - The sum of the entire array multiplied by `(k - 2)` plus the maximum sum of the prefix and suffix across two instances of `arr`.
     - Here, the prefix is the maximum sum starting from the first element to any point in the first instance, and the suffix is the maximum sum from any point to the last element in the second instance.
   - If the sum of `arr` is positive, it's beneficial to include more copies of the entire array; otherwise, it's not.

```java
public static int maxSubarraySum(int[] arr) {
    int maxEndingHere = 0;
    int maxSoFar = 0;

    for (int num : arr) {
        maxEndingHere = Math.max(num, maxEndingHere + num);
        maxSoFar = Math.max(maxSoFar, maxEndingHere);
    }

    return maxSoFar;
}

public static int kConcatenationMaxSum(int[] arr, int k) {
    int n = arr.length;

    // Case 1: Max sum in a single instance of arr
    int maxSingleSum = maxSubarraySum(arr);

    if (k == 1) {
        return maxSingleSum;
    }

    // Case 2: Max sum in two concatenated arrays
    int[] doubleArr = new int[2 * n];
    for (int i = 0; i < n; i++) {
        doubleArr[i] = arr[i];
        doubleArr[i + n] = arr[i];
    }
    int maxDoubleSum = maxSubarraySum(doubleArr);

    // Calculate total sum of the array
    int arrSum = 0;
    for (int num : arr) {
        arrSum += num;
    }

    if (k == 2) {
        return maxDoubleSum;
    }

    // Case 3: Max sum for k > 2
    int maxPrefixSum = 0, maxSuffixSum = 0;
    int prefixSum = 0, suffixSum = 0;

    // Calculate max prefix sum
    for (int i = 0; i < n; i++) {
        prefixSum += arr[i];
        maxPrefixSum = Math.max(maxPrefixSum, prefixSum);
    }

    // Calculate max suffix sum
    for (int i = n - 1; i >= 0; i--) {
        suffixSum += arr[i];
        maxSuffixSum = Math.max(maxSuffixSum, suffixSum);
    }

    if (arrSum > 0) {
        return Math.max(maxDoubleSum, maxPrefixSum + maxSuffixSum + (k - 2) * arrSum);
    } else {
        return Math.max(maxDoubleSum, maxPrefixSum + maxSuffixSum);
    }
}
```

