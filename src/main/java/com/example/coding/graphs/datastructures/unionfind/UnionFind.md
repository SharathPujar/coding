# Union Find

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/47579286

## Concept

- Initialize - Initially all nodes are in their own set with size 1 and rank 0.

  ```java
  public DisjointSetUnion(int n) {
      rank = new int[n];
      parent = new int[n];
      size = new int[n];
      for (int i = 0; i < n; i++) {
          makeSet(i);
      }
  }
  public void makeSet(int v) {
      parent[v] = v;
      size[v] = 1;
  }
  ```
- find - finds the representative of the set that given node is in

  ```java
    public int findRep(int node) {
        if (parent[node] != node) {
            parent[node] = findRep(parent[node]);
        }
        return parent[node];
    }
  ```
- union by size - unions two sets by their size

  ```java
  public void unionBySize(int u, int v) {
      int uRep = findRep(u);
      int vRep = findRep(v);
      if (uRep == vRep) return; // they are already in the same set, do nothing.
      if (size[uRep] < size[vRep]) {
          parent[uRep] = vRep;
          size[vRep] = size[vRep] + size[uRep];
      } else {
          parent[vRep]  = uRep;
          size[uRep] = size[uRep] + size[vRep];
      }
  }
  ```
- union by rank - unions two sets by their rank (height of tree)

  ```java
  public void unionByRank(int u, int v) {
      int uRep = findRep(u);
      int vRep = findRep(v);
      if (uRep == vRep) return; // they are already in the same set, do nothing.
      if (rank[uRep] < rank[vRep]) {
          parent[uRep] =  vRep;
      } else if (rank[vRep] < rank[uRep]) {
          parent[vRep] = uRep;
      } else {
          parent[vRep] = uRep;
          rank[uRep]++;
      }
  }
  ```

## Usages

#### Connected Components in a Graph

- Description**:** Union-Find is often used to find connected components in an undirected graph. Each node starts in its own set, and as edges are processed, nodes connected by edges are unioned together.
- Example**:** Determining if a graph is fully connected or finding all connected components.

#### Cycle Detection in Graphs

- Description**:** In an undirected graph, Union-Find can be used to detect cycles. As you add edges, you can use the `find` operation to check if the two vertices of the edge are already in the same set (which would mean adding this edge creates a cycle).
- Example**:** Detecting cycles in a graph to determine if it is a tree (which should be acyclic).

#### Kruskal's Minimum Spanning Tree (MST) Algorithm

- Description**:** Kruskal's algorithm for finding the Minimum Spanning Tree of a graph heavily relies on Union-Find. The algorithm sorts edges by weight and adds them one by one to the MST, ensuring no cycles are formed using Union-Find.
- Example**:** Constructing the MST of a graph to minimize the total edge weight.

#### Checking Equivalence Relations

- Description**:** Union-Find can efficiently handle equivalence relations, such as determining if two elements are in the same equivalence class. This is useful in problems where elements are grouped by some transitive relation.
- Example**:** Determining if two people are in the same friend group or if two elements are in the same subset based on given conditions.

#### Dynamic Connectivity

- Description**:** In dynamic connectivity problems, where connections between elements are added incrementally, Union-Find can efficiently determine if two elements are in the same connected component at any given time.
- Example**:** Modeling a network where you frequently connect nodes and check if two nodes are connected.

#### Network Connectivity Problems

- Description**:** Union-Find is used in network design and analysis, such as finding the number of connected components in a network, checking if a network is fully connected, or determining the smallest network that connects all nodes.
- Example**:** In a computer network, you may want to know if all computers are connected after a series of cable installations.

