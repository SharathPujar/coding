# Bitmask DP

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/317620225

## 1\. What bitmask DP is

A **bitmask** is an integer used as a set. Bit j is 1 if element j is in the set. With n = 4 elements, `0101₂` means {0, 2}, and the integers 0 to 15 cover all 16 subsets.

**Bitmask DP** uses the mask as the DP state. A normal DP moves from `dp[i]` to `dp[i+1]`. Bitmask DP moves from a smaller subset to a larger one. There are 2ⁿ subsets, which is why n is usually at most 20 (2²⁰ ≈ 10⁶ states).

## 2\. Bit operations (Java)

Take `mask = 0101₂` (set {0, 2}):

| Operation | Java | Example |
| --- | --- | --- |
| Is bit j set? | `(mask & (1 << j)) != 0` | j=1: `0101 & 0010 = 0`, so 1 is not in the set |
| Set bit j | `mask \| (1 << j)` | j=1: `0101 \| 0010 = 0111` → {0,1,2} |
| Unset bit j | `mask & ~(1 << j)` | j=0: `0101 & 1110 = 0100` → {2} |
| Toggle bit j | `mask ^ (1 << j)` | j=2: `0101 ^ 0100 = 0001` → {0} |
| Set size | `Integer.bitCount(mask)` | `bitCount(0101) = 2` |
| Full set | `(1 << n) - 1` | n=4: `1111` |

(The video uses C++'s `__builtin_popcount`. Java's equivalent is `Integer.bitCount`.)

## 3\. Pattern A: DP over subsets (assignment problem)

**Problem:** assign n jobs to n people, one job each, to minimize total cost. The brute force is O(n!).

```
State:  dp[mask] = min cost of assigning the jobs in mask to the first popcount(mask) people.
Base:   dp[0] = 0                                   (no jobs assigned)
Trans:  i = popcount(mask)                          (the next person to assign)
        for each job j not in mask:
            dp[mask | (1 << j)] = min( dp[mask | (1 << j)],  dp[mask] + cost[i][j] )
Ans:    dp[(1 << n) − 1]
```

**Approach:** the key trick is that you don't need a separate "which person" dimension. If the mask has k jobs assigned, those jobs went to persons 0..k−1, so the next person is always `i = popcount(mask)`. Each state asks: given which jobs are taken, what is the cheapest way to hand person i an unused job?

**Example:** `cost = [[9,2,7],[6,4,3],[5,8,1]]` (rows are people, columns are jobs).

| mask | jobs taken | dp |
| --- | --- | --- |
| 000 | {} | 0 |
| 001 | {0} | 9 |
| 010 | {1} | 2 |
| 100 | {2} | 7 |
| 011 | {0,1} | min(9+4, 2+6) = **8** |
| 101 | {0,2} | min(9+3, 7+6) = 12 |
| 110 | {1,2} | min(2+3, 7+4) = **5** |
| 111 | all | min(8+1, 12+8, 5+5) = **9** |

The answer is 9: person 0 gets job 1 (2), person 1 gets job 0 (6), and person 2 gets job 2 (1).

```
int minCost(int[][] cost) {
    int n = cost.length, INF = Integer.MAX_VALUE / 2;
    int[] dp = new int[1 << n];
    Arrays.fill(dp, INF);
    dp[0] = 0;
    for (int mask = 0; mask < (1 << n); mask++) {
        if (dp[mask] == INF) continue;
        int i = Integer.bitCount(mask);         // next person
        if (i == n) continue;
        for (int j = 0; j < n; j++) {
            if ((mask & (1 << j)) != 0) continue;   // job already taken
            int next = mask | (1 << j);
            dp[next] = Math.min(dp[next], dp[mask] + cost[i][j]);
        }
    }
    return dp[(1 << n) - 1];
}
```

**Optimization:** increasing `mask` is already a valid order, because `mask | (1 << j)` is always numerically larger than `mask`. Time is O(n · 2ⁿ) and space is O(2ⁿ), instead of O(n!).

## 4\. Pattern B: subsets plus last element (TSP / path style)

**Problem:** start at city 0, visit every city exactly once, and end anywhere, with minimum total distance.

```
State:  dp[mask][last] = min cost of a path that starts at city 0, visits exactly the cities in mask, and ends at city last.
Base:   dp[1][0] = 0                                (mask {0}, standing at city 0); all others = ∞
Trans:  for each next not in mask:
            dp[mask | (1 << next)][next] = min( dp[mask | (1 << next)][next],
                                                dp[mask][last] + dist[last][next] )
Ans:    min over last of dp[(1 << n) − 1][last]     (∞ if some city is unreachable)
```

**Approach:** "which cities have I visited" is not enough here, because the cost of the next hop depends on where you currently stand. So the state also records the last city. Each state extends the path by one unvisited city.

**Example:** 4 cities with

```
dist = [[0,10,15,20],
        [10,0,35,25],
        [15,35,0,30],
        [20,25,30,0]]
```

Bits are numbered by city, so `0011` means {0,1}.

```
size 2:  dp[0011][1]=10   dp[0101][2]=15   dp[1001][3]=20
size 3:  dp[0111][2]=45 (via 1)   dp[0111][1]=50 (via 2)
         dp[1011][3]=35 (via 1)   dp[1011][1]=45 (via 3)
         dp[1101][3]=45 (via 2)   dp[1101][2]=50 (via 3)
size 4:  dp[1111][3]=75   dp[1111][2]=65 (35+30, path 0→1→3→2)   dp[1111][1]=70
```

The answer is min(75, 65, 70) = **65**, with the path 0→1→3→2.

**Optimization:** there are 2ⁿ · n states with n transitions each, so time is O(n² · 2ⁿ). For n = 20 that is about 4·10⁸ operations, which is tight but feasible. The table `dp[2²⁰][20]` is about 80 MB of ints, so use compact types where you can.

## 5\. Normal DP versus bitmask DP

| | Normal DP | Bitmask DP |
| --- | --- | --- |
| State | an index `dp[i]` | a subset `dp[mask]` |
| Move | `dp[i] → dp[i+1]` | `dp[mask] → dp[mask \| 1<<j]` |
| Order | smaller index first | smaller subset first |
| Size | O(n) states | 2ⁿ states |

The principle is the same: solve smaller subproblems first, then build larger ones. The subsets form a DAG ordered by size, from the empty set (`0`) to the full set (`(1 << n) − 1`), and every transition goes forward in that DAG.

## When to reach for it

- You see n ≤ 20 (or about 15 to 20) and the problem asks about choosing or ordering a set of items.
- The state would otherwise need to remember "which items have I already used".
- It looks like a permutation problem in disguise. If the order of picks matters, use Pattern B and add the last element.

