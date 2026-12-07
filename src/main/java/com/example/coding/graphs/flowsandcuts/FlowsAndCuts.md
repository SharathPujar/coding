# Flows and Cuts

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/101023751

**Maximum Flow** - Maximum flow possible from source to sink

**Minimum Cut** - Set of edges to remove such that after removal there will be no path from source to sink and the total weight of removed set of edges is minimum.

## Ford-Fulkerson Algorithm

For every Augmenting path from source to sink, calculate the max flow (minimum weight in that path) and add it to the graphs' maximum flow while updating the residual graph.

### Implementation

- Find augmenting path using BFS

  ```java
  // BFS to find an augmenting path in the residual graph
  private boolean bfs(int[][] residualGraph, int source, int sink, int[] parent) {
      boolean[] visited = new boolean[vertices];  // Mark all vertices as not visited
      Queue<Integer> queue = new LinkedList<>();
      queue.add(source);
      visited[source] = true;
      parent[source] = -1;

      // Standard BFS loop
      while (!queue.isEmpty()) {
          int u = queue.poll();

          for (int v = 0; v < vertices; v++) {
              // If not visited and residual capacity is greater than 0, consider it in BFS
              if (!visited[v] && residualGraph[u][v] > 0) {
                  queue.add(v);
                  parent[v] = u;
                  visited[v] = true;
                  if (v == sink) {
                      return true;  // If we reach the sink, return true
                  }
              }
          }
      }

      return false;  // No augmenting path found
  }
  ```
- While there is an augmenting path from the source to the sink in the residual graph:

  - Find the maximum flow through the path.
  - Update the flow and residual capacities of the edges along the path.

  ```java
  // Edmonds-Karp algorithm to find the maximum flow from source to sink
  public int fordFulkerson(int source, int sink) {
      int[][] residualGraph = new int[vertices][vertices];  // Residual graph
      for (int i = 0; i < vertices; i++) {
          for (int j = 0; j < vertices; j++) {
              residualGraph[i][j] = capacityMatrix[i][j];  // Initialize residual graph
          }
      }

      int maxFlow = 0;  // Maximum flow initialized to 0
      int[] parent = new int[vertices];  // Array to store the path found by BFS

      // Augment the flow while there is a path from source to sink
      while (bfs(residualGraph, source, sink, parent)) {
          // Find the maximum flow that can be pushed through the path found by BFS
          int pathFlow = Integer.MAX_VALUE;
          for (int v = sink; v != source; v = parent[v]) {
              int u = parent[v];
              pathFlow = Math.min(pathFlow, residualGraph[u][v]);
          }

          // Update the residual capacities of the edges and reverse edges along the path
          for (int v = sink; v != source; v = parent[v]) {
              int u = parent[v];
              residualGraph[u][v] -= pathFlow;
              residualGraph[v][u] += pathFlow;  // Add reverse flow in residual graph
          }

          // Add path flow to the overall flow
          maxFlow += pathFlow;
      }

      return maxFlow;
  }
  ```

### Applications

- **Network Traffic Routing**: Determine how to optimally route traffic through a network.
- **Bipartite Matching**: Solve bipartite matching problems in graph theory.
- **Maximum Bipartite Flow**: Used in problems involving matching students to schools, jobs to workers, etc.

