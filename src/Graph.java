import java.util.*;

public class Graph {

    Map<Vertex, List<Vertex>> adjList = new HashMap<>();

    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(Vertex source, Vertex destination) {
        adjList.get(source).add(destination);
    }

    // Print graph
    public void printGraph() {

        for (Vertex v : adjList.keySet()) {

            System.out.print(v + " -> ");

            for (Vertex neighbor : adjList.get(v)) {
                System.out.print(neighbor + " ");
            }

            System.out.println();
        }
    }

    // BFS
    public void bfs(Vertex start) {

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex current = queue.poll();

            System.out.print(current + " ");

            for (Vertex neighbor : adjList.get(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.add(neighbor);

                }
            }
        }

        System.out.println();
    }

    // DFS
    public void dfs(Vertex start) {

        Set<Vertex> visited = new HashSet<>();

        dfsHelper(start, visited);

        System.out.println();
    }

    private void dfsHelper(Vertex current, Set<Vertex> visited) {

        visited.add(current);

        System.out.print(current + " ");

        for (Vertex neighbor : adjList.get(current)) {

            if (!visited.contains(neighbor)) {

                dfsHelper(neighbor, visited);

            }
        }
    }

    // BFS without printing (for time measurement)
    public void bfsMeasure(Vertex start) {

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex current = queue.poll();

            for (Vertex neighbor : adjList.get(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.add(neighbor);

                }
            }
        }
    }

    // DFS without printing (for time measurement)
    public void dfsMeasure(Vertex start) {

        Set<Vertex> visited = new HashSet<>();

        dfsMeasureHelper(start, visited);
    }

    private void dfsMeasureHelper(Vertex current, Set<Vertex> visited) {

        visited.add(current);

        for (Vertex neighbor : adjList.get(current)) {

            if (!visited.contains(neighbor)) {

                dfsMeasureHelper(neighbor, visited);

            }
        }
    }
}