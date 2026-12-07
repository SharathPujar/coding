# Traversal

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81592326

## Depth First Search

Explores as far as possible along each branch before backtracking.

***Time Complexity*** **:** O(V+E)

### Implementation

```java
  public void dfs(int start) {
      visited[start] = true;
      // do something with "start" node

      for (int neighbor : adj[start]) {
          if (!visited[neighbor]) {
              dfs(neighbor);
          }
      }
  }
```

### Applications

- Connectivity check - Start dfs from a start node, it is connected if it can visit all nodes.
- Finding cycles - During traversal, if we find a node whose neighbor has already been visited, it contains cycles.
- Bipartiteness check - During search if two adjacent nodes have the same color, the graph is not bipartite.

## Breadth First Search

Explores all the vertices of a graph in breadth-first order, meaning it visits all the vertices at the same level before moving on to the next level.

***Time Complexity*** **:** O(V+E)

### Implementation

```java
  public void bfs(int start) {
      queue.offer(start);
      visited[start] = true;
      distance[start] = 0;

      while (!queue.isEmpty()) {
          int current = queue.poll();

          for (int neighbor : adj[current]) {
              if (!visited[neighbor]) {
                  queue.offer(neighbor);
                  visited[neighbor] = true;
                  distance[neighbor] = distance[current] + 1;
              }
          }
      }
  }
```

### Applications

- Same as DFS
- Can be used to find shortest path in graphs with unweighted edges which is basically distance.
- Dijkstra is a modification of BFS for weighted edges.

