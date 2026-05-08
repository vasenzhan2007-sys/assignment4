# Assignment 4: Graph Traversal and Performance Analysis System

**Student:** Yerkezhan Vassenzhan  
**Group:** IT-2504

# Objective

The purpose of this assignment was to implement graph traversal algorithms in Java using adjacency list representation, compare BFS and DFS algorithms, and analyze their performance using execution time measurements.

# Part 1. Graph Structure Implementation

## Task 1. Vertex Class

**Description:**  
Created a `Vertex` class to represent graph vertices.

Each vertex contains:
- Vertex ID

**Screen:**  
![Task 1](screens/task1.png)

## Task 2. Edge Class

**Description:**  
Created an `Edge` class to represent graph edges.

Each edge contains:
- Source vertex
- Destination vertex

**Screen:**  
![Task 2](screens/task2.png)

## Task 3. Graph Class with Adjacency List

**Description:**  
Implemented graph structure using adjacency list.

Features:
- Add vertices
- Add edges
- Print graph structure

**Screen:**  
![Task 3](screens/task3.png)

# Part 2. Graph Traversal Algorithms

## Task 4. Breadth-First Search (BFS)

**Description:**  
Implemented BFS traversal using Queue.

Algorithm:
- Visits vertices level by level
- Explores nearest neighbors first

**Time Complexity:**  
O(V + E)

**Screen:**  
![Task 4](screens/task4.png)

## Task 5. Depth-First Search (DFS)

**Description:**  
Implemented DFS traversal using recursion.

Algorithm:
- Goes deep before backtracking

**Time Complexity:**  
O(V + E)

**Screen:**  
![Task 5](screens/task5.png)

# Part 3. Performance Experiments

## Task 6. Execution Time Measurement

**Description:**  
Used `System.nanoTime()` to compare BFS and DFS execution time.

Tested graph sizes:
- Small graph (10 vertices)
- Medium graph (30 vertices)
- Large graph (100 vertices)

**Screen:**  
![Task 6](screens/task6.png)

# Part 4. Analysis

## BFS vs DFS
- BFS explores graph level by level
- DFS explores graph depth-first

## Observations
- BFS is useful for shortest path problems
- DFS is useful for deep traversal
- Traversal order depends on graph structure

# Part 5. Screenshots

## Graph Structure
![Graph](screens/task3.png)

## BFS Traversal
![BFS](screens/task4.png)

## DFS Traversal
![DFS](screens/task5.png)

## Performance Results
![Performance](screens/task6.png)