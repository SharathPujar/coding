# Directed Graphs

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/81657863

## Topological Sort

A topological sort is an ordering of the nodes of a directed graph such that if there is a path from node a to node b, then node a appears before node b in the ordering.

***Time complexity*** - O(V + E)

### Implementation

- Perform DFS on the graph and store the nodes in the order of their finishing times. Below is the implementation:

```java
public List<Integer> topologicalSort() {
    Stack<Integer> stack = new Stack<Integer>();
    boolean visited[] = new boolean[V];

    for (int i = 0; i < V; i++) {
        if (!visited[i]) 
            dfs(i, visited, stack);
    }

    List<Integer> tsort = new ArrayList<>();
    int size = stack.size();

    for (int i = 0; i < size; i++) {
        tsort.add(stack.pop());
    }
    return tsort;
}

private void dfs(int v, boolean visited[], Stack<Integer> stack) {
    visited[v] = true;

    for (int neighbor : adj[v]) {
        if (!visited[neighbor]) {
            dfs(neighbor, visited, stack);
        }
    }

    stack.push(v);
}
```

#### Cycle detection

After sorting topologically, check for every directed edge whether it follows the order or not

```java
for (int i = 0; i < size; i++) {
    pos.put(stack.peek(), i);
    tsort.add(stack.pop());
}

// detect cycle
for(int u = 0; u < V; u++) {
    for(Integer v : adj[u]) {
        // If parent vertex does not appear first
        if (pos.get(u) > pos.get(v)) {
            System.out.println("cycle exists");
        }
    }
}
```

For faster cycle detection, we don’t really need topological order. We can make the decision while going through the graph itself. The following is an alternative implementation for cycle detection:

```java
public boolean detectCycle(int numCourses, int[][] prerequisites) {
    boolean[] visited = new boolean[numCourses];
    boolean[] inStack = new boolean[numCourses];

    for (int i = 0; i < numCourses; i++) {
        if (dfs(i, visited, inStack))
            return false;
    }
    return true;
}

private boolean dfs(int start, boolean[] visited, boolean[] inStack) {
    if (inStack[start]) {
        return true;
    }
    if (visited[start]) {
        return false;
    }

    visited[start] = true;
    inStack[start] = true;

    for (int neighbor : adjList[start]) {
        if (dfs(neighbor, visited, inStack))
            return true;
    }
    inStack[start] = false;
    return false;
}
```

### Applications

1. Task Scheduling
2. Software Dependency Resolution
3. Compiler Optimizations
4. Dependency Analysis
5. Deadlock Detection
6. Course Scheduling
7. Event Management

## Dynamic Programming

Dynamic Programming (DP) can be effectively applied to Directed Acyclic Graphs (DAGs). In fact, any dynamic programming problem can be represented as a DAG, where each node corresponds to a DP state, and the edges represent the dependencies between these states. This conceptualization allows for a structured approach to solving complex problems by breaking them down into smaller, manageable subproblems.

For example, consider the problem of forming a sum of money `n` using a set of coins `{c1, c2,..., ck}`. In this scenario, a graph can be constructed where each node represents a specific sum of money, and the edges indicate the possible ways to choose coins to reach the next sum. For instance, if the available coins are `{1, 3, 4}` and the target sum is `6`, a graph can be created showing how different sums can be achieved by adding one of the available coins. The shortest path from node `0` to node `n` in this graph represents the solution with the minimum number of coins, while the total number of paths from node `0` to node `n` corresponds to the total number of solutions for forming the sum `n` using the given coins.

_(image: image-20240626-060157.png - see Confluence page)_

DAG for coin problem

Now consider a graph as show below

_(image: image-20240626-054306.png - see Confluence page)_

Graph

_(image: image-20240626-054404.png - see Confluence page)_

Topological sort

And a topological sort that orders the nodes in a linear sequence according to their dependencies. If the source node is `1`, we can calculate the number of paths to each node starting from the source. For example, to determine the number of paths to node `3`, we can sum the paths to its predecessor nodes `2` and `5`, as there are edges connecting these nodes to node `3`. This approach allows for an efficient calculation of the number of paths from the source to any other node in the graph.

_(image: image-20240626-054534.png - see Confluence page)_

Here's a simple implementation in Java that calculates the number of paths from a source node to a destination node in a DAG:

```java
public int numberOfPaths(int source, int destination, List<Integer> s) {
    int paths[] = new int[V];
    paths[source] = 1;
    for (int i = 0; i < V; i++) {
        for (int j = 0; j < adj[s.get(i)].size(); j++) {
             paths[adj[s.get(i)].get(j)] += paths[s.get(i)];
        }
    }
    return paths[destination];
}
```

This code snippet initializes the number of paths at the source node to `1` and then iteratively updates the number of paths for each subsequent node based on the paths leading to it. The result gives the total number of paths from the source to the destination.

In working with such graphs, several key questions often arise: How many different paths exist between two nodes? What is the shortest or longest path between them? What is the minimum or maximum number of edges in a path? And which nodes are guaranteed to appear in every path from the source to the destination? Answering these questions involves leveraging the graph's structure and the dynamic programming techniques discussed, allowing for comprehensive analysis and optimization of paths within the graph.

