public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();

        // create vertices
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);

        // add vertices
        g.addVertex(v1);
        g.addVertex(v2);
        g.addVertex(v3);
        g.addVertex(v4);
        g.addVertex(v5);

        // add edges
        g.addEdge(v1, v2);
        g.addEdge(v1, v3);
        g.addEdge(v2, v4);
        g.addEdge(v3, v5);

        // print graph
        System.out.println("Graph Structure:");
        g.printGraph();

        // BFS
        System.out.println("\nBFS:");
        g.bfs(v1);

        // DFS
        System.out.println("\n\nDFS:");
        g.dfs(v1);

        // performance test
        long start = System.nanoTime();
        g.bfsMeasure(v1);
        long end = System.nanoTime();

        System.out.println("\n\nBFS Time: " + (end - start));

        start = System.nanoTime();
        g.dfsMeasure(v1);
        end = System.nanoTime();

        System.out.println("DFS Time: " + (end - start));


        // BONUS — Dijkstra
        int[][] weightedGraph = {

                {0,4,2,0,0},
                {4,0,1,5,0},
                {2,1,0,8,10},
                {0,5,8,0,2},
                {0,0,10,2,0}
        };

        System.out.println("\n");
        g.dijkstra(0, weightedGraph);

    }
}