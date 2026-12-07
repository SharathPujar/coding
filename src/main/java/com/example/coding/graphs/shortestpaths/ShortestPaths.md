# Shortest Paths

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81625113

In an unweighted graph, the length of a path equals the number of its edges, and we can simply use breadth-first search to find a shortest path. However, for weighted graphs, more sophisticated algorithms are needed like Bellman-Ford, Dijkstra’s and Floyd-Warshall.

## Bellman-Ford

Bellman-Ford algorithm is a single-source shortest path algorithm that works for all graphs including graphs with negative edge weights, but does not work for graphs with negative cycles.

***Time Complexity*** **:** O(VE)

### Implementation

- Initialize the distance to the source vertex as 0 and all other distances as infinity

  ```java
  Arrays.fill(dist, Integer.MAX_VALUE);
  dist[src] = 0;
  ```
- Relax all edges V-1 times, i.e., for each edge (u, v) in the graph, if the distance to the source vertex through u is smaller than the current distance to v, update the distance to v to be the distance to u plus the weight of the edge (u, v).

  ```java
  for (int i = 0; i < V-1; i++) {
      for (Edge e : edges) {
          if (dist[u] + w < dist[v]) {
              dist[v] = dist[u] + w;
          }
      }
  }
  ```
- ***Negative cycle*** **:** If relaxing the edge Vth time reduces any distance, then there is a negative cycle.

  ```java
  // Vth time
  for (Edge e : edges) {
      if (dist[u] + w < dist[v]) {
          // Graph contains negative cycle
          return null;
      }
  }
  ```

## Dijkstra's

Dijkstra's algorithm is a single-source shortest path algorithm that works for all graphs, but graphs with negative edge weights.

A modification of BFS

- Distance array holds the shortest distance, so initialize it with infinites.
- Use priority queue instead of queue so that we always select next node with smallest distance to process.
- Update shortest distance only if new distance calculated using the edge is smaller than the previous

***Time Complexity*** **:** O(V+E log E)

### Implementation

- Distance of start node is 0 and others are infinite

  ```java
  Arrays.fill(dist, Integer.MAX_VALUE);
  dist[source] = 0;
  ```

- Select a node that has not been processed yet (check if it is not visited) and whose distance is as small as possible (comparator in priority queue, use a Node class for convenience).
- Go through all edges that start at the selected node and reduce the distances using them.

  ```java
  PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparing(Node::getDistance));
  pq.offer(new Node(source, 0));

  while (!pq.isEmpty()) {
      if (!visited[pq.peek().getNode()]) {
          int curr = pq.poll().getNode();
          visited[curr] = true;
          
          for (int[] neighbor : adj[curr]) {
              int newDist = dist[curr] + w;
              if (!visited[v] && newDist < dist[v]) {
                  dist[v] = newDist;
                  pq.offer(new Node(v, newDist));
              }
          }
      }
  }
  ```

## Floyd-Warshall

Floyd-Warshall algorithm finds shortest path between all pairs of vertices in a weighted graph. It works for all graphs including graphs with negative edge weights, but does not work for graphs with negative cycles.

***Time Complexity*** **:** O(V^3)

### Implementation

- Initially, the distance from each node to itself is 0. All other distances are infinite.

  ```java
  for (int i = 0; i < V; i++) {
      for (int j = 0; j < V; j++) {
          if (i == j) {
              dist[i][j] = 0;
          } else {
              dist[i][j] = Integer.MAX_VALUE;
          }
      }
  }
  ```
- The distance between nodes u and v is w if there is an edge between nodes u and v with weight w.

  ```java
  for (int u = 0; u < V; u++) {
      for (int[v,w] neighbor : adj[u]) {
          dist[u][v] = w;
      }
  }
  ```
- For all pairs of vertices (i, j), select a node (k) that act as an intermediate node in paths and distances are reduced using this node.

  ```java
  for (int k = 0; k < V; k++) {
      for (int i = 0; i < V; i++) {
          for (int j = 0; j < V; j++) {
              if (dist[i][k] != Integer.MAX_VALUE 
                    && dist[k][j] != Integer.MAX_VALUE
                      && dist[i][k] + dist[k][j] < dist[i][j]) {
                  dist[i][j] = dist[i][k] + dist[k][j];
              }
          }
      }
  }
  ```

