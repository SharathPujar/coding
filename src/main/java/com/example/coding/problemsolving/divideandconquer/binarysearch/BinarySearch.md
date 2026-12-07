# Binary Search

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/4817270

- Binary search divides the search space into half until we reach the result. As a result the time performance of binary search (`log n`) is considerably better than linear search (`n`).
- It works on sorted arrays or if search space is monotonically increasing or decreasing.

```java
  public static int search(int[] arr, int target) {
      int low = 0;
      int high = arr.length;

      while (low < high) {
          int mid = low + (high - low) / 2;

          // If arr[mid] is greater than or equal to target,
          // the lower bound could be mid or some index to the left of mid.
          if (arr[mid] >= target) { // use arr[mid] > target for upper bound
              high = mid;
          } else {
              // If arr[mid] is less than the target, move to the right side.
              low = mid + 1;
          }
      }

      // 'low' is the index of the first element >= target.
      return low;
  }
```

| **Problem** | **Approach** | **Condition** |
| --- | --- | --- |
| **[First Bad Version](https://leetcode.com/problems/first-bad-version/)**<br>Latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad. | - Search space is monotonically increasing - if a version fails, then all versions after it also fail<br>- **type**: lower bound<br>- **initialize**: `lo` to `0`, `hi` to `n`. | `isBadVersion(mid)` |
| **[Arranging Coins](https://leetcode.com/problems/arranging-coins/)**<br>You have `n` coins that you want to form in a staircase shape. The staircase consists of `n` levels, and the i-th level has i coins. Return the number of full staircase rows that can be formed. | - Sum of k natural numbers = `k * (k + 1) / 2`<br>- We need to find maximum k (in this case row) that is `<=` n.<br>- **type**: upper bound<br>- **initialize**: `lo` to `1`, `hi` to `n + 1` | <pre>function&#32;coinCountInRows(rowCount)&#32;{&#10;&#32;&#32;return&#32;rowCount&#32;*&#32;(rowCount&#32;+&#32;1)&#32;/&#32;2;&#10;}</pre> |
| **[Find Peak Element](https://leetcode.com/problems/find-peak-element/)**<br>A peak element is an element that is strictly greater than its neighbors. | - Find first element that has `A[i] > A[i+1]`<br>- **type**: lower bound<br>- **initialize**: `lo` to `-1`, `hi` to `nums.length - 1` | <pre>function&#32;isGreater(nums,&#32;index)&#32;{&#10;&#32;&#32;if&#32;(index&#32;===&#32;nums.length&#32;-&#32;1)&#32;{&#10;&#32;&#32;&#32;&#32;return&#32;true;&#10;&#32;&#32;}&#10;&#32;&#32;return&#32;nums[index]&#32;&gt;&#32;nums[index&#32;+&#32;1];&#10;}</pre> |
| **[Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/)**<br>Koko loves to eat bananas. There are `n` piles of bananas, the `ith` pile has `piles[i]` bananas. The guards have gone and will come back in `h` hours.<br>Return *the minimum speed* `k` *such that she can eat all the bananas within* `h` *hours*. | - Find speed that is in between sum(piles)/h and max(piles) that can eat all bananas.<br>- **type**: lower bound<br>- **initialize**: `lo` to `sum(piles)/h`, `hi` to `max(piles)` | <pre>function&#32;canFinishInHHours(piles,&#32;speed,&#32;maxHours)&#32;{&#10;&#32;&#32;let&#32;time&#32;=&#32;0;&#10;&#32;&#32;for&#32;(let&#32;i&#32;=&#32;0;&#32;i&#32;&lt;&#32;piles.length;&#32;i++)&#32;{&#10;&#32;&#32;&#32;&#32;time&#32;+=&#32;Math.ceil(piles[i]&#32;/&#32;speed);&#10;&#32;&#32;&#32;&#32;if&#32;(time&#32;&gt;&#32;maxHours)&#32;{&#10;&#32;&#32;&#32;&#32;&#32;&#32;return&#32;false;&#10;&#32;&#32;&#32;&#32;}&#10;&#32;&#32;}&#10;&#32;&#32;return&#32;true;&#10;}</pre> |
| **[Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)** | | |
| **[Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)** | | |

