# Assignment 4: Graph Traversal and Shortest Path Algorithms

**Student:** Yerkezhan Vassenzhan  
**Group:** IT-2504

## Objective

The purpose of this assignment was to implement graph data structures and graph traversal algorithms in Java. The project includes Breadth-First Search (BFS), Depth-First Search (DFS), performance analysis, and Dijkstra’s shortest path algorithm.

# Part 1. Graph Structure

## Task 1. Create Graph Using Adjacency List

**Description:**  
Created graph representation using adjacency list structure.

Implemented:

- Vertex class
- Edge class
- Graph class
- Add vertices
- Add edges
- Print graph structure

Graph stores relationships between connected vertices.

**Screen:**  
![Task 1](screens/taskk1.jpg)

# Part 2. Graph Traversal Algorithms

## Task 2. Breadth First Search (BFS)

**Description:**

Implemented BFS traversal using:

- Queue
- LinkedList
- HashSet for visited vertices

BFS visits graph level by level.

Time Complexity:

```text
O(V + E)
```

Where:

- V = Vertices
- E = Edges

**Screen:**  
![Task 2](screens/taskk2.jpg)

## Task 3. Depth First Search (DFS)

**Description:**

Implemented DFS traversal using:

- Recursion
- HashSet for visited vertices

DFS explores vertices deeply before backtracking.

Time Complexity:

```text
O(V + E)
```

**Screen:**  
![Task 3](screens/taskk3.jpg)

# Part 3. Performance Analysis

## Task 4. Small Graph (10 vertices)

**Description:**

Generated graph with 10 vertices and measured:

- BFS execution time
- DFS execution time

**Screen:**  
![Task 4](screens/smalll.jpg)

## Task 5. Medium Graph (30 vertices)

**Description:**

Generated graph with 30 vertices and measured:

- BFS execution time
- DFS execution time

**Screen:**  
![Task 5](screens/medium.png)

## Task 6. Large Graph (100 vertices)

**Description:**

Generated graph with 100 vertices and measured:

- BFS execution time
- DFS execution time

**Screen:**  
![Task 6](screens/large.png)

# Part 4. Analysis Questions

## How does graph size affect BFS and DFS performance?

As graph size increases, execution time also increases because more vertices and edges must be visited.

## Which traversal was faster in the experiments?

DFS was slightly faster in some runs because recursion directly follows connected paths without managing a queue.

## Do results match expected complexity O(V+E)?

Yes. Both algorithms show behavior consistent with O(V+E).

## How does graph structure affect traversal order?

Traversal order depends on how vertices are connected inside the graph.

Different connections can produce different outputs.

## When is BFS preferred over DFS?

BFS is preferred:

- Finding the shortest paths
- Searching nearest nodes
- Level-order traversal

## What are limitations of DFS?

DFS:

- Does not guarantee the shortest path
- May use deep recursion
- Can consume more memory for large recursion depth

# Part 5. Bonus Task — Dijkstra Algorithm

## Task 7. Shortest Path Using Dijkstra

**Description:**

Extended graph implementation to support weighted edges.

Added:

- Weight field in Edge class
- Weighted graph representation
- Dijkstra algorithm implementation

Algorithm process:

1. Start from selected vertex
2. Set starting distance = 0
3. Set all other distances = infinity
4. Find minimum distance vertex
5. Update distances
6. Repeat until all vertices are processed

Time Complexity:

```text
O(V²)
```

**Screen:**  
![Task 7](screens/task7.jpg)

## Example Output

```text
Shortest distances:

0 -> 0 = 0
0 -> 1 = 3
0 -> 2 = 2
0 -> 3 = 8
0 -> 4 = 10
```

# Screenshots

### Graph Structure
![Graph](screens/taskk1.jpg)

### BFS Traversal
![BFS](screens/taskk2.jpg)

### DFS Traversal
![DFS](screens/taskk3.jpg)

### Performance Results
![Performance](screens/large.png)

### Dijkstra Output
![Dijkstra](screens/task7.jpg)