import java.util.*;

public class Graph {

    private Map<Vertex, List<Vertex>> adjList = new LinkedHashMap<>();

    // add vertex
    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v, new ArrayList<>());
    }

    // add edge (directed graph)
    public void addEdge(Vertex source, Vertex destination) {
        adjList.get(source).add(destination);
    }

    // print graph
    public void printGraph() {
        for (Vertex v : adjList.keySet()) {
            System.out.print(v + " -> ");
            for (Vertex n : adjList.get(v)) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }

    // BFS (printing version)
    public void bfs(Vertex start) {

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex current = queue.poll();
            System.out.print(current + " ");

            for (Vertex n : adjList.get(current)) {
                if (!visited.contains(n)) {
                    visited.add(n);
                    queue.add(n);
                }
            }
        }
    }

    // DFS (printing version)
    public void dfs(Vertex start) {

        Set<Vertex> visited = new HashSet<>();
        dfsHelper(start, visited);
    }

    private void dfsHelper(Vertex current, Set<Vertex> visited) {

        visited.add(current);
        System.out.print(current + " ");

        for (Vertex n : adjList.get(current)) {
            if (!visited.contains(n)) {
                dfsHelper(n, visited);
            }
        }
    }

    // BFS for timing (no print)
    public void bfsMeasure(Vertex start) {

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex current = queue.poll();

            for (Vertex n : adjList.get(current)) {
                if (!visited.contains(n)) {
                    visited.add(n);
                    queue.add(n);
                }
            }
        }
    }

    // DFS for timing (no print)
    public void dfsMeasure(Vertex start) {
        Set<Vertex> visited = new HashSet<>();
        dfsMeasureHelper(start, visited);
    }

    private void dfsMeasureHelper(Vertex current, Set<Vertex> visited) {

        visited.add(current);

        for (Vertex n : adjList.get(current)) {
            if (!visited.contains(n)) {
                dfsMeasureHelper(n, visited);
            }
        }
    }
}