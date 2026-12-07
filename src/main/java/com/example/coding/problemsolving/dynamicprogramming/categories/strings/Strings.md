# Strings

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/54034515

String problems in interviews almost always reduce to one of seven DP shapes. Pick the shape from the clue in the problem, then fill in **state, base case, transition, order and answer**. Each problem sits in an expand section under its template, and all problems are mapped to templates at the bottom.

## How to use this page

1. **Identify the shape** with the table below.
2. **Write the five parts**: state, base, transition, loop order, answer.
3. **Check the pitfalls** at the end (index off-by-one, empty cases, overflow, loop direction).

### Pick the template from the clue

| Clue in the problem | Shape | Template |
| --- | --- | --- |
| Cut one string into valid pieces (Word Break, Palindrome Partitioning) | `dp[i]` over prefixes, inner loop `j < i` | 1 |
| Two strings: match, transform, interleave (Edit Distance, Regex, Distinct Subsequences) | `dp[i][j]` over prefix pairs | 2 |
| One string, both ends matter (palindromes, chunked palindrome) | `dp[i][j]` over substrings | 3 |
| Count or measure things that end in each letter (Wraparound, Distinct Subsequences II) | `dp[26]` | 4 |
| A prefix plus a budget of deletions (String Compression II) | `dp[i][k]` | 5 |
| Build a target one column or position at a time (Ways to Form Target) | `dp[j]` with an outer loop over columns | 6 |
| Huge repeat counts of a string (Count Repetitions) | Simulation plus cycle detection | 7 |

### Vocabulary used below

- **Substring** is contiguous. **Subsequence** keeps order but can skip characters.
- **Prefix DP** uses `dp[i]` for the first `i` characters, `s[0..i)`. The table has size `n + 1`, and character `i` of the prefix is `s.charAt(i - 1)`.
- **Interval DP** uses `dp[i][j]` for `s[i..j]`. Fill it by increasing length, as on the Intervals page.

---

## Template 1: Prefix DP with a split point (partitioning)

**Use when:** the string is cut into pieces and every piece must satisfy a rule.

- **State:** `dp[i]` is the answer for the first `i` characters, `s[0..i)`.
- **Base:** `dp[0]` is the answer for the empty prefix (`true`, `0` or `1`).
- **Transition:** try every last piece `s[j..i)` with `j < i`. If the piece is valid, combine `dp[j]` with the piece.
- **Order:** `i` ascending. **Answer:** `dp[n]`.

```java
int n = s.length();
X[] dp = new X[n + 1];
dp[0] = BASE;
for (int i = 1; i <= n; i++) {
    dp[i] = INIT;                          // false / MAX_VALUE / 0
    for (int j = 0; j < i; j++) {          // last piece is s[j..i)
        if (VALID(s, j, i))
            dp[i] = OPT(dp[i], dp[j] + COST);
    }
}
return dp[n];
```

#### Word Break

**Problem:** Given `s` and a dictionary `wordDict`, can `s` be split into one or more dictionary words?

```
Input: s = "leetcode", wordDict = ["leet", "code"]
Output: true   ("leet code")
```

- **State:** `dp[i]` is true if `s[0..i)` can be segmented.
- **Base:** `dp[0] = true`.
- **Transition:** `dp[i]` is true if some `j` has `dp[j]` true and `s[j..i)` in the dictionary.

```java
Set<String> wordSet = new HashSet<>(wordDict);
boolean[] dp = new boolean[n + 1];
dp[0] = true;
for (int i = 1; i <= n; i++) {
    for (int j = 0; j < i; j++) {
        if (dp[j] && wordSet.contains(s.substring(j, i))) {
            dp[i] = true;
            break;
        }
    }
}
return dp[n];
```

Trace: `dp[0]=T`, `dp[4]=T` ("leet"), `dp[8]=T` ("code"). Speed-up: only try `j >= i - maxWordLength`.

#### Palindrome Partitioning II (minimum cuts)

- **State:** `dp[i]` is the minimum number of palindromic pieces for `s[0..i)`.
- **Transition:** `dp[i] = min(dp[j] + 1)` for every `j` where `s[j..i-1]` is a palindrome (use the `pal` table from Template 3).
- **Answer:** `dp[n] - 1`, because cuts are one fewer than pieces.

#### Palindrome Partitioning III (exactly k pieces, minimum changes)

- **State:** `dp[i][t]` is the minimum characters to change so `s[0..i)` becomes `t` palindromic pieces.
- **Transition:** `dp[i][t] = min(dp[j][t-1] + cost[j][i-1])`, where `cost[a][b]` is the changes needed to make `s[a..b]` a palindrome: `cost[a][b] = (s[a] != s[b] ? 1 : 0) + cost[a+1][b-1]`, with an empty middle costing 0.

---

## Template 2: Two-string prefix DP

**Use when:** two strings are compared, transformed or merged.

- **State:** `dp[i][j]` is the answer for `a[0..i)` and `b[0..j)`. The table is `(m + 1) x (n + 1)`.
- **Base:** the first row and column, where one string is empty.
- **Transition:** compare `a[i-1]` and `b[j-1]`. On a match, usually come from `dp[i-1][j-1]`. On a mismatch, take the best of skipping a character in `a`, in `b`, or replacing.
- **Order:** `i` ascending, then `j` ascending. **Answer:** `dp[m][n]`.

```java
int m = a.length(), n = b.length();
X[][] dp = new X[m + 1][n + 1];
for (int i = 0; i <= m; i++) dp[i][0] = BASE_COL(i);
for (int j = 0; j <= n; j++) dp[0][j] = BASE_ROW(j);

for (int i = 1; i <= m; i++) {
    for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1))
            dp[i][j] = dp[i - 1][j - 1];              // plus any gain
        else
            dp[i][j] = OPT(dp[i - 1][j],              // skip a[i-1]
                           dp[i][j - 1],              // skip b[j-1]
                           dp[i - 1][j - 1]);         // replace
    }
}
return dp[m][n];
```

#### Variants: Edit Distance, LCS, Min ASCII Delete Sum, Distinct Subsequences

| Problem | Base | On match | On mismatch |
| --- | --- | --- | --- |
| Edit Distance | `dp[i][0] = i`, `dp[0][j] = j` | `dp[i-1][j-1]` | `1 + min` of the three |
| Longest Common Subsequence | all `0` | `dp[i-1][j-1] + 1` | `max(dp[i-1][j], dp[i][j-1])` |
| Min ASCII Delete Sum | prefix ASCII sums | `dp[i-1][j-1]` | `min(dp[i-1][j] + a[i-1], dp[i][j-1] + b[j-1])` |
| Distinct Subsequences (`a = s`, `b = t`) | `dp[i][0] = 1`, `dp[0][j] = 0` | `dp[i-1][j] + dp[i-1][j-1]` | `dp[i-1][j]` |

Examples: Edit Distance `"horse" -> "ros"` is 3. Distinct Subsequences `s = "rabbbit"`, `t = "rabbit"` is 3.

#### Interleaving String

**Problem:** Is `s3` formed by interleaving `s1` and `s2`, keeping the order within each?

- **State:** `dp[i][j]` is true if `s3[0..i+j)` can be formed from `s1[0..i)` and `s2[0..j)`.
- **Base:** `dp[0][0] = true`. First check `s1.length() + s2.length() == s3.length()`.

```java
for (int i = 0; i <= m; i++) {
    for (int j = 0; j <= n; j++) {
        if (i > 0 && dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) dp[i][j] = true;
        if (j > 0 && dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1)) dp[i][j] = true;
    }
}
```

#### Regular Expression Matching

**Problem:** Does pattern `p` match the **entire** string `s`? `.` matches any single character, `*` matches zero or more of the preceding element.

```
s = "aa", p = "a"   -> false   ("a" does not cover "aa")
s = "aa", p = "a*"  -> true    (a* means zero or more a)
s = "ab", p = ".*"  -> true    (any character, any number of times)
```

- **State:** `dp[i][j]` is true if `s[0..i)` matches `p[0..j)`.
- **Base:** `dp[0][0] = true`. For `dp[0][j]`, a `*` can erase its preceding character, so `dp[0][j] = dp[0][j-2]` when `p[j-1] == '*'` (patterns like `a*b*c*`).
- **Transition:**

  - `p[j-1]` is `.` or equals `s[i-1]`: `dp[i][j] = dp[i-1][j-1]`.
  - `p[j-1]` is `*`: zero copies gives `dp[i][j-2]`. One more copy is allowed if `p[j-2]` is `.` or equals `s[i-1]`, which gives `dp[i-1][j]`.

```java
boolean[][] dp = new boolean[m + 1][n + 1];
dp[0][0] = true;
for (int j = 2; j <= n; j++)
    if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];

for (int i = 1; i <= m; i++) {
    for (int j = 1; j <= n; j++) {
        char pc = p.charAt(j - 1);
        if (pc == '*') {
            dp[i][j] = dp[i][j - 2];                                   // zero copies
            char prev = p.charAt(j - 2);
            if (prev == '.' || prev == s.charAt(i - 1))
                dp[i][j] = dp[i][j] || dp[i - 1][j];                   // one more copy
        } else if (pc == '.' || pc == s.charAt(i - 1)) {
            dp[i][j] = dp[i - 1][j - 1];
        }
    }
}
return dp[m][n];
```

---

## Template 3: Substring DP (interval style)

**Use when:** one string, and the answer for `s[i..j]` depends on `s[i]`, `s[j]` and a smaller interval inside. This is the same skeleton as the Intervals page: loop by `len`, then `i`, with `j = i + len - 1`.

- **State:** `dp[i][j]` for the substring `s[i..j]`.
- **Base:** `dp[i][i]`, and a length-2 case when the transition reads `dp[i+1][j-1]`.
- **Order:** length ascending. **Answer:** `dp[0][n-1]`.

Palindrome table (reused by Templates 1 and 3):

```java
boolean[][] pal = new boolean[n][n];
for (int len = 1; len <= n; len++)
    for (int i = 0; i + len - 1 < n; i++) {
        int j = i + len - 1;
        pal[i][j] = s.charAt(i) == s.charAt(j) && (len <= 2 || pal[i + 1][j - 1]);
    }
```

#### Longest Chunked Palindrome Decomposition

**Problem:** Split `text` into `k` non-empty substrings `t1 ... tk` such that `ti == t(k-i+1)` for every `i`. Return the largest `k`. (The chunks themselves need not be palindromes. The *sequence of chunks* reads the same forwards and backwards.)

```
"ghiabcdefhelloadamhelloabcdefghi" -> 7
   (ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)
"merchant" -> 1
"abcba"    -> 5
```

- **State:** `dp[i][j]` is the maximum number of chunks for `text[i..j]`.
- **Transition:** if a prefix of length `l` equals the suffix of length `l`, peel both off and add 2. Otherwise the whole substring is a single chunk, so `dp[i][j] >= 1`.
- **Base:** empty interval is `0`.

```java
int[][] dp = new int[n + 1][n + 1];
for (int len = 1; len <= n; len++)
    for (int i = 0; i + len - 1 < n; i++) {
        int j = i + len - 1;
        dp[i][j] = 1;                                         // the whole substring as one chunk
        for (int l = 1; 2 * l <= len; l++) {                  // prefix of length l equals suffix of length l
            if (text.startsWith(text.substring(j - l + 1, j + 1), i)) {
                int inside = (2 * l == len) ? 0 : dp[i + l][j - l];
                dp[i][j] = Math.max(dp[i][j], 2 + inside);
            }
        }
    }
return dp[0][n - 1];
```

Trace `"abcba"`: `a == a`, so `2 + dp[1][3]`. Inside `"bcb"`, `b == b` gives `2 + dp[2][2] = 3`. Total 5.

#### Count palindromic subsequences (by position)

**Problem:** Count all non-empty palindromic subsequences, counting different index sets separately.

- **State:** `dp[i][j]` is the count within `s[i..j]`. **Base:** `dp[i][i] = 1`.
- **Transition:** inclusion-exclusion over the two shorter intervals, plus the new palindromes created by matching ends:

```java
dp[i][j] = dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1];
if (s.charAt(i) == s.charAt(j))
    dp[i][j] += dp[i + 1][j - 1] + 1;     // wrap every inner palindrome, plus the pair s[i]s[j] itself
```

Checks: `"abc"` is 3, `"aaa"` is 7. Treat `dp[i+1][j-1]` as 0 when the inner interval is empty.

#### Count Different Palindromic Subsequences (distinct)

**Problem:** Return the number of **distinct** non-empty palindromic subsequences of `s`, modulo `1_000_000_007`.

The by-position formula overcounts, because equal strings from different positions count once. When `s[i] == s[j]`, find the nearest inner occurrences of that same character:

- `lo` is the first index in `i+1..j-1` with `s[lo] == s[i]`.
- `hi` is the last index in `i+1..j-1` with `s[hi] == s[i]`.

| Case | Meaning | `dp[i][j]` |
| --- | --- | --- |
| `s[i] != s[j]` | ends differ | `dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]` |
| equal, no inner copy (`lo > hi`) | `c`, `cc` are new | `2 * inner + 2` |
| equal, one inner copy (`lo == hi`) | `cc` already exists | `2 * inner + 1` |
| equal, two or more inner copies (`lo < hi`) | remove those counted twice | `2 * inner - dp[lo+1][hi-1]` |

Here `inner = dp[i+1][j-1]`.

```java
int MOD = 1_000_000_007;
long[][] dp = new long[n][n];
for (int i = 0; i < n; i++) dp[i][i] = 1;
for (int len = 2; len <= n; len++)
    for (int i = 0; i + len - 1 < n; i++) {
        int j = i + len - 1;
        if (s.charAt(i) != s.charAt(j)) {
            dp[i][j] = dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1];
        } else {
            int lo = i + 1, hi = j - 1;
            while (lo <= hi && s.charAt(lo) != s.charAt(i)) lo++;
            while (lo <= hi && s.charAt(hi) != s.charAt(i)) hi--;
            long inner = dp[i + 1][j - 1];                       // 0 when the inner interval is empty
            if (lo > hi)       dp[i][j] = 2 * inner + 2;
            else if (lo == hi) dp[i][j] = 2 * inner + 1;
            else               dp[i][j] = 2 * inner - dp[lo + 1][hi - 1];
        }
        dp[i][j] = ((dp[i][j] % MOD) + MOD) % MOD;
    }
return (int) dp[0][n - 1];
```

Checks: `"aa"` is 2, `"aaa"` is 3, `"aaaa"` is 4, `"bccb"` is 6.

---

## Template 4: Ending-character table dp\[26\]

**Use when:** the answer is a sum over "things that end in letter `c`", and each new character only updates its own slot.

- **State:** `end[c]` is the answer for pieces that end with letter `c`.
- **Base:** all zeros. **Order:** left to right over the string. **Answer:** `sum(end)`.

```java
long[] end = new long[26];
for (char ch : s.toCharArray()) {
    int c = ch - 'a';
    end[c] = NEW_VALUE(end, ch);        // recompute only the slot for this letter
}
return SUM(end);
```

#### Unique Substrings in a Wraparound String

**Problem:** Count the distinct non-empty substrings of `p` that appear in the infinite string `...abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd...`

- **Key idea:** a valid substring is a run of consecutive letters (with `z` followed by `a`). The longest valid run ending in letter `c` already contains every shorter valid substring ending in `c`, so its length is the number of distinct substrings ending in `c`.
- **State:** `end[c]` is the longest valid run ending in letter `c`.
- **Transition:** extend the current run if `p[i]` follows `p[i-1]` in the alphabet cyclically, else restart at 1. Then `end[c] = max(end[c], run)`.
- **Answer:** `sum(end)`.

```java
int[] end = new int[26];
int run = 0;
for (int i = 0; i < p.length(); i++) {
    run = (i > 0 && (p.charAt(i) - p.charAt(i - 1) + 26) % 26 == 1) ? run + 1 : 1;
    int c = p.charAt(i) - 'a';
    end[c] = Math.max(end[c], run);
}
return Arrays.stream(end).sum();
```

Example: `"zab"` gives `end[z]=1`, `end[a]=2`, `end[b]=3`, so 6.

#### Distinct Subsequences II

**Problem:** Count the distinct non-empty subsequences of `s`, modulo `1_000_000_007`.

- **Transition:** every existing subsequence (and the empty one) can be extended by `ch`. All of those now end in `ch`, so they **replace** the old `end[c]`, which is what prevents double counting.

```java
end[c] = (sum(end) + 1) % MOD;
// answer: sum(end) % MOD
```

Checks: `"abc"` is 7, `"aba"` is 6.

---

## Template 5: Position x budget dp\[i\]\[k\]

**Use when:** you scan a prefix and may delete up to `k` characters.

#### String Compression II

**Problem:** Run-length encoding replaces each run with the character plus its count when the count is more than 1 (`"aaabcccd"` becomes `"a3bc3d"`). Delete **at most** `k` characters so the encoded length is as small as possible, and return that length.

```
s = "aaabcccd", k = 2  -> 4   (delete 'b' and 'd' -> "aaaccc" -> "a3c3")
s = "aabbaa",   k = 2  -> 2   (delete both 'b' -> "aaaa" -> "a4")
s = "aaaaaaaaaaa", k = 0 -> 3  ("a11")
```

- **State:** `dp[i][r]` is the minimum encoded length of `s[0..i)` using at most `r` deletions.
- **Base:** `dp[0][r] = 0` for every `r`. Everything else starts at a large value (use `MAX_VALUE / 2` so adding to it cannot overflow).
- **Transition:**

  - Delete `s[i-1]`: `dp[i-1][r-1]`.
  - Keep `s[i-1]` as the end of a group. Walk `j` back from `i`, keep the characters equal to `s[i-1]` (`same`), delete the different ones (`diff`), and stop when `diff > r`. The group costs `len(same)`, so `dp[j-1][r-diff] + len(same)`.
- **Encoded length of a run:** 1 for a single character, 2 for 2-9, 3 for 10-99, 4 for 100.

```java
int n = s.length();
int INF = Integer.MAX_VALUE / 2;
int[][] dp = new int[n + 1][k + 1];
for (int[] row : dp) Arrays.fill(row, INF);
Arrays.fill(dp[0], 0);                                  // empty prefix, any budget

for (int i = 1; i <= n; i++) {
    for (int r = 0; r <= k; r++) {
        if (r > 0) dp[i][r] = dp[i - 1][r - 1];         // delete s[i-1]
        int same = 0, diff = 0;
        for (int j = i; j >= 1; j--) {                  // last group is s[j-1..i-1]
            if (s.charAt(j - 1) == s.charAt(i - 1)) same++; else diff++;
            if (diff > r) break;
            int len = 1 + (same >= 100 ? 3 : same >= 10 ? 2 : same > 1 ? 1 : 0);
            dp[i][r] = Math.min(dp[i][r], dp[j - 1][r - diff] + len);
        }
    }
}
return dp[n][k];
```

---

## Template 6: Column-wise counting

**Use when:** you build a target left to right, and at each step you choose one character from one position (column) of several words, using each column at most once.

#### Number of Ways to Form a Target String Given a Dictionary

**Problem:** All words in `words` have the same length. Build `target` by choosing characters so that the chosen column indexes are strictly increasing, and any word may be used in each column. Count the ways, modulo `1_000_000_007`.

```
words = ["acca", "bbbb", "caca"], target = "aba"  -> 6
```

- **State:** `dp[j]` is the number of ways to build `target[0..j)`.
- **Base:** `dp[0] = 1`.
- **Transition:** for each column, let `count[c]` be how many words have letter `c` in that column. Then `dp[j+1] += dp[j] * count[target[j]]`.
- **Order:** columns in the outer loop, and `j` **descending** in the inner loop, so each column is used at most once. This is the same right-to-left rule as 0/1 knapsack and subset sum.

```java
long MOD = 1_000_000_007L;
long[] dp = new long[n + 1];
dp[0] = 1;
for (int col = 0; col < words[0].length(); col++) {
    int[] count = new int[26];
    for (String w : words) count[w.charAt(col) - 'a']++;
    for (int j = n - 1; j >= 0; j--)
        dp[j + 1] = (dp[j + 1] + dp[j] * count[target.charAt(j) - 'a']) % MOD;   // reduce on every update
}
return (int) dp[n];
```

---

## Template 7: Simulation with cycle detection

**Use when:** a string is repeated an enormous number of times, so you cannot build it, but its behavior repeats.

#### Count the Repetitions

**Problem:** `str1 = [s1, n1]` means `s1` repeated `n1` times, and `str2 = [s2, n2]` means `s2` repeated `n2` times. Return the largest `m` such that `[str2, m]` can be obtained from `str1` by deleting characters (a subsequence).

```
s1 = "acb", n1 = 4, s2 = "ab", n2 = 2  -> 2
```

- **State:** `j`, the position in `s2` after scanning one full copy of `s1`. There are at most `|s2|` possible values, so after at most `|s2| + 1` copies some `j` repeats. That repeat is a cycle.
- **Tracked values:** `s1Count` (copies of `s1` used), `s2Count` (full copies of `s2` matched so far).
- **Transition:** scan `s1` once, advancing `j` on every match. When `j` reaches the end of `s2`, reset it and add 1 to `s2Count`.
- **Cycle jump:** when the same `j` appears again, the copies between the two sightings are one cycle. Skip as many whole cycles as fit in the remaining `n1` copies.
- **Answer:** `s2Count / n2`.

```java
int s1Count = 0, s2Count = 0, j = 0;
Map<Integer, int[]> seen = new HashMap<>();      // j after a full copy of s1 -> {s1Count, s2Count}
while (s1Count < n1) {
    for (int i = 0; i < s1.length(); i++) {
        if (s1.charAt(i) == s2.charAt(j)) {
            j++;
            if (j == s2.length()) { s2Count++; j = 0; }
        }
    }
    s1Count++;
    if (seen.containsKey(j)) {
        int[] prev = seen.get(j);
        int cycleLen = s1Count - prev[0];
        int cycleGain = s2Count - prev[1];
        int cycles = (n1 - s1Count) / cycleLen;
        s1Count += cycles * cycleLen;
        s2Count += cycles * cycleGain;
    } else {
        seen.put(j, new int[]{s1Count, s2Count});
    }
}
return s2Count / n2;
```

Trace: after copy 1, `j = 0` and `s2Count = 1`. After copy 2 the same `j` appears, so one cycle is 1 copy and gains 1, and 2 cycles fit in the remaining 2 copies, giving `s2Count = 4`. The answer is `4 / 2 = 2`.

---

## Problems mapped to templates

### Easy

| Problem | Template |
| --- | --- |
| [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Two pointers (or Template 2) |

### Medium

| Problem | Template |
| --- | --- |
| [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) | `dp[i]` = longest valid substring ending at `i` (local transition), or a stack |
| [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | 2 |
| [Word Break II](https://leetcode.com/problems/word-break-ii/) | 1, plus memoized backtracking to list the sentences |
| [Concatenated Words](https://leetcode.com/problems/concatenated-words/) | 1, run once per word |
| [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | 3 (`pal` table) plus backtracking |
| [Word Break](https://leetcode.com/problems/word-break/) | 1 |
| [Unique Substrings in Wraparound String](https://leetcode.com/problems/unique-substrings-in-wraparound-string/) | 4 |
| [Minimum ASCII Delete Sum for Two Strings](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/) | 2 |
| [Longest String Chain](https://leetcode.com/problems/longest-string-chain/) | DP over words sorted by length (predecessor = delete one character) |
| [Longest Happy String](https://leetcode.com/problems/longest-happy-string/) | Greedy with a max-heap, not DP |

### Hard

| Problem | Template |
| --- | --- |
| [Count The Repetitions](https://leetcode.com/problems/count-the-repetitions/) | 7 |
| [Count Different Palindromic Subsequences](https://leetcode.com/problems/count-different-palindromic-subsequences/) | 3 (distinct version) |
| [Distinct Subsequences II](https://leetcode.com/problems/distinct-subsequences-ii/) | 4 |
| [Longest Chunked Palindrome Decomposition](https://leetcode.com/problems/longest-chunked-palindrome-decomposition/) | 3 |
| [Palindrome Partitioning III](https://leetcode.com/problems/palindrome-partitioning-iii/) | 1 with a `cost` table from 3 |
| [Find All Good Strings](https://leetcode.com/problems/find-all-good-strings/) | KMP automaton combined with a digit-style DP (outside these templates) |
| [String Compression II](https://leetcode.com/problems/string-compression-ii/) | 5 |
| [Number of Ways to Form a Target String Given a Dictionary](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/) | 6 |

---

## Pitfalls checklist

- **Prefix index shift.** In prefix DP, `dp[i]` covers `s[0..i)`, so the character just added is `s.charAt(i - 1)`.
- **Empty intervals.** Transitions like `dp[i+1][j-1]` read an empty interval when `len <= 2`. Treat it as the base value (usually `0`, but `true` for palindromes) or handle `len <= 2` explicitly.
- **Loop direction.** Left to right lets an item be reused (unbounded). Right to left uses it once (0/1). Template 6 depends on this.
- **Overflow and modulo.** Reduce on every update, not once at the end. Use `MAX_VALUE / 2` as infinity so `INF + 1` cannot wrap.
- **"At most k" vs "exactly k".** Setting `dp[0][r] = 0` for every `r` gives "at most". Setting only `dp[0][0] = 0` gives "exactly".
- **Distinct vs by-position counts.** Counting by position needs only inclusion-exclusion. Counting distinct strings needs a rule that removes duplicates (the replace-`end[c]` rule in Template 4, or the `lo`/`hi` rule in Template 3).
- **Pick the template before the code.** If you cannot say in one sentence what `dp[i]` or `dp[i][j]` means, the shape is not decided yet.

