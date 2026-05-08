public class Main {

    public static void main(String[] args) {

        runGraph(10);
        runGraph(30);
        runGraph(100);
    }

    public static void runGraph(int size) {

        Graph g = new Graph();
        Vertex[] v = new Vertex[size];

        // create vertices
        for (int i = 0; i < size; i++) {
            v[i] = new Vertex(i + 1);
            g.addVertex(v[i]);
        }

        // create edges (simple chain)
        for (int i = 0; i < size - 1; i++) {
            g.addEdge(v[i], v[i + 1]);
        }

        System.out.println("\nGRAPH SIZE: " + size);

        // print only small graph
        if (size == 10) {
            System.out.println("\nGraph Structure:");
            g.printGraph();
        }

        // BFS
        System.out.println("\nBFS:");
        long bfsStart = System.nanoTime();
        g.bfs(v[0]);
        long bfsEnd = System.nanoTime();

        // DFS
        System.out.println("\n\nDFS:");
        long dfsStart = System.nanoTime();
        g.dfs(v[0]);
        long dfsEnd = System.nanoTime();

        System.out.println("\n\nBFS Time: " + (bfsEnd - bfsStart));
        System.out.println("DFS Time: " + (dfsEnd - dfsStart));
    }
}