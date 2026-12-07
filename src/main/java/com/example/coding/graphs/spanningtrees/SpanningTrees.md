# Spanning Trees

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81657904

**Spanning trees** refers to a subset of edges in an undirected graph that connects all vertices of the graph. A spanning tree with minimum possible total edge weight is Minimum Spanning Tree.

## Kruskal’s Algorithm

### Implementation

- Sort edges by their weights

  ```java
  Collections.sort(edges, Comparator.comparingInt(Edge::getW));
  ```
- For all edges in sorted order, unite nodes of the edge if it doesn’t create a cycle

  ```java
  for (Edge edge : edges) {
      int u = edge.u;
      int v = edge.v;

      int uRep = dsu.findRep(u);
      int vRep = dsu.findRep(v);

      // Check if adding this edge will form a cycle
      if (uRep != vRep) {
          mst.add(edge);
          dsu.unionBySize(uRep, vRep);
      }
  }
  ```

## Prim’s Algorithm

A modification of BFS

- Similar to distance array, there is **weight** array which holds weights of edges, so initialize it with infinites. Add another array to keep track of **parent.**
- Use priority queue instead of queue so that we always select minimum weight edge that adds a new node to the tree.
- Update weight and parent if new edge’s weight is lower.

### Implementation

- Distance of start node is 0 and others are infinite

  ```java
  Arrays.fill(weight, Integer.MAX_VALUE);
  weight[0] = 0;
  ```

- Select a node that has not been processed yet (check if it is not visited) and whose distance is as small as possible (comparator in priority queue).
- Go through all edges that start at the selected node and reduce the distances using them.

  ```java
  PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparing(Edge::getW));
  pq.offer(new Edge(0, 0));

  List<Edge> mst = new ArrayList<>();
  while (!pq.isEmpty()) {
      int curr = pq.poll().v;
      visited[curr] = true;

      for (Edge neighbor : adj[curr]) {
          int v = neighbor.v;
          int w = neighbor.w;

          if (!visited[v] && w < weight[v]) {
              weight[v] = w;
              parent[v] = curr;
              pq.offer(new Edge(v, weight[v]));
          }
      }
  }

  for (int i = 1; i < V; i++) {
      mst.add(new Edge(parent[i], i, weight[i]));
  }

  return mst;
  ```

### Applications

- Network design
- Image segmentation
- Bioinformatics
- Facility location
- Geographic Information Systems

