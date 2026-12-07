# DP on Trees

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/53936185

## Trees

Dynamic Programming (DP) on trees is a powerful technique to solve a wide range of problems that involve hierarchical structures, such as finding the maximum sum of node values, computing distances, or solving optimization problems where the structure of the problem can be represented as a tree.

### Key Concepts

1. **Tree Structure**: A tree is a connected acyclic graph. Each node in a tree has zero or more child nodes, and the tree typically has one node designated as the root. The DP technique on trees usually involves breaking down the problem into subproblems related to the subtrees of the current node.
2. **Rooted Trees**: When applying DP on trees, we often consider the tree to be rooted at a particular node. The problem is then solved in terms of the subtree rooted at each node.
3. **Post-order Traversal**: Many DP on tree problems are naturally solved using post-order traversal (DFS), where the subproblems for all child nodes are solved before combining them to solve the problem for the parent node.

### How to Identify These Problems

Reach for tree DP when several of these signals appear together:

- **The input is a tree**: a binary tree, an n-ary tree, or a connected graph with n − 1 edges (often given as a parent array or an edge list).
- **The question is about the whole tree** and asks for a max, min, count or yes/no: "maximum money", "minimum cameras", "number of ways", "longest path", "is it a BST".
- **A rule ties a node to its parent or children**: no two adjacent nodes chosen, every edge covered, a path that may bend at a node, a subtree that must satisfy a property.
- **The word "subtree" or "path between any two nodes" appears**, or the answer is needed for every node taken as the root.
- **Greedy fails and brute force is exponential**: the best choice at a node depends on what its children chose, but sibling subtrees do not affect each other.
- **Constraints suggest O(n)**: n up to 10⁵ with recursion over subtrees.

Ask these four questions to decide the state and shape of the solution:

1. Can f(v) be defined using only the subtree of v? If yes, it is tree DP.
2. What does the parent need to know about a child's choice? That extra information becomes a flag in the state.
3. Can the best answer bend at a node, using two children at once? If yes, collect a global answer at every node.
4. Do I need the answer for every node as the root? If yes, use two passes, called rerooting.

#### Quick Pattern Selector

| Signal in the problem | Pattern |
| --- | --- |
| longest or maximum path, height, diameter | 1\. Return one value, collect the answer at every node |
| "can't pick both parent and child", "no two adjacent" | 2\. Take or skip |
| cover, monitor, or a status per node (covered, direction) | 3\. Node status as state |
| every subtree must satisfy a property, report its sum or size | 4\. Subtree summary tuple |
| count distinct trees, orderings, or ways | 5\. Counting by tree shape |
| split the tree, or answer for every root, sum of distances | 6\. Subtree sums and rerooting |
| pick exactly k nodes, or match a sequence along a path | 7\. Extra dimension in the state |

### Key Characteristics

1. **Subproblem = subtree.** The state is a node, or a node plus a small flag or index.
2. **Siblings are independent.** Choices in one child's subtree do not affect another's, so their results can be combined by sum, max, min, or multiplication.
3. **Bottom-up order.** A node is computed only after all its children (post-order), so every state is built from smaller ones.
4. **The flag is whatever the parent needs to know** about a child: taken or not, covered or not, direction, size, min and max.
5. **The answer lives in one of three places:** at the root, as a max over all nodes (when the best path bends at a node), or at every node (rerooting).
6. **Cost:** O(n) states with a small constant, O(n·k) with a count dimension, and O(h) extra space for the recursion, where h is the tree height.

#### Template

```java
// returns the state of the subtree rooted at v
int[] dfs(TreeNode v) {
    if (v == null) return BASE;          // empty subtree: use a neutral value
    int[] l = dfs(v.left);
    int[] r = dfs(v.right);
    // 1. update the global answer if the best path or choice bends at v (uses both children)
    // 2. combine l and r into the state for v
    return state;
}
```

### Patterns

#### Pattern 1: Return one value, collect the answer at every node (height, diameter, path sum)

**When to use:** the question is about a longest or best path. Each node returns the best chain going down, and the best path bends at some node, so the answer is a max taken over all nodes.

**Example A: Diameter of Binary Tree (LC 543)**

```
State:  h(v) = length (in edges) of the longest downward path starting at v.
Base:   h(null) = −1                                    (so a leaf gets h = 0)
Trans:  h(v) = 1 + max( h(left), h(right) )
Ans:    max over all v of  h(left) + h(right) + 2       (longest path bending at v)
```

**Example B: Binary Tree Maximum Path Sum (LC 124)**

```
State:  down(v) = best sum of a path that starts at v and goes down.
Base:   down(null) = 0
Trans:  down(v) = val(v) + max( 0, down(left), down(right) )
Ans:    max over all v of  val(v) + max(0, down(left)) + max(0, down(right))
```

**Note:** the answer is not `down(root)`, because the best path need not pass through the root. Clamping at 0 drops a negative branch. The n-ary Tree Diameter example below uses the same shape, combining the two largest child chains.

#### Pattern 2: Take or skip (flag = is this node chosen)

**When to use:** a rule forbids choosing a node together with its neighbours, or forces a choice (house robber, independent set, vertex cover).

**Example A: House Robber III (LC 337)**

```
State:  rob(v)  = max money from v's subtree if v IS robbed
        skip(v) = max money from v's subtree if v is NOT robbed
Base:   rob(null) = skip(null) = 0
Trans:  rob(v)  = val(v) + skip(left) + skip(right)
        skip(v) = max( rob(left), skip(left) ) + max( rob(right), skip(right) )
Ans:    max( rob(root), skip(root) )
```

**Example B: Minimum Vertex Cover** is worked out in the Example Problems section below, with `dp[u][0]` and `dp[u][1]`. Maximum Independent Set is the same idea: `in(v) = 1 + Σ out(c)` and `out(v) = Σ max( in(c), out(c) )`.

**Tip:** return the pair `{rob, skip}` from each call instead of reading grandchildren with a memo map. Each node is then visited once, in O(n).

#### Pattern 3: Node status as state (covered, direction, ...)

**When to use:** a node can be in one of several statuses and the parent's options depend on which. This extends the take/skip flag from two values to a small set.

**Example A: Binary Tree Cameras (LC 968)**

```
State:  A(v) = min cameras in v's subtree with a camera at v
        B(v) = min cameras with no camera at v, and v covered by a child
        C(v) = min cameras with no camera at v, and v not covered (its parent must cover it)
Base:   A(null) = ∞,  B(null) = C(null) = 0         (null needs nothing and holds no camera)
Trans:  A(v) = 1 + Σ_c min( A(c), B(c), C(c) )
        B(v) = Σ_c min( A(c), B(c) ), where at least one child must use A
               (if none does, add the cheapest extra A(c) − min(A(c), B(c)))
        C(v) = Σ_c B(c)
Ans:    min( A(root), B(root) )                       (the root cannot rely on a parent)
```

**Example B: Longest ZigZag Path in a Binary Tree (LC 1372)**

```
State:  L(v) = longest zigzag path (edges) starting at v whose first move is left
        R(v) = longest zigzag path starting at v whose first move is right
Base:   L(null) = R(null) = −1
Trans:  L(v) = 1 + R(left)        R(v) = 1 + L(right)
Ans:    max over all v of  max( L(v), R(v) )
```

#### Pattern 4: Subtree summary tuple (validity plus aggregates)

**When to use:** you must check a property of every subtree and also report an aggregate such as sum, size, min or max, and the property at v depends on the summaries of its children.

**Example: Maximum Sum BST in Binary Tree (LC 1373)**

```
State:  S(v) = ( isBST, lo, hi, sum )   (is v's subtree a BST, its min and max, and its total)
Base:   S(null) = ( true, +∞, −∞, 0 )
Trans:  isBST(v) = isBST(l) ∧ isBST(r) ∧ hi(l) < val(v) < lo(r)
        lo(v) = min( lo(l), val(v) ),  hi(v) = max( hi(r), val(v) )
        sum(v) = sum(l) + sum(r) + val(v)
Ans:    max of sum(v) over all v with isBST(v) = true      (0 if there is none)
```

**Note:** the sentinel base (lo = +∞, hi = −∞ for null) makes the comparisons work without special-casing a missing child. Largest BST Subtree (LC 333) is the same with size instead of sum.

#### Pattern 5: Counting by tree shape

**When to use:** you count distinct trees, or the orderings that produce a given tree. Subtrees are independent, so their counts multiply.

**Example A: Unique Binary Search Trees (LC 96; LC 95 asks you to build them)**

```
State:  G(n) = number of structurally distinct BSTs with n nodes.
Base:   G(0) = G(1) = 1
Trans:  G(n) = Σ_{i=1}^{n} G(i−1) · G(n−i)        (root i; independent left and right subtrees)
Ans:    G(n)
```

**Example B: Number of Ways to Reorder Array to Get Same BST (LC 1569)**

```
State:  W(S) = number of orderings of sequence S that build the same BST as S.
Base:   W(S) = 1 if |S| ≤ 2
Trans:  root = S[0]; L = elements < root (in order), R = elements > root (in order)
        W(S) = C(|L| + |R|, |L|) · W(L) · W(R)        (interleave the two sequences freely)
Ans:    W(nums) − 1                                     (exclude the original order), mod 10⁹+7
```

**Note:** the binomial counts the ways to interleave L and R. Precompute C with Pascal's triangle.

#### Pattern 6: Subtree sums and rerooting

**When to use:** you need the sum or size of every subtree (to split the tree), or the answer for every node taken as the root.

**Example A: Maximum Product of Splitted Binary Tree (LC 1339)**

```
State:  S(v) = sum of all values in v's subtree.
Base:   S(null) = 0
Trans:  S(v) = val(v) + S(left) + S(right)
Ans:    with T = S(root): max over v ≠ root of  S(v) · (T − S(v)),  then mod 10⁹+7
```

Take the max on the real values and apply the mod only at the end.

**Example B: Sum of Distances in Tree (LC 834)**

```
State:  size(v) = nodes in v's subtree
        down(v) = sum of distances from v to the nodes in its subtree
        ans(v)  = sum of distances from v to all nodes
Pass 1 (post-order):  size(v) = 1 + Σ size(c);   down(v) = Σ ( down(c) + size(c) )
Pass 2 (pre-order):   ans(root) = down(root);   ans(c) = ans(v) − size(c) + ( n − size(c) )
```

**Note:** moving the root from v to its child c brings the size(c) nodes of c's subtree one step closer and pushes the other n − size(c) nodes one step farther. Rerooting turns "run a DFS from every node" (O(n²)) into O(n).

#### Pattern 7: Extra dimension in the state (count or position)

**When to use:** the answer depends on a quantity such as "exactly k nodes", or on a position in another sequence. Add that quantity as a second index.

**Example A: Tree knapsack (classic: best connected group of exactly k nodes)**

```
State:  dp[v][j] = max total value of a connected set of exactly j nodes inside v's subtree that includes v.
Base:   dp[v][1] = val(v)
Trans:  merge children one at a time:
        dp[v][a + b] = max( dp[v][a] + dp[c][b] ),  where b = 0 means take nothing from child c (dp[c][0] = 0)
Ans:    max over all v of dp[v][k]
```

**Note:** merging like 0/1 knapsack over children, and bounding j by the subtree size, gives O(n·k) in total instead of O(n·k²).

**Example B: Linked List in Binary Tree (LC 1367)**

```
State:  M(v, i) = true iff list nodes i, i+1, ... match a downward path that starts at tree node v.
Base:   M(·, end) = true (list exhausted, even for null);   M(null, i) = false for i < end
Trans:  M(v, i) = ( val(v) = list[i] ) ∧ ( M(left, i+1) ∨ M(right, i+1) )
Ans:    true if M(v, 0) holds for some v                  (try every tree node as the start)
```

#### Common Pitfalls

- Forgetting the global answer when the best path bends at a node (Pattern 1). Returning only `down(root)` is wrong.
- Using the wrong base for `null`. Choose a neutral value: 0 for sums, −1 for edge heights, ±∞ sentinels for min and max.
- Reading grandchildren in a one-state formula without memoization. Overlapping subtrees make it exponential, so return a pair or tuple instead.
- Deep recursion on a skewed tree can overflow the stack. Use an iterative post-order: list the nodes in root, right, left order, then process that list in reverse.
- Applying a modulus too early when maximizing (LC 1339). Compare real values and take the mod at the end.
- With graph input (an edge list), pick a root, build adjacency lists, and skip the parent when recursing.

