# Strong Connectivity

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81985540

A graph is **strongly connected** if there is a path from any node to all other nodes in the graph.

For example, in the following picture, the left graph is strongly connected while the right graph is not.

_(image: image-20241001-164707.png - see Confluence page)_

## Kosaraju’s Algorithm

Kosaraju’s algorithm is an efficient method for finding the strongly connected components of a directed graph. The algorithm performs two depth-first searches: the first search constructs a list of nodes according to the structure of the graph, and the second search forms the strongly connected components.

### Implementation

- Search 1: Perform DFS and construct a list of nodes in the order of their finishing times.

  ```java
    Stack<Integer> stack = new Stack<>();
    boolean[] visited = new boolean[V];
    for (int i = 0; i < V; i++) {
        if (!visited[i]) {
            dfs(i, visited, stack);
        }
    }
  ```

- Reverse graph

  ```java
    Graph reversedGraph = new Graph(V);
    for (int i = 0; i < V; i++) {
        for (int neighbor : adj[i]) {
            reversedGraph.addEdge(neighbor, i);
        }
    }
  ```
- Search 2: Perform DFS in the order resulted from Search 1

  ```java
  List<List<Integer>> stronglyConnectedComponents = new ArrayList<>();
  Arrays.fill(visited, false);
  while (!stack.isEmpty()) {
      int node = stack.pop();
      if (!visited[node]) {
          List<Integer> component = new ArrayList<>();
          reversedGraph.dfs(node, visited, component);
          stronglyConnectedComponents.add(component);
      }
  }
  ```
- DFS for reference

  ```java
  private void dfs(int node, boolean[] visited, List<Integer> component) {
      visited[node] = true;
      for (int neighbor : adj[node]) {
          if (!visited[neighbor]) {
              dfs(neighbor, visited, component);
          }
      }
      component.add(node);
  }
  ```

### Applications

- **Network Analysis**: Identifying clusters of tightly interconnected nodes.
- **Optimizing Web Crawlers**: Determining parts of the web graph that are closely linked.
- **Dependency Resolution**: In software, understanding which modules are interdependent.
- Find groups of people who are more closely related in a huge set of data.

