# Two Pointers

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/77594844

## Concept

The **Two Pointers** technique is a versatile and powerful approach used in solving array or linked list problems. It involves using two pointers (or indices) to traverse the data structure, often with one pointer moving faster or slower than the other, or both pointers moving in opposite or the same directions. This technique helps in optimizing solutions by reducing the need for nested loops, thereby improving time complexity from O(n^2) to O(n) in many cases.

## Patterns

### Running from both ends of an array

#### Reverse an Array or String

1. Problem**:** Reverse the elements of an array or string in place.
2. Approach**:** Use two pointers, one at the start and one at the end, and swap elements until the pointers meet in the middle.

```java
public static void reverseArray(int[] arr) {
  int left = 0;
  int right = arr.length - 1;

  // Swap the elements from both ends towards the center
  while (left < right) {
      // Swap arr[left] and arr[right]
      int temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;

      // Move the pointers towards the center
      left++;
      right--;
  }
}
```

#### Pair/Triplet Sum Problems

- Problem**:** Given a sorted array, find if there exists a pair (or triplet) of elements that sum to a given value.
- Approach**:** Initialize one pointer at the start (`left`) and the other at the end (`right`). Adjust the pointers based on the sum of the elements at these pointers:

  - If the sum is too small, move the left pointer to the right.
  - If the sum is too large, move the right pointer to the left.
  - If the sum matches, you've found the pair (or triplet).

```java
public bool twoSumSorted(int[] nums, int target) {
    int left = 0, right = nums.size() - 1;
    while (left < right) {
        int sum = nums[left] + nums[right];
        if (sum == target) {
            return true;  // Pair found
        } else if (sum < target) {
            left++;  // Increase the sum
        } else {
            right--;  // Decrease the sum
        }
    }
    return false;  // No pair found
}
```

#### Checking if a String is a Palindrome

- Problem**:** Determine if a given string is a palindrome.
- Approach**:** Use two pointers, one starting at the beginning and the other at the end of the string. Compare characters at these pointers, moving towards the center. If all corresponding characters match, the string is a palindrome.

```java
public static bool isPalindrome(string str) {
    char[] s = str.toCharArray();
    int left = 0, right = s.size() - 1;
    while (left < right) {
        if (s[left] != s[right]) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
```

### Slow & Fast Pointers

#### Removing Duplicates from a Sorted Array

- Problem**:** Remove duplicates from a sorted array in place and return the new length.
- Approach**:** Use two pointers, one for iterating through the array and another for placing the unique elements. This effectively compresses the array in place.

```java
public static int removeDuplicates(int[] nums) {
    if (nums.empty()) return 0;
    int i = 0;
    for (int j = 1; j < nums.size(); j++) {
        if (nums[j] != nums[i]) {
            i++;
            nums[i] = nums[j];
        }
    }
    return i + 1;
}
```

#### Two Pointers on Linked Lists (Floyd’s Cycle Detection)

1. Problem: Detect a cycle in a linked list.
2. Approach:

   - Initialize two pointers, `slow` and `fast`. Both start at the head of the linked list.
   - Move the `slow` pointer one step at a time (i.e., `slow = slow.next`).
   - Move the `fast` pointer two steps at a time (i.e., `fast = fast.next.next`).
   - If the `fast` pointer catches up to the `slow` pointer (i.e., `slow == fast`), a cycle exists in the list.
   - If the `fast` pointer reaches the end of the list (`fast == null` or `fast.next == null`), there is no cycle.

```java
public boolean hasCycle(ListNode head) {
    if (head == null || head.next == null) {
        return false; // No cycle if the list is empty or has only one node
    }

    ListNode slow = head;
    ListNode fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;        // Move slow pointer by one step
        fast = fast.next.next;   // Move fast pointer by two steps

        if (slow == fast) {
            return true; // Cycle detected
        }
    }

    return false; // No cycle found
}
```

### Two Arrays

#### Merge Two Sorted Arrays

- Problem**:** Merge two sorted arrays into one sorted array.
- Approach**:** Use two pointers to track the current position in each array, and compare the elements. Add the smaller element to the result and move the corresponding pointer.

```java
public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
  int n1 = arr1.length;
  int n2 = arr2.length;
  int[] mergedArray = new int[n1 + n2];

  int i = 0, j = 0, k = 0;

  // Traverse both arrays
  while (i < n1 && j < n2) {
      if (arr1[i] <= arr2[j]) {
          mergedArray[k++] = arr1[i++];
      } else {
          mergedArray[k++] = arr2[j++];
      }
  }

  // Store remaining elements of arr1
  while (i < n1) {
      mergedArray[k++] = arr1[i++];
  }

  // Store remaining elements of arr2
  while (j < n2) {
      mergedArray[k++] = arr2[j++];
  }

  return mergedArray;
}
```

#### Meet in the Middle - Subset Sum

##### Problem Statement

The Subset Sum problem asks whether there exists a subset of a given set of integers that sums up to a target value. The "Meet in the Middle" approach is particularly useful when the set is large (say, up to 40 elements), as it reduces the complexity by splitting the problem into two smaller subproblems.

##### Approach

1. Divide the Array: Split the array into two halves.
2. Generate All Subset Sums: For each half, generate all possible subset sums.
3. Check for Target Sum: Use binary search or a hash set to efficiently check if the target sum can be formed by combining sums from both halves.

```java
  public static boolean canPartition(int[] nums, int target) {
      int n = nums.length;
      int mid = n / 2;

      // Split the array into two halves
      int[] left = Arrays.copyOfRange(nums, 0, mid);
      int[] right = Arrays.copyOfRange(nums, mid, n);

      // Generate all subset sums for both halves
      List<Integer> sumLeft = generateSubsetSums(left);
      List<Integer> sumRight = generateSubsetSums(right);

      // Sort the sums of the right half to use binary search
      Collections.sort(sumRight);

      // Check if any combination of sums from the two halves adds up to the target
      for (int sumL : sumLeft) {
          int complement = target - sumL;
          if (binarySearch(sumRight, complement)) {
              return true; // Found a subset sum that matches the target
          }
      }

      return false; // No subset sum matches the target
  }

  // Helper function to generate all subset sums
  private static List<Integer> generateSubsetSums(int[] arr) {
      int n = arr.length;
      List<Integer> sums = new ArrayList<>();
      int numSubsets = 1 << n; // 2^n possible subsets

      for (int i = 0; i < numSubsets; i++) {
          int subsetSum = 0;
          for (int j = 0; j < n; j++) {
              if ((i & (1 << j)) != 0) {
                  subsetSum += arr[j];
              }
          }
          sums.add(subsetSum);
      }

      return sums;
  }

  // Binary search to check if the list contains the target sum
  private static boolean binarySearch(List<Integer> sortedList, int target) {
      int left = 0, right = sortedList.size() - 1;
      while (left <= right) {
          int mid = left + (right - left) / 2;
          if (sortedList.get(mid) == target) {
              return true;
          } else if (sortedList.get(mid) < target) {
              left = mid + 1;
          } else {
              right = mid - 1;
          }
      }
      return false;
  }
```

### Split & Merge of an array/Divide and Conquer

#### Partitioning an Array (Dutch National Flag Problem)

- Problem**:** Given an array with three types of elements, partition the array so that all elements of the same type are grouped together (e.g., sorting an array of 0s, 1s, and 2s).
- Approach**:** The solution involves maintaining three pointers:

  1. low: Tracks the position where the next `0` should be placed.
  2. mid: Tracks the current element being examined.
  3. high: Tracks the position where the next `2` should be placed.

  The algorithm works as follows:

  - If `nums[mid]` is 0: Swap `nums[mid]` with `nums[low]`, then increment both `low` and `mid`.
  - If `nums[mid]` is 1: Just move the `mid` pointer forward.
  - If `nums[mid]` is 2: Swap `nums[mid]` with `nums[high]`, and decrement `high` (don't increment `mid` because the swapped element from `high` needs to be examined).

```java
public static void sortColors(int[] nums) {
    int low = 0;
    int mid = 0;
    int high = nums.length - 1;

    while (mid <= high) {
        if (nums[mid] == 0) {
            // Swap nums[mid] and nums[low], increment low and mid
            int temp = nums[low];
            nums[low] = nums[mid];
            nums[mid] = temp;
            low++;
            mid++;
        } else if (nums[mid] == 1) {
            // Just move the mid pointer
            mid++;
        } else if (nums[mid] == 2) {
            // Swap nums[mid] and nums[high], decrement high
            int temp = nums[mid];
            nums[mid] = nums[high];
            nums[high] = temp;
            high--;
        }
    }
}
```

### Summary

- Reducing Time Complexity: The two pointers technique often reduces the need for nested loops, allowing many problems to be solved in linear time.
- Handling Arrays and Strings: Commonly used in problems involving arrays, strings, and linked lists, especially where you need to process or compare elements in pairs or subarrays.
- Optimizing Sliding Windows: It can also be applied in sliding window problems to dynamically adjust the window size based on certain conditions.
- Cycle Detection**:** Useful in cycle detection problems, particularly in linked lists.

The two pointers technique is highly versatile and can be adapted to a wide range of problems, making it an essential tool in algorithm design and competitive programming.

