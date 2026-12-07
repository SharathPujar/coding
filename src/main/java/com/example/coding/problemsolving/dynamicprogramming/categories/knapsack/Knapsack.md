# Knapsack

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/53837873

### Characteristics

1. **Choices and Constraints**: You often have to decide whether to include or exclude certain items or actions, while adhering to specific constraints (like weight, capacity, time, etc.).
2. **Optimization Objective**: The goal is typically to maximize or minimize a value (like profit, cost, time, etc.).
3. **Dynamic Programming Approach**: The problem is broken down into smaller subproblems, and the solution to the original problem is built from the solutions to these subproblems.

### Examples

Items are numbered 1..n with weight `w_i` and value `v_i`; `W` is the capacity. Each example is written as State, Base, Trans, Ans, then the Approach and the Optimization.

#### 0/1 Knapsack

**Problem:** Choose a subset of items with total weight at most `W` that maximizes total value. Each item is used at most once.

**State:** `K(i, c)` = max value using items 1..i with capacity c.

**Base:** `K(0, c) = 0` (no items).

**Trans:**

```
K(i, c) = K(i−1, c)                                   if w_i > c
K(i, c) = max( K(i−1, c), K(i−1, c − w_i) + v_i )     if w_i ≤ c
```

**Ans:** `K(n, W)` (0 if nothing fits).

**Approach:** For each item make one decision. Skip it, which keeps the best value from the previous items at the same capacity. Or take it, which spends `w_i` of capacity, adds `v_i`, and uses the best value from the previous items at the reduced capacity. Both options read row i−1 only, which guarantees each item is used at most once. If the item is heavier than c, only skipping is possible.

**Optimization:** Row i depends only on row i−1, so apply 1D compression:

```
K(c) = max( K(c), K(c − w) + v )      for c = W, W−1, …, w
```

Descending order matters. `K(c − w)` must still hold the old row (i−1), so it has to be read before it is overwritten. Space goes from O(nW) to O(W); time stays O(nW).

#### Unbounded Knapsack

**Problem:** Same as 0/1 knapsack, but each item can be used any number of times.

**State:** `U(c)` = max value achievable with capacity c, items reusable.

**Base:** `U(0) = 0` (zero capacity, zero value).

**Trans:**

```
U(c) = max( 0, max { U(c − w_i) + v_i : 1 ≤ i ≤ n, w_i ≤ c } )
```

**Ans:** `U(W)` (0 if no item fits).

**Approach:** To fill capacity c, pick the last item i that goes in and add `v_i` to the best you can do with the remaining `c − w_i`. That remaining state may use item i again, so no item index is needed in the state. Try every item that fits and keep the best.

**Optimization:** The state is already 1D. If you start from the item-by-item form, the 2D recurrence is

```
U(i, c) = max( U(i−1, c), U(i, c − w_i) + v_i )          ← i, not i−1
```

and it compresses to a single array with the loop going **ascending**, `c = w … W`. Ascending means `U(c − w)` has already been updated with item i, so item i is available again. This is the opposite loop direction from 0/1.

#### Subset Sum

**Problem:** Given non-negative integers and a target `S`, decide whether some subset sums to exactly `S`. Each number is used at most once.

**State:** `B(i, s)` = true iff some subset of a₁..a\_i sums to exactly s.

**Base:** `B(0, 0) = true`; `B(0, s) = false` for s > 0.

**Trans:**

```
B(i, s) = B(i−1, s)  ∨  ( s ≥ a_i  ∧  B(i−1, s − a_i) )
```

**Ans:** `B(n, S)` (true if reachable, else false; S = 0 is always true).

**Approach:** A sum s is reachable with the first i numbers if it was already reachable without a\_i, or if s − a\_i was reachable without a\_i so that adding a\_i completes it. The same row-(i−1) rule as in 0/1 knapsack means each number is used once. Equivalently, the set of reachable sums grows as `R_i = R_{i−1} ∪ (R_{i−1} + a_i)`, starting from `R_0 = {0}`.

**Optimization:** Compress to one boolean array, descending:

```
B(s) ← B(s) ∨ B(s − a_i)       for s = S, S−1, …, a_i
```

Better still, use a bitset for the whole array: `bits |= bits << a_i`, then test bit S.

#### Coin Change (Minimum Coins)

**Problem:** Given coin denominations (unlimited supply of each) and an `amount`, find the minimum number of coins that make up the amount, or `-1` if it is impossible.

**State:** `C(x)` = minimum number of coins that sum to exactly x, coins reusable.

**Base:** `C(0) = 0` (no coins for zero amount).

**Trans:**

```
C(x) = 1 + min { C(x − c) : c ∈ coins, c ≤ x }        (min of the empty set = ∞)
```

**Ans:** `C(amount)` if finite, else `-1` (amount = 0 gives 0).

**Approach:** The last coin used is some c. The rest must be an optimal solution for x − c, plus one coin. Try every coin that fits and keep the smallest result. If x is smaller than every coin, or all choices lead to ∞, then x is unreachable and stays ∞.

**Optimization:** The state is already 1D, with time O(amount · |coins|). Initialize unreachable states to `amount + 1` as the ∞ sentinel, because the worst case needs `amount` coins; then `dp[amount] > amount` means unreachable. Sorting the coins lets the inner loop `break` as soon as a coin exceeds x. As in unbounded knapsack, update x in ascending order so coins are reusable.

#### Coin Change II (Number of Ways)

**Problem:** Given coin denominations (unlimited supply) and an `amount`, count the number of combinations that make up the amount. Order does not matter, so 1+2 and 2+1 are the same way.

**State:** `W(i, x)` = number of combinations using coin types 1..i that sum to exactly x.

**Base:** `W(0, 0) = 1`; `W(0, x) = 0` for x > 0 (taking nothing makes 0 in exactly one way).

**Trans:**

```
W(i, x) = W(i−1, x)  +  ( x ≥ c_i ? W(i, x − c_i) : 0 )
```

**Ans:** `W(n, amount)` (0 if impossible; amount = 0 gives 1).

**Approach:** Split all ways to make x with coin types 1..i into two disjoint groups. Ways that never use coin i: `W(i−1, x)`. Ways that use coin i at least once: remove one copy of `c_i` and what remains is any way to make `x − c_i` using coin types 1..i, which is `W(i, x − c_i)`. The index stays i, not i−1, because coin i can be reused. The groups do not overlap, so they are added. Coin types are decided one at a time in a fixed order, so each multiset of coins is counted exactly once.

**Optimization:** Compress to one array:

```
W(0) = 1, all others 0
for each coin c (outer loop):
    W(x) ← W(x) + W(x − c)       for x = c, c+1, …, amount     (ascending)
```

Space O(amount), time O(amount · |coins|). Example, coins \[1, 2, 5\], amount 5: the array goes \[1,0,0,0,0,0\] → \[1,1,1,1,1,1\] → \[1,1,2,2,3,3\] → \[1,1,2,2,3,4\], so the answer is 4. Loop order decides what is counted: coins outer and amount inner counts combinations; amount outer and coins inner counts permutations (Combination Sum IV), where P(x) = Σ P(x − c) gives 9 for the same input. Counts can grow quickly, so use `long` or take the result modulo M if asked.

#### Partition Equal Subset Sum

**Problem:** Decide whether an array can be split into two subsets with equal sums. Each element is used at most once.

**State:** `B(s)` = true iff some subset of the elements processed so far sums to exactly s.

**Base:** `B(0) = true`; `B(s) = false` for s > 0.

**Trans:**

```
B(s) ← B(s) ∨ B(s − a_i)       for each element a_i, s = T/2 down to a_i
```

**Ans:** `B(T/2)` if `T = Σ a_i` is even, else `false` (an odd total cannot be split equally).

**Approach:** If a subset sums to T/2, its complement sums to T − T/2 = T/2 as well. So the question reduces to "is T/2 reachable?", which is subset sum with S = T/2. The odd-total case is rejected before any DP.

**Optimization:** This is already the 1D-compressed form. Descending s ensures each element is used once, as in 0/1 knapsack. Three extra speedups: return false immediately if T is odd or any a\_i > T/2; return true early once `B(T/2)` becomes true; replace the boolean array with a bitset, `bits |= bits << a_i`.

#### Common Pattern

| Problem | Choice per item | Loop direction (1D) | Combine | "Zero" |
| --- | --- | --- | --- | --- |
| 0/1 Knapsack | take or skip, once | descending | max, + | 0 |
| Unbounded Knapsack | take any number | ascending | max, + | 0 |
| Subset Sum | take or skip, once | descending | ∨, ∧ | true at 0 |
| Coin Change (min coins) | take any number | ascending | min, +1 | ∞ |
| Coin Change II (count ways) | take any number | ascending, coins outer | + | 1 at 0 |
| Partition Equal Subset Sum | take or skip, once | descending | ∨, ∧ | true at 0 |

- **Loop direction encodes reuse.** Descending means each item is used at most once, because the cell being read still belongs to the previous item. Ascending means an item can be reused, because the cell being read already includes it.
- **The recurrence shape stays the same**; only the operators change, from (max, +) to (min, +) to (∨, ∧) to (+). These are different semirings, which is why one template covers every example.

### Problems

#### Medium

- [House Robber II](https://leetcode.com/problems/house-robber-ii/) - Medium
- [Ones and Zeroes](https://leetcode.com/problems/ones-and-zeroes/) - Medium
- [Target Sum](https://leetcode.com/problems/target-sum/) - Medium
- [Shopping Offers](https://leetcode.com/problems/shopping-offers/) - Medium
- [2 Keys Keyboard](https://leetcode.com/problems/2-keys-keyboard/) - Medium
- [Best Team With No Conflicts](https://leetcode.com/problems/best-team-with-no-conflicts/) - Medium

#### Hard

- [Profitable Schemes](https://leetcode.com/problems/profitable-schemes/) - Hard
- [Tallest Billboard](https://leetcode.com/problems/tallest-billboard/) - Hard
- [Pizza With 3n Slices](https://leetcode.com/problems/pizza-with-3n-slices/) - Hard
- [Reducing Dishes](https://leetcode.com/problems/reducing-dishes/) - Hard
- [Minimum Swaps To Make Sequences Increasing](https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/) - Hard

