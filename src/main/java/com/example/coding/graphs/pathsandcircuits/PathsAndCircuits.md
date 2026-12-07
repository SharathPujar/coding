# Paths and Circuits

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81592350

**Eulerian Path** \- a path that goes through each edge exactly once.

**Eulerian Circuit** - an Eulerian path that starts and ends at the same node.

**Hamilton Path** \- a path that visits each node exactly once.

**Hamilton Circuit** \- a Hamilton path that starts and ends at the same node.

## Eulerian Path

### Implementation

- Check if graph has Eulerian path

  - Less than or equal to 2 nodes with odd degree

    ```java
    public boolean hasEulerianPath() {
        int odd = 0;
        for (int i = 0; i < V; i++) {
            if (adj[i].size() % 2 != 0) {
                odd++;
            }
        }
        if (odd > 2) {
            return false;
        }
        return true;
    }
    ```

- If there is an odd degree node, start with that vertex, else start with arbitrary node, 0 in this case.
- While stack is not empty, if degree is 0, pop add that node to the path, else remove edges and add its neighbor to stack.

  ```java
  public List<Integer> findEulerianPath() {
      List<Integer> path = new ArrayList<Integer>();
      if (!hasEulerianPath()) {
          return path;
      }
      // determine start
      int start = 0;
      for (int i = 0; i < V; i++) {
          if (adj[i].size() % 2 != 0) {
              start = i;
              break;
          }
      }
      // 
      ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
      stack.push(start);
      while (!stack.isEmpty()) {
          int u = stack.peek();
          if (adj[u].size() == 0) {
              path.add(stack.pop());
          } else {
              int v = adj[u].get(0);
              adj[u].remove(0);
              adj[v].remove(Integer.valueOf(u));
              stack.push(v);
          }
      }
      return path;
  }
  ```

### Applications

- **Bioinformatics** \- Eulerian trails are used in to reconstruct the DNA sequence from its fragments.
- **CMOS circuit design** to find an optimal logic gate ordering.
- There are some algorithms for processing trees that rely on an Euler tour of the tree (where each edge is treated as a pair of arcs)

