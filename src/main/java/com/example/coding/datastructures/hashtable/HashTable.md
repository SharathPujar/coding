# Hash Table

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/4980905

### **1\. Frequency Counting**

Use a map to count occurrences of elements.

Idea:

```java
element → frequency
```

Typical structure:

```java
Map<Integer, Integer> freq = new HashMap<>();

for (int num : nums) {
    freq.put(num, freq.getOrDefault(num, 0) + 1);
}
```

Common problems:

- **Top K Frequent Elements**
- **Majority Element**
- **Valid Anagram**
- **First Unique Character in a String**

Key insight:

```java
count things first → answer later
```

### **2\. Two-Sum / Complement Lookup**

Store previously seen values so you can find complements.

Pattern:

```java
target - current
```

Example:

```java
Map<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i];

    if (map.containsKey(complement)) {
        return new int[]{map.get(complement), i};
    }

    map.put(nums[i], i);
}
```

Classic problem:

- **Two Sum**

Other variations:

- **Subarray Sum Equals K**
- **4Sum II**

Key insight:

```
store past values → check current
```

### **3\. Prefix Sum + HashMap**

Track cumulative sums to detect ranges quickly.

Example idea:

```java
prefixSum[i] - prefixSum[j] = target
```

Implementation:

```java
Map<Integer, Integer> map = new HashMap<>();
map.put(0, 1);

int sum = 0;

for (int num : nums) {
    sum += num;

    if (map.containsKey(sum - k)) {
        count += map.get(sum - k);
    }

    map.put(sum, map.getOrDefault(sum, 0) + 1);
}
```

Classic problem:

- **Subarray Sum Equals K**

### **4\. Grouping Pattern**

Group items by a key.

Example:

```
sorted word → list of anagrams
```

Code pattern:

```java
Map<String, List<String>> map = new HashMap<>();

for (String word : strs) {
    char[] arr = word.toCharArray();
    Arrays.sort(arr);
    String key = new String(arr);

    map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
}
```

Classic problem:

- **Group Anagrams**

### **5\. Existence Check (HashSet)**

Use a set for **O(1) lookups**.

Pattern:

```java
Set<Integer> set = new HashSet<>();

for (int num : nums) {
    if (set.contains(num)) {
        return true;
    }
    set.add(num);
}
```

Classic problems:

- **Contains Duplicate**
- **Longest Consecutive Sequence**

Key idea:

```
store visited elements
```

### **6\. Index Mapping**

Store value → index mapping.

Useful when order matters.

Example:

```java
Map<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < nums.length; i++) {
    map.put(nums[i], i);
}
```

Problems:

- **Two Sum**
- **Intersection of Two Arrays**

### **7\. Sliding Window + HashMap**

Track elements inside a moving window.

Pattern:

```
expand window
update map
shrink window if constraint violated
```

Example:

```
Map<Character, Integer> map = new HashMap<>();
```

Classic problems:

- **Longest Substring Without Repeating Characters**
- **Minimum Window Substring**

### **8\. Map + Heap Pattern**

Use map for counting + heap for ranking.

Example:

```
frequency map → min heap
```

Classic problem:

- **Top K Frequent Elements**

### **9\. HashMap as Cache**

Memoize computed results.

Example:

```
Map<Integer, Integer> memo = new HashMap<>();
```

Used in:

- dynamic programming
- recursion caching

## **Quick Pattern Cheat Sheet**

| **Pattern** | **Use Case** |
| --- | --- |
| Frequency map | counting elements |
| Complement lookup | pair problems |
| Prefix sum map | subarray problems |
| Grouping | categorize items |
| HashSet | existence check |
| Sliding window + map | substring/window problems |

