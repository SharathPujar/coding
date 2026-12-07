# Priority Queue

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/45187108

## Concept

- A **priority queue** is a specialized data structure that operates similarly to a regular queue, but with an added concept of "priority." In a priority queue, each element has an associated priority, and the order in which elements are removed from the queue is determined by their priority rather than their insertion order.
- Insertion and Removal takes O(log n) time and retrieval takes O(1) time.
- It’s quite common to provide comparators to Priority Queue.

```java
 PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
      // int[] {row, col, val}
      if (a[1] == b[1]) { // col
          if (a[0] == b[0]) { // row
              return Integer.compare(a[2], b[2]); // values
          }
          return Integer.compare(a[0], b[0]);
      }
      return Integer.compare(a[1], b[1]);
  });
```

## Patterns

### Top K

#### Kth Largest Element in a Stream

##### Approach:

```java
  public int findKthLargest(int[] nums, int k) {
      PriorityQueue<Integer> q = new PriorityQueue();
      for (int num: nums) {
          q.offer(num);
          if (q.size() > k) {
              q.remove();
          }
      }
      return q.peek();
  }
```

#### Rearrange string k distance apart

```
Input: s = "aabbcc", k = 3
Output: "abcabc"
Explanation: The same letters are at least a distance of 3 from each other.

Input: s = "aaabc", k = 3
Output: ""
Explanation: It is not possible to rearrange the string.

Input: s = "aaadbbcc", k = 2
Output: "abacabcd"
Explanation: The same letters are at least a distance of 2 from each other.
```

##### Approach

To solve this problem, we can use a **greedy approach** combined with a **priority queue** (max-heap) and a **queue** to maintain the position where characters can be reinserted:

1. Character Frequency Counting: First, we count the frequency of each character using a hash map.
2. Max-Heap Construction: Use a max-heap (priority queue) to store characters based on their frequencies. The character with the highest frequency should be placed first to ensure that they are properly spaced.
3. Queue for Re-insertion: Use a queue to manage characters that have been placed and need to wait for `k` positions before they can be placed again.
4. Rebuilding the String:

   - Pop the character with the highest frequency from the max-heap and add it to the result.
   - Decrease its frequency and push it into the queue with the current index.
   - Once the queue's front element has waited `k` positions, it can be reinserted into the max-heap if it still has remaining occurrences.
5. Check Feasibility: If at any point you can't insert characters such that the distance rule is maintained, return an empty string.

```java
public String rearrangeString(String s, int k) {
    if (k == 0) return s;  // If k is 0, the original string is already valid
    
    // Step 1: Frequency map
    Map<Character, Integer> frequencyMap = new HashMap<>();
    for (char ch : s.toCharArray()) {
        frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
    }

    // Step 2: Max-Heap to sort by frequency
    PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> frequencyMap.get(b) - frequencyMap.get(a));
    maxHeap.addAll(frequencyMap.keySet());

    // Step 3: Queue to manage k-distance
    Queue<Character> waitQueue = new LinkedList<>();
    StringBuilder result = new StringBuilder();

    while (!maxHeap.isEmpty()) {
        char current = maxHeap.poll();
        result.append(current);
        frequencyMap.put(current, frequencyMap.get(current) - 1);
        
        // Add the current character to the waitQueue
        waitQueue.offer(current);
        
        if (waitQueue.size() >= k) {
            // Re-insert the character if it still has remaining occurrences
            char front = waitQueue.poll();
            if (frequencyMap.get(front) > 0) {
                maxHeap.offer(front);
            }
        }
    }

    // If the result length matches the original string's length, it's valid
    return result.length() == s.length() ? result.toString() : "";
}
```

#### Kth smallest sum of a Matrix with sorted rows

##### Example

Let's take an example to illustrate the problem:

`Matrix: [ [1, 3, 11], [2, 4, 6], [5, 6, 8] ] k = 5`

Possible sums:

- First row = 1, Second row = 2, Third row = 5 -> Sum = 1 + 2 + 5 = 8
- First row = 1, Second row = 2, Third row = 6 -> Sum = 1 + 2 + 6 = 9
- First row = 1, Second row = 4, Third row = 5 -> Sum = 1 + 4 + 5 = 10
- First row = 1, Second row = 4, Third row = 6 -> Sum = 1 + 4 + 6 = 11
- First row = 3, Second row = 2, Third row = 5 -> Sum = 3 + 2 + 5 = 10 ... and so on.

In this example, the 5th smallest sum is `10`.

##### Approach

This problem can be efficiently solved using a **min-heap (priority queue)** combined with a **breadth-first search (BFS)** or **k-way merge** technique. The idea is to start with the smallest possible sum (using the first element of each row) and then explore the next possible sums by replacing elements in the current sum with the next element from the corresponding row.

##### Steps:

1. Min-Heap Initialization: Initialize a min-heap with the smallest possible sum formed by picking the first element from each row.
2. Exploring Sums:

   - Extract the smallest sum from the heap.
   - Generate new sums by replacing one element of the sum with the next element from the same row.
   - Push these new sums into the heap.
3. Avoid Duplicates: Use a set to avoid pushing duplicate sums into the heap.
4. Repeat until k-th sum: Continue the process until the k-th smallest sum is extracted from the heap.

```java
public int kthSmallest(int[][] mat, int k) {
    int m = mat.length;
    int n = mat[0].length;

    // Min-Heap to store the sums and indices in matrix
    PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
    
    // Initial sum (sum of the first elements of each row)
    int initialSum = 0;
    for (int i = 0; i < m; i++) {
        initialSum += mat[i][0];
    }
    
    // The heap contains: [sum, row1_index, row2_index, ..., rowm_index]
    minHeap.offer(new int[]{initialSum, new int[m]});
    
    // To avoid pushing duplicate sums into the heap
    Set<String> visited = new HashSet<>();
    visited.add(Arrays.toString(new int[m]));
    
    while (k > 0) {
        int[] curr = minHeap.poll();
        int currSum = curr[0];
        int[] indices = Arrays.copyOfRange(curr, 1, curr.length);
        
        // Return the k-th smallest sum
        if (--k == 0) {
            return currSum;
        }

        // Generate new sums by replacing one element in the sum with the next element in its row
        for (int i = 0; i < m; i++) {
            if (indices[i] + 1 < n) {
                int[] newIndices = Arrays.copyOf(indices, m);
                newIndices[i]++;
                int newSum = currSum - mat[i][indices[i]] + mat[i][newIndices[i]];
                
                String key = Arrays.toString(newIndices);
                if (!visited.contains(key)) {
                    visited.add(key);
                    minHeap.offer(concat(new int[]{newSum}, newIndices));
                }
            }
        }
    }
    
    return -1; // Should never reach here
}

// Helper function to concatenate two arrays
private int[] concat(int[] a, int[] b) {
    int[] result = Arrays.copyOf(a, a.length + b.length);
    System.arraycopy(b, 0, result, a.length, b.length);
    return result;
}
```

### Merge K sorted

#### Merge k sorted lists

##### Example

```
Input: lists = [
    1->4->5,
    1->3->4,
    2->6
]
Output: 1->1->2->3->4->4->5->6
```

##### Approach

The most efficient way to solve this problem is to use a **min-heap (priority queue)**. The min-heap helps in efficiently getting the smallest element among the current heads of the `k` lists, which we then append to the final merged list.

Here’s a step-by-step breakdown:

1. Initialize a Min-Heap: Store the first node of each linked list in a min-heap. The heap is organized based on the node values, so the smallest element is always on top.
2. Merge Process:

   - Extract the smallest element from the heap and add it to the merged list.
   - If the extracted node has a next node, push that next node into the heap.
3. Continue Until All Nodes are Processed: Repeat the above process until the heap is empty.

```java
public ListNode mergeKLists(ListNode[] lists) {
    if (lists == null || lists.length == 0) {
        return null;
    }
    
    // Min-heap (priority queue) to store the nodes
    PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
    
    // Add the first node of each list to the heap
    for (ListNode node : lists) {
        if (node != null) {
            minHeap.offer(node);
        }
    }
    
    // Dummy head for the merged list
    ListNode dummyHead = new ListNode(0);
    ListNode current = dummyHead;
    
    // Extract the smallest node and add it to the merged list
    while (!minHeap.isEmpty()) {
        ListNode smallestNode = minHeap.poll();
        current.next = smallestNode;
        current = current.next;
        
        // If there is a next node, push it into the heap
        if (smallestNode.next != null) {
            minHeap.offer(smallestNode.next);
        }
    }
    
    return dummyHead.next;  // Return the merged list, skipping the dummy head
}
```

#### Find k pairs with smallest sums

##### Example

```
Input:
nums1 = [1, 7, 11]
nums2 = [2, 4, 6]
k = 3

Output:
[[1, 2], [1, 4], [1, 6]]

Explanation:
The first 3 pairs with the smallest sums are:
(1, 2) -> sum = 1 + 2 = 3
(1, 4) -> sum = 1 + 4 = 5
(1, 6) -> sum = 1 + 6 = 7
```

##### Approach

To solve this problem efficiently, you can use a **min-heap** to keep track of the next smallest pair to consider. Here's how the algorithm works:

1. Min-Heap Initialization: Start by inserting the first possible pairs `(nums1[i], nums2[0])` for each `i` (only up to `min(k, len(nums1))` to avoid unnecessary work) into the min-heap.
2. Extract and Expand:

   - Extract the smallest pair `(u, v)` from the heap.
   - Record this pair as part of the result.
   - If possible, push the next pair `(u, nums2[j+1])` into the heap, where `j` is the current index of `nums2` corresponding to `v`.
3. Repeat until you've found `k` pairs or there are no more pairs to consider.

```java
public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
    List<int[]> result = new ArrayList<>();
    if (nums1 == null || nums1.length == 0 || nums2 == null || nums2.length == 0 || k == 0) {
        return result;
    }

    // Min-Heap: each entry is [sum, index in nums1, index in nums2]
    PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

    // Initialize the heap with the first element in nums2 paired with every element in nums1
    for (int i = 0; i < Math.min(nums1.length, k); i++) {
        minHeap.offer(new int[]{nums1[i] + nums2[0], i, 0});
    }

    // Extract the smallest pairs from the heap
    while (k > 0 && !minHeap.isEmpty()) {
        int[] current = minHeap.poll();
        int i = current[1]; // index in nums1
        int j = current[2]; // index in nums2
        
        result.add(new int[]{nums1[i], nums2[j]});

        // Move to the next element in nums2, for the same element in nums1
        if (j + 1 < nums2.length) {
            minHeap.offer(new int[]{nums1[i] + nums2[j + 1], i, j + 1});
        }
        k--;
    }

    return result;
}
```

### Two Heaps

#### Sliding Window Median

##### Example

```
Input: nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
Output: [1, -1, -1, 3, 5, 6]

Explanation:
Window position                  Median
---------------                  -----
[1, 3, -1] -3  5  3  6  7         1
 1 [3, -1, -3] 5  3  6  7        -1
 1  3 [-1, -3, 5] 3  6  7        -1
 1  3 -1 [-3, 5, 3] 6  7          3
 1  3 -1 -3 [5, 3, 6] 7           5
 1  3 -1 -3  5 [3, 6, 7]          6
```

##### Approach

The main challenge is efficiently finding the median as the window slides, which involves inserting new elements and removing old elements from the window. A brute-force approach would involve sorting the window every time it moves, which is too slow (O(k log k) per window). A better approach involves using two heaps:

- Max-heap (left half): Stores the smaller half of the numbers.
- Min-heap (right half): Stores the larger half of the numbers.

##### Steps:

1. Balance Heaps:

   - Insert new elements into the correct heap.
   - Rebalance the heaps so that either they have the same number of elements, or the max-heap has one more element than the min-heap.
2. Calculate Median:

   - If the heaps are balanced, the median is the average of the roots of the two heaps.
   - If the max-heap has one more element, the median is its root.
3. Remove Old Element:

   - Remove the element that is sliding out of the window from the appropriate heap and rebalance if necessary.

```java
private PriorityQueue<Integer> maxHeap; // Left half
private PriorityQueue<Integer> minHeap; // Right half

public SlidingWindowMedian() {
    maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // Max-heap
    minHeap = new PriorityQueue<>(); // Min-heap
}

public double[] medianSlidingWindow(int[] nums, int k) {
    int n = nums.length;
    double[] medians = new double[n - k + 1];
    
    for (int i = 0; i < n; i++) {
        // Add the new element into the correct heap
        add(nums[i]);

        // Remove the element that is out of the window
        if (i >= k) {
            remove(nums[i - k]);
        }

        // Find the median when we have processed at least `k` elements
        if (i >= k - 1) {
            medians[i - k + 1] = findMedian();
        }
    }
    
    return medians;
}

private void add(int num) {
    if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
        maxHeap.offer(num);
    } else {
        minHeap.offer(num);
    }
    balanceHeaps();
}

private void remove(int num) {
    if (num <= maxHeap.peek()) {
        maxHeap.remove(num);
    } else {
        minHeap.remove(num);
    }
    balanceHeaps();
}

private void balanceHeaps() {
    if (maxHeap.size() > minHeap.size() + 1) {
        minHeap.offer(maxHeap.poll());
    } else if (minHeap.size() > maxHeap.size()) {
        maxHeap.offer(minHeap.poll());
    }
}

private double findMedian() {
    if (maxHeap.size() > minHeap.size()) {
        return (double) maxHeap.peek();
    } else {
        return ((double) maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}
```

#### IPO

##### Problem Statement

You are given `k` projects. For each project `i`, you know the profit `Profits[i]` you will earn upon completing the project and the capital `Capital[i]` required to start the project. Initially, you have `W` capital. The task is to maximize your total capital by selecting at most `k` projects.

##### Example

```
Input:
k = 2
W = 0
Profits = [1, 2, 3]
Capital = [0, 1, 1]

Output:
4

Explanation:
- Start with capital = 0.
- Choose project 0 (profit 1, requires 0 capital), capital becomes 1.
- Choose project 2 (profit 3, requires 1 capital), capital becomes 4.
```

##### Approach

The problem can be efficiently solved using two heaps (priority queues):

1. Min-Heap: To maintain a list of projects sorted by the capital required. This helps in quickly determining which projects can be undertaken given the current capital.
2. Max-Heap: To maintain a list of available projects that can be completed given the current capital, sorted by profit. This allows you to always pick the most profitable available project.

##### Steps:

1. Sort Projects by Capital: Start by sorting the projects by the capital required using a min-heap.
2. Use Max-Heap to Select Most Profitable Projects:

   - For each iteration, move all projects that can be started (i.e., those with `Capital[i] <= current capital W`) from the min-heap to the max-heap.
   - If the max-heap is not empty, select the most profitable project and add its profit to the current capital.
   - Repeat the process until you've selected `k` projects or no more projects can be completed.

```java
public int findMaximizedCapital(int k, int W, int[] Profits, int[] Capital) {
    int n = Profits.length;

    // Min-Heap to sort projects by their capital requirements
    PriorityQueue<int[]> minCapitalHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

    // Max-Heap to store available projects based on profit
    PriorityQueue<Integer> maxProfitHeap = new PriorityQueue<>((a, b) -> b - a);

    // Initialize min-heap with capital and profit
    for (int i = 0; i < n; i++) {
        minCapitalHeap.offer(new int[]{Capital[i], Profits[i]});
    }

    // Iterate for k projects or until no projects can be done
    for (int i = 0; i < k; i++) {
        // Move all projects that can be started with current capital to the max-heap
        while (!minCapitalHeap.isEmpty() && minCapitalHeap.peek()[0] <= W) {
            maxProfitHeap.offer(minCapitalHeap.poll()[1]);
        }

        // If there are no projects that can be done, break out
        if (maxProfitHeap.isEmpty()) {
            break;
        }

        // Do the most profitable project
        W += maxProfitHeap.poll();
    }

    return W;
}
```

### Minimum Number

#### Meeting Rooms II

##### Problem Statement

Given an array of meeting time intervals `intervals` where `intervals[i] = [start_i, end_i]`, return the minimum number of conference rooms required.

##### Example

```
Input: intervals = [[0, 30], [5, 10], [15, 20]]
Output: 2

Input: intervals = [[7, 10], [2, 4]]
Output: 1
```

##### Approach

The problem can be efficiently solved using a **heap (priority queue)** or by using a **sweep line** technique with sorting. Here’s how you can approach the problem:

1\. Sort the Intervals by Start Time:

- First, sort the intervals by their start time.

2\. Use a Min-Heap to Track End Times:

- Use a min-heap to keep track of the meeting end times.
- For each meeting, check if the room with the earliest end time is available (i.e., if the start time of the current meeting is greater than or equal to the earliest end time in the heap).
- If it is available, remove that end time from the heap and add the current meeting's end time.
- If not, add a new room by pushing the current meeting's end time into the heap.

3\. Heap Size Represents the Number of Rooms:

- The size of the heap at any time will give the number of meeting rooms required at that time.
- The maximum size of the heap during the iteration will give the minimum number of rooms required.

```java
public int minMeetingRooms(int[][] intervals) {
    if (intervals == null || intervals.length == 0) {
        return 0;
    }

    // Step 1: Sort the intervals by start time
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

    // Step 2: Use a min-heap to track the minimum end time of merged intervals
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    // Step 3: Go through each interval and manage the heap
    for (int[] interval : intervals) {
        // If the room due to free up the earliest is free, remove it from the heap
        if (!minHeap.isEmpty() && minHeap.peek() <= interval[0]) {
            minHeap.poll();
        }

        // Add the current meeting's end time to the heap
        minHeap.offer(interval[1]);
    }

    // The size of the heap is the number of rooms required
    return minHeap.size();
}
```

#### Minimum cost to hire K workers

##### Example

```
Input: quality = [10, 20, 5], wage = [70, 50, 30], K = 2
Output: 105.0

Explanation:
- Worker 0: quality = 10, wage = 70
- Worker 1: quality = 20, wage = 50
- Worker 2: quality = 5, wage = 30

To hire 2 workers, we can pick Worker 0 and Worker 2. The ratio we use is based on Worker 0:
- Worker 0 is paid 70.
- Worker 2 must be paid in the same quality-to-wage ratio, so (wage of Worker 2) / 70 = 5 / 10 -> wage of Worker 2 = 35.

Total cost = 70 + 35 = 105.
```

##### Approach

To solve this problem efficiently, you can use a **greedy approach** with a **priority queue (max-heap)**:

1. Understanding Ratios:

   - First, consider the "wage-to-quality" ratio of each worker. This ratio is important because it dictates the relative payment for the workers. If you decide to hire a worker, every other worker in the group must be paid according to this ratio.
2. Greedy Selection:

   - The idea is to sort the workers by their wage-to-quality ratio and then determine the minimum cost by hiring exactly `K` workers with the smallest sum of qualities under the constraint of the smallest wage-to-quality ratio.
3. Using a Max-Heap:

   - As you iterate over the sorted list of workers, maintain a max-heap of size `K` to keep track of the `K` workers with the smallest qualities.
   - For each worker, calculate the cost of hiring them by fixing their wage-to-quality ratio as the baseline for the current group of workers.
4. Minimize the Cost:

   - Calculate the total cost for each group of `K` workers by multiplying the sum of their qualities by the current worker's wage-to-quality ratio.

```java
public double mincostToHireWorkers(int[] quality, int[] wage, int K) {
    int n = quality.length;
    
    // Array to store workers with their wage-to-quality ratio
    double[][] workers = new double[n][2];
    for (int i = 0; i < n; i++) {
        workers[i][0] = (double) wage[i] / quality[i];
        workers[i][1] = quality[i];
    }
    
    // Sort by wage-to-quality ratio
    Arrays.sort(workers, (a, b) -> Double.compare(a[0], b[0]));
    
    // Max-Heap to keep the smallest K qualities
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
    int sumQuality = 0;
    double minCost = Double.MAX_VALUE;
    
    // Iterate through the sorted list of workers
    for (double[] worker : workers) {
        double ratio = worker[0];
        int q = (int) worker[1];
        
        // Add the current worker's quality to the heap
        maxHeap.offer(q);
        sumQuality += q;
        
        // If we have more than K workers, remove the one with the largest quality
        if (maxHeap.size() > K) {
            sumQuality -= maxHeap.poll();
        }
        
        // If we have exactly K workers, calculate the cost
        if (maxHeap.size() == K) {
            minCost = Math.min(minCost, sumQuality * ratio);
        }
    }
    
    return minCost;
}
```

#### Task Scheduler

##### Problem Statement

Given a list of tasks represented by characters (e.g., `tasks = ['A', 'A', 'A', 'B', 'B', 'B']`) and an integer `n` which represents the minimum interval between two identical tasks, return the least number of intervals required to execute all the tasks.

##### Example

```
Input: tasks = ['A', 'A', 'A', 'B', 'B', 'B'], n = 2
Output: 8

Explanation:
A -> B -> idle -> A -> B -> idle -> A -> B
```

##### Approach

To solve the problem, consider the following steps:

1. Count Frequency of Each Task: First, count how often each task appears in the list. The task that occurs the most will dictate the overall schedule because you'll need to ensure that this task is spaced out appropriately to minimize idle time.
2. Max Heap or Sorting: Use a max-heap (or simply sort the tasks by frequency) to always work on the task with the highest remaining frequency, because placing the most frequent task first will help in reducing idle time.
3. Calculate the Minimum Time:

   - The most frequent task will need to be spaced out with `n` intervals.
   - Consider the "frame" of tasks that will be repeated. The length of each frame is determined by `(max frequency - 1) * (n + 1)`, where `n + 1` accounts for the most frequent task and up to `n` idle spaces or other tasks.
   - The total time is then the maximum between the total number of tasks and the time required by the above frame calculation.

```java
public int leastInterval(char[] tasks, int n) {
    // Step 1: Count the frequency of each task
    int[] freq = new int[26];
    for (char task : tasks) {
        freq[task - 'A']++;
    }
    
    // Step 2: Sort the frequency array (or use a max-heap)
    Arrays.sort(freq);
    
    // Step 3: Find the maximum frequency
    int maxFreq = freq[25]; // because it's sorted, the last element is the max frequency
    
    // Step 4: Calculate the idle time
    int idleTime = (maxFreq - 1) * n;
    
    // Step 5: Reduce idle time by filling it with other tasks
    for (int i = 24; i >= 0 && freq[i] > 0; i--) {
        idleTime -= Math.min(freq[i], maxFreq - 1);
    }
    
    // Step 6: If idleTime is still positive, add it to the task length, otherwise return the task length
    return idleTime > 0 ? idleTime + tasks.length : tasks.length;
}
```

