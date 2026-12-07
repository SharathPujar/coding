# Digits/Counting

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/53805100

## Concept

### Statement

Given a range \[L, R\], return result in the range based on a property related to its digits.

### Approach

A general approach is to generate all numbers and check. However, this can grow quickly as the range gets bigger. So use digit DP -

Instead of generating numbers by looping through L to R, work on indexes to generate numbers.

### Example: Range digit sum

L = 8, R= 13, range digit sum = 8+9+1+0+1+1+1+2+1+3 = 27

Now take a larger example L = 0, R = 999.

#### Optimization using Dynamic Programming

##### Recursion process

Instead of looping though the range, we use recursion with variables current sum and index.

_(image: image-20240702-060642.png - see Confluence page)_

##### How DP can be applied

In the picture below, we can see how we are repeatedly calculating sum for same values at index 2.

_(image: image-20240702-060849.png - see Confluence page)_

#### Concept of tight

Now consider L = 0 and R = 457. If we have 4 on the 0th position, 1st position can 0-5, ow it can be 0-9. So, based on previous index value,

there is a limit on current index value.

To handle this, we add another variable to recursion tight. If it is 1, there is a limit on the value, else no limit.

#### Pseudocode

- Easier to use Top-Down since it is 3D. Most of the code remains the same for other digit dp problems except for sum.

```java
public static long f(int index, boolean tight, int sum, StringBuilder s) {
    // base case : index out of bounds
    if (index == s.length())
        return sum;

    // already calculated
    if (dp[index][tight ? 1 : 0][sum] != -1)
        return dp[index][tight ? 1 : 0][sum];

    long ans = 0;
    // calculate limit for current index
    int limit = tight ? s.charAt(index) - '0' : 9;

    // loop from 0 to limit
    for (int d = 0; d <= limit; d++) {
        boolean newTight = tight && (d == limit);
        ans += f(index + 1, newTight, sum + d, s);
    }
    // memoize state
    dp[index][tight ? 1 : 0][sum] = ans;
    return ans;
}
```

### Examples:

#### Count of Integers

#### 1\. State Variables

- index - index of the number. Ex - “123“
- tight - 1 if there is a limit on current index, 0 otherwise.
- sum - sum of digits at current index

#### 2\. State Parameters

- dp\[index\]\[tight\]\[sum\] - count of integers for given index, tight and sum

#### 3\. Base

- if index is of number’s size and sum is in the range, return 1 else 0

```
if (index == s.length()) {
   return sum >= minSum && sum <= maxSum ? 1 : 0;
}
```

#### 4\. State and Transition

- Calculate limit using tight - `int limit = tight ? s.charAt(index) - '0' : 9;`
- for all digit d in \[0,limit\] - calculate new count recursively

```
boolean newTight = tight && d == limit;
ans = (ans + f(index + 1, newTight, sum + d, minSum, maxSum, s)) % mod;
```

#### 5\. Optimization

- Time complexity: *O*(*N1 + N2*)
- Space complexity: *O*(*N1 + N2*)

#### Number of Digit One

#### 1\. State Variables

- `index`\- index of the number. Ex - “123“
- `tight`\- 1 if there is a limit on current index, 0 otherwise.
- `oneCount` - count of ones at current index

#### 2\. State Parameters

- `dp[index][tight][oneCount]`\- count of ones for given index, tight and `oneCount`

#### 3\. Base

- if index is of number’s size and return `oneCount`

#### 4\. State and Transition

- Calculate limit using tight - `int limit = tight ? s.charAt(index) - '0' : 9;`
- for all digit d in \[0,limit\] - calculate new count recursively

```
boolean newTight = tight && d == limit;
if (d == 1) 
    ans += f(index + 1, newTight, oneCount+1, s);
else
    ans += f(index + 1, newTight, oneCount, s);
```

#### 5\. Optimization

- Time complexity: *O*(*N*)
- Space complexity: *O*(*N*)

### Problems List:

- [Numbers At Most N Given Digit Set](https://leetcode.com/problems/numbers-at-most-n-given-digit-set)
- [Non-negative Integers without Consecutive Ones](https://leetcode.com/problems/non-negative-integers-without-consecutive-ones)
- [Numbers With Repeated Digits](https://leetcode.com/problems/numbers-with-repeated-digits)

