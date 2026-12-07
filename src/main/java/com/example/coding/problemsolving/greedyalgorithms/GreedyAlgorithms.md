# Greedy Algorithms

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/233963525

In Data Structures and Algorithms (DSA), a **Greedy Algorithm** is an approach for solving optimization problems.

The core philosophy of a Greedy Algorithm is: **"Live in the moment."**

It builds up a solution piece by piece, always choosing the next piece that offers the most immediate and obvious benefit. It makes the **locally optimal choice** at each stage with the hope that these choices will lead to a **globally optimal solution**.

### The Two Key Properties

For a problem to be solvable via a Greedy approach, it must satisfy two properties:

1. **Greedy Choice Property:** A global optimum can be arrived at by selecting a local optimum. You don't need to reconsider previous choices (no backtracking).
2. **Optimal Substructure:** An optimal solution to the problem contains optimal solutions to the sub-problems.

### Categories of Greedy Algorithms

While Greedy Algorithms aren't strictly categorized like sorting algorithms, in DSA they are generally grouped by the **domain of the problem** or the **constraint type**.

Here are the main categories:

#### 1\. Selection & Scheduling Problems

These problems involve picking the maximum number of non-overlapping items or events from a set.

- **Classic Example:** Activity Selection Problem / N-Meeting in one room.
- **The Greedy Logic:** Usually involves sorting by **finish time**. If you pick the activity that finishes earliest, you leave the maximum remaining time for other activities.

#### 2\. Graph Algorithms (Minimum Spanning Trees & Paths)

Greedy approaches are dominant in graph theory, particularly for finding the most efficient connections.

- **Prim’s Algorithm & Kruskal’s Algorithm:** Both are used to find the **Minimum Spanning Tree (MST)** (connecting all nodes with minimum total edge weight).

  - *Kruskal's Logic:* Always pick the smallest edge available that doesn't create a cycle.
  - *Prim's Logic:* Always pick the smallest edge connected to the currently visited nodes.
- **Dijkstra’s Algorithm:** Used for finding the Shortest Path in a weighted graph.

  - *The Logic:* Always visit the unvisited node with the smallest known distance from the start.

#### 3\. Encoding & Compression

Used in file compression and data transmission.

- **Huffman Coding:** Used for lossless data compression.
- **The Greedy Logic:** Create a binary tree where the most frequent characters get the shortest binary codes and least frequent get the longest. It builds the tree from the bottom up by combining the two smallest probabilities.

#### 4\. Resource Allocation (Knapsack Variations)

Optimization problems dealing with value and capacity.

- **Fractional Knapsack Problem:** You can take fractions of items (e.g., gold dust, sugar).
- **The Logic:** Calculate the **Value-to-Weight ratio** for every item. Pick the item with the highest ratio first.

### Detailed Examples

#### Example 1: The Fractional Knapsack Problem

**Scenario:** A thief has a bag that can hold 50kg. He is in a shop with items having different weights and values. He can break items (take fractions).

- Item A: 10kg, Value 60 (Ratio: 6/kg)
- Item B: 20kg, Value 100 (Ratio: 5/kg)
- Item C: 30kg, Value 120 (Ratio: 4/kg)

**Greedy Approach:**

1. **Sort by Ratio:** A (6), B (5), C (4).
2. Take all of **A** (10kg). Bag capacity left: 40kg. Total Value: 60.
3. Take all of **B** (20kg). Bag capacity left: 20kg. Total Value: 60 + 100 = 160.
4. Take 20kg of **C** (since we only have 20kg space left). Value = (20/30)∗120=80
5. **Final Value:** 160+80=240

*Note: If you could not break items (0/1 Knapsack), Greedy would fail here, and you would need Dynamic Programming.*

#### Example 2: The Coin Change Problem (Canonical Greedy Case)

**Scenario:** You need to give change for $36 using the minimum number of coins. Available coins: {1,5,10,20}

**Greedy Approach:**

1. Find the largest coin ≤36. It is 20. Remainder: 16. (Count: 1)
2. Find the largest coin ≤16. It is 10. Remainder: 6. (Count: 2)
3. Find the largest coin ≤6. It is 5. Remainder: 1. (Count: 3)
4. Find the largest coin ≤1. It is 1. Remainder: 0. (Count: 4)  
   **Result:** 4 coins.

**Warning - Where Greedy Fails:**  
If the coin system was {1,3,4} and you need to make 6:

- **Greedy:** Picks 4, then 1, then 1. **Total: 3 coins.**
- **Optimal (DP):** Picks 3, then 3. **Total: 2 coins.**  
  *This shows that Greedy only works if the problem structure supports it.*

### Greedy vs. Dynamic Programming (DP)

| | | |
| --- | --- | --- |
| Feature | Greedy Algorithm | Dynamic Programming |
| **Strategy** | Makes the best choice at the current step and never looks back. | Considers all possible choices and sub-problems to find the global optimum. |
| **Speed** | Generally faster (`O(NlogN)` or similar). | Slower (*O*(*N*2) or higher) due to exhaustive search/storage. |
| **Correctness** | Doesn't guarantee the optimal solution for all problems. | Guarantees the optimal solution (if one exists). |
| **Memory** | Memory efficient. | Uses more memory (Memoization tables). |

### Summary

Use Greedy algorithms when:

1. The problem asks for a maximum or minimum (optimization).
2. You can intuitively prove that picking the immediate best option doesn't ruin future options (Greedy Choice Property).
3. The problem involves intervals, Minimum Spanning Trees, or fractional resource allocation.

