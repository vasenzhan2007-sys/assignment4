# Assignment 4: Graph Traversal and Performance Analysis System

**Student:** Yerkezhan Vassenzhan  
**Group:** IT-2504

# Objective

The purpose of this assignment was to implement graph traversal algorithms in Java using adjacency list representation, compare BFS and DFS traversal methods, and analyze their performance using execution time measurements.

# Part 1. Graph Structure Implementation

## Task 1. Vertex Class

**Description:**  
Created a `Vertex` class to represent graph vertices.

Each vertex contains:
- Vertex ID

Implemented:
- Constructor
- Getter
- toString()

**Screen:**  
![Task 1](screens/task1-1.png)

## Task 2. Edge Class

**Description:**  
Created an `Edge` class to represent graph edges.

Each edge contains:
- Source vertex
- Destination vertex

Implemented:
- Constructor
- Getters
- toString()

**Screen:**  
![Task 2](screens/task2-1.png)

## Task 3. Graph Class with Adjacency List

**Description:**  
Implemented graph structure using adjacency list representation.

Features:
- Add vertices
- Add edges
- Store neighbors
- Print graph structure

Adjacency list was chosen because it is memory efficient for sparse graphs.

**Screen:**  
![Task 3](screens/task3-1.jpg)

# Part 2. Graph Traversal Algorithms

## Task 4. Breadth-First Search (BFS)

**Description:**  
Implemented BFS traversal algorithm using Queue.

BFS visits vertices level by level and explores nearest neighbors first.

### Step-by-step:
1. Start from the first vertex
2. Add it to Queue
3. Visit neighbors
4. Continue until Queue becomes empty

### Use Cases:
- Shortest path search
- Network traversal
- Social media connections

### Time Complexity:
O(V + E)

(V = vertices, E = edges)

**Screen:**  
![Task 4-1](screens/task4-1.png)
![Task 4-2](screens/task4-2.png)
![Task 4-3](screens/task4-3.png)

## Task 5. Depth-First Search (DFS)

**Description:**  
Implemented DFS traversal algorithm using recursion.

DFS goes deep into the graph before backtracking.

### Step-by-step:
1. Visit current vertex
2. Move deeper to neighbor
3. Continue recursively
4. Backtrack when needed

### Use Cases:
- Path finding
- Cycle detection
- Recursive graph problems

### Time Complexity:
O(V + E)

**Screen:**  
![Task 5](screens/task5-1.png)
![Task 5](screens/task5-2.png)
![Task 5](screens/task5-3.png)

# Part 3. Performance Experiments

## Task 6. Execution Time Measurement

**Description:**  
Used `System.nanoTime()` to measure BFS and DFS execution time.

Tested graph sizes:
- Small graph (10 vertices)
- Medium graph (30 vertices)
- Large graph (100 vertices)

Compared:
- BFS execution time
- DFS execution time

## Experimental Results

| Graph Size   | BFS Time | DFS Time |
|--------------|----------|----------|
| 10 vertices  | 940600   | 260100   |
| 30 vertices  | 506200   | 480200   |
| 100 vertices | 2240300  | 1724800  |

## Observations
- Larger graphs increased traversal time
- BFS and DFS both showed complexity close to O(V + E)
- Traversal order depended on graph structure
- DFS recursion slightly affected performance

**Screen:**  
![Task 6 small](screens/smalll.jpg)
![Task 6 medium](screens/medium.png)
![Task 6 large](screens/large.png)

# Part 4. Analysis Questions

## How does graph size affect BFS and DFS performance?
As graph size increases, traversal time also increases because more vertices and edges must be visited.

## Which traversal is faster in your experiments?
DFS was slightly faster in some experiments, but both algorithms showed similar performance.

## Do results match the expected complexity O(V + E)?
Yes. Both BFS and DFS visited each vertex and edge once, which matches O(V + E).

## How does graph structure affect traversal order?
Traversal order depends on how vertices are connected inside the graph.

## When is BFS preferred over DFS?
BFS is preferred for shortest path problems and level-by-level traversal.

## What are the limitations of DFS?
DFS may use more recursion depth and does not guarantee the shortest path.

# Part 5. Screenshots

## Graph Structure
![Graph](screens/task3-1.jpg)

## BFS Traversal
![BFS 1](screens/task4-1.png)
![BFS 2](screens/task4-2.png)
![BFS 3](screens/task4-3.png)

## DFS Traversal
![DFS 1](screens/task5-1.png)
![DFS 2](screens/task5-2.png)
![DFS 3](screens/task5-3.png)

## Performance Results
![Performance 1](screens/task6-1.png)
![Performance 2](screens/task6-2.png)
![Performance 3](screens/task6-3.png)