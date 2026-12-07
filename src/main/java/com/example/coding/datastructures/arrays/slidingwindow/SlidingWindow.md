# Sliding Window

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/77791498

## Concept

The **Sliding Window** technique is a powerful and efficient approach used to solve problems that involve arrays or strings, especially when dealing with subarrays or substrings. Instead of recalculation from scratch for overlapping segments, the sliding window approach maintains a window (a subarray or substring) and slides it over the input data structure, updating the result incrementally. This often reduces the time complexity from O(n^2) to O(n).

## Patterns

### Fixed Size Sliding Window

A **Fixed Size Sliding Window** is a technique where the window size remains constant as it slides over the data structure. This means that for every step, you add a new element to the window and remove an old one, ensuring that the window's size stays the same.

##### Template:

1. Initialize**:** Start by defining the size of the window (`k`). Initialize the window by considering the first `k` elements.
2. Slide the Window**:** Slide the window by moving one element to the right:

   - Remove the element that is leaving the window (from the left side).
   - Add the element that is entering the window (from the right side).
3. Repeat**:** Continue this process until you've processed the entire array.

##### Examples

#### Maximum Sum of a Subarray of Size k

Given an array of integers, find the maximum sum of any contiguous subarray of size `k`.

```java
public static int maxSumSubarrayOfSizeK(int[] nums, int k) {
  if (nums.length < k) {
      return -1;
  }

  // Calculate the sum of the first window of size k
  int maxSum = 0;
  for (int i = 0; i < k; i++) {
      maxSum += nums[i];
  }

  // Current sum of the window
  int windowSum = maxSum;

  // Slide the window over the array
  for (int i = k; i < nums.length; i++) {
      // Subtract the element that is leaving the window and add the new element
      windowSum += nums[i] - nums[i - k];

      // Update the maxSum if the current window sum is greater
      maxSum = Math.max(maxSum, windowSum);
  }

  return maxSum;
}
```

#### Find All Anagrams in a String

- **Problem:** Given a string `s` and a non-empty string `p`, find all start indices of `p`'s anagrams in `s`.

```
Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".

Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".
```

- **Approach:**

  1. **Sliding Window Technique**:

     - Use a sliding window of size equal to the length of `p`.
     - As you slide the window over `s`, keep track of the frequency of characters in the current window.
     - Compare the frequency of characters in the current window with the frequency of characters in `p`. If they match, the current window is an anagram of `p`, and you add the starting index of this window to the result list.
  2. **Frequency Count**:

     - Maintain two frequency arrays or hash maps, one for the string `p` and another for the current window in `s`.
     - Update the frequency of characters as you slide the window over `s`.

```java
public static List<Integer> findAnagrams(String s, String p) {
    List<Integer> result = new ArrayList<>();
    if (s == null || p == null || s.length() < p.length()) {
        return result;
    }

    // Frequency arrays for p and the current window in s
    int[] pFreq = new int[26];
    int[] windowFreq = new int[26];

    // Populate the frequency array for p
    for (char c : p.toCharArray()) {
        pFreq[c - 'a']++;
    }

    int pLen = p.length();

    // Iterate over the string s
    for (int i = 0; i < s.length(); i++) {
        // Add the current character to the window frequency
        windowFreq[s.charAt(i) - 'a']++;

        // If the window size exceeds pLen, remove the leftmost character
        if (i >= pLen) {
            windowFreq[s.charAt(i - pLen) - 'a']--;
        }

        // Compare the window frequency with p's frequency
        if (Arrays.equals(windowFreq, pFreq)) {
            result.add(i - pLen + 1); // Add the start index of the anagram
        }
    }

    return result;
}
```

#### Maximum Number of Vowels in a Substring of Given Length

- **Problem:** Given a string, find the maximum number of vowels in any substring of length `k`.
- **Approach:**

  1. **Sliding Window Technique**:

     - Use a sliding window of size `k` to traverse the string.
     - As you move the window, keep track of the number of vowels in the current window.
     - Adjust the count of vowels by subtracting the vowel count of the character that is leaving the window and adding the vowel count of the character that is entering the window.
     - Track the maximum number of vowels found in any window during the process.
  2. **Vowel Check**:

     - Create a helper function or use a set to determine if a character is a vowel (i.e., one of 'a', 'e', 'i', 'o', 'u').

```java
 public static int maxVowels(String s, int k) {
    Set<Character> vowels = new HashSet<>();
    vowels.add('a');
    vowels.add('e');
    vowels.add('i');
    vowels.add('o');
    vowels.add('u');

    int maxVowels = 0;
    int currentVowels = 0;

    // Calculate the number of vowels in the first window of size k
    for (int i = 0; i < k; i++) {
        if (vowels.contains(s.charAt(i))) {
            currentVowels++;
        }
    }

    maxVowels = currentVowels;

    // Slide the window across the string
    for (int i = k; i < s.length(); i++) {
        // Subtract the vowel count of the character that is leaving the window
        if (vowels.contains(s.charAt(i - k))) {
            currentVowels--;
        }
        // Add the vowel count of the character that is entering the window
        if (vowels.contains(s.charAt(i))) {
            currentVowels++;
        }

        // Update the maximum vowel count found so far
        maxVowels = Math.max(maxVowels, currentVowels);
    }

    return maxVowels;
}
```

### Variable Size Sliding Window

A **Variable Size Sliding Window** is a more flexible technique where the size of the window can change dynamically as it slides over the data structure. This is particularly useful for problems where you need to find a window that meets certain conditions (e.g., a minimum sum, a target sum, etc.).

##### Template:

1. Initialize**:** Start with two pointers (usually `start` and `end`) both set to the beginning of the data structure.
2. Expand**:** Gradually expand the window by moving the `end` pointer to the right until the window satisfies a certain condition.
3. Shrink**:** Once the condition is met, try to shrink the window from the left side by moving the `start` pointer to the right to see if a smaller window can still satisfy the condition.
4. Continue**:** Repeat the process until you've processed the entire array or string.

##### Examples:

#### Longest Substring with At Most k Distinct Characters

- Approach:

  1. **Sliding Window Technique**:

     - Use two pointers (`left` and `right`) to represent the window in the string.
     - As you expand the window by moving the `right` pointer, add characters to the hash map and count their frequencies.
     - If the number of distinct characters exceeds `k`, move the `left` pointer to shrink the window until the number of distinct characters is reduced to `k`.
     - Keep track of the maximum window size that satisfies the condition.
  2. **Hash Map**:

     - Use a hashmap to store characters and their frequencies within the current window. The keys in the hash map represent the distinct characters, and the values represent their counts.

```java
public static int lengthOfLongestSubstringKDistinct(String s, int k) {
    if (s == null || s.length() == 0 || k == 0) {
        return 0;
    }

    // HashMap to store the frequency of characters in the current window
    HashMap<Character, Integer> charFrequencyMap = new HashMap<>();
    int maxLength = 0;
    int left = 0;

    // Expand the window with the right pointer
    for (int right = 0; right < s.length(); right++) {
        char currentChar = s.charAt(right);
        charFrequencyMap.put(currentChar, charFrequencyMap.getOrDefault(currentChar, 0) + 1);

        // If the window has more than k distinct characters, shrink it from the left
        while (charFrequencyMap.size() > k) {
            char leftChar = s.charAt(left);
            charFrequencyMap.put(leftChar, charFrequencyMap.get(leftChar) - 1);
            if (charFrequencyMap.get(leftChar) == 0) {
                charFrequencyMap.remove(leftChar);
            }
            left++;
        }

        // Update maxLength
        maxLength = Math.max(maxLength, right - left + 1);
    }

    return maxLength;
}
```

#### Smallest Subarray with Sum Greater Than or Equal to S

- **Problem:** Given an array of positive integers, find the smallest subarray with a sum greater than or equal to `S`.
- **Approach:**

  1. **Sliding Window Technique**:

     - Use two pointers, `start` and `end`, to represent the current subarray.
     - Move the `end` pointer to expand the window and add `nums[end]` to `currentSum`.
     - Whenever `currentSum` is greater than or equal to `S`, try to shrink the window from the left by moving the `start` pointer to the right, and update the minimum length.
     - Continue this process until the `end` pointer has traversed the entire array.

```java
public static int minSubArrayLen(int s, int[] nums) {
    int n = nums.length;
    int minLength = Integer.MAX_VALUE;
    int currentSum = 0;
    int start = 0;

    for (int end = 0; end < n; end++) {
        currentSum += nums[end];  // Add the current element to the sum

        // Shrink the window as small as possible while the sum is still >= s
        while (currentSum >= s) {
            minLength = Math.min(minLength, end - start + 1);
            currentSum -= nums[start];  // Remove the element at the start
            start++;  // Move the start pointer to the right
        }
    }

    return (minLength == Integer.MAX_VALUE) ? 0 : minLength;
}
```

#### Finding the Longest Substring Without Repeating Characters

- **Problem:** Find the length of the longest substring without repeating characters.
- **Approach:**
- **Sliding Window Technique**:

  - Use two pointers (`left` and `right`) to represent the current window of the substring.
  - As you expand the window by moving the `right` pointer, you check if the character at `right` is already in the current window.
  - If it is, move the `left` pointer to the right of the last occurrence of this character to remove the repeating character from the window.
  - Track the length of the window after each adjustment and keep track of the maximum length found.
- **Hash Map (or Array)**:

  - Use a hashmap to store the characters in the current window and their most recent positions (indices).
  - If a character is encountered that is already in the current window, update the `left` pointer to the next position after the previous occurrence of that character.

```java
public static int lengthOfLongestSubstring(String s) {
    if (s == null || s.length() == 0) {
        return 0;
    }

    // HashMap to store the last index of each character
    HashMap<Character, Integer> charIndexMap = new HashMap<>();
    int maxLength = 0;
    int left = 0;

    // Iterate through the string
    for (int right = 0; right < s.length(); right++) {
        char currentChar = s.charAt(right);

        // If the character is already in the window, move the left pointer
        if (charIndexMap.containsKey(currentChar)) {
            left = Math.max(charIndexMap.get(currentChar) + 1, left);
        }

        // Update the last seen index of the current character
        charIndexMap.put(currentChar, right);

        // Calculate the current window length and update maxLength
        maxLength = Math.max(maxLength, right - left + 1);
    }

    return maxLength;
}
```

## Summary of Sliding Window Usage

- Efficiency: Sliding window reduces the time complexity of problems involving contiguous subarrays or substrings, often turning a potential O(n^2) solution into O(n).
- Two Variants: Sliding window can be either fixed-size (where the window size remains constant) or dynamic (where the window size can expand and contract based on certain conditions).
- Common Applications: Sliding window is widely used in problems involving subarrays or substrings, including maximum/minimum subarray problems

