import java.util.*;

public class Graph {

    private Map<Vertex, List<Vertex>> adjList = new LinkedHashMap<>();


    // Add vertex
    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v, new ArrayList<>());
    }


    // Add edge
    public void addEdge(Vertex source, Vertex destination) {
        adjList.get(source).add(destination);
    }


    // Print graph
    public void printGraph() {

        for (Vertex v : adjList.keySet()) {

            System.out.print(v + " -> ");

            for (Vertex n : adjList.get(v)) {
                System.out.print(n + " ");
            }

            System.out.println();
        }
    }


    // BFS traversal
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


    // DFS traversal
    public void dfs(Vertex start) {

        Set<Vertex> visited = new HashSet<>();

        dfsHelper(start, visited);
    }


    private void dfsHelper(Vertex current,
                           Set<Vertex> visited) {

        visited.add(current);

        System.out.print(current + " ");

        for (Vertex n : adjList.get(current)) {

            if (!visited.contains(n)) {

                dfsHelper(n, visited);

            }
        }
    }


    // BFS for measuring time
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


    // DFS for measuring time
    public void dfsMeasure(Vertex start) {

        Set<Vertex> visited = new HashSet<>();

        dfsMeasureHelper(start, visited);
    }


    private void dfsMeasureHelper(Vertex current,
                                  Set<Vertex> visited) {

        visited.add(current);

        for (Vertex n : adjList.get(current)) {

            if (!visited.contains(n)) {

                dfsMeasureHelper(n, visited);

            }
        }
    }


    // Dijkstra algorithm
    public void dijkstra(int start,
                         int[][] graph) {

        int n = graph.length;

        int[] distance = new int[n];
        boolean[] visited = new boolean[n];


        // Set all distances to infinity
        for (int i = 0; i < n; i++) {

            distance[i] = Integer.MAX_VALUE;

        }


        distance[start] = 0;


        for (int count = 0; count < n - 1; count++) {

            int minDistance = Integer.MAX_VALUE;
            int current = -1;


            // Find minimum distance vertex
            for (int i = 0; i < n; i++) {

                if (!visited[i]
                        && distance[i] < minDistance) {

                    minDistance = distance[i];
                    current = i;

                }
            }


            visited[current] = true;


            // Update distances
            for (int i = 0; i < n; i++) {

                if (!visited[i]
                        && graph[current][i] != 0
                        && distance[current] != Integer.MAX_VALUE
                        && distance[current]
                        + graph[current][i]
                        < distance[i]) {

                    distance[i] =
                            distance[current]
                                    + graph[current][i];
                }
            }
        }


        System.out.println("Shortest distances:");

        for (int i = 0; i < n; i++) {

            System.out.println(
                    start + " -> "
                            + i + " = "
                            + distance[i]
            );
        }
    }
}