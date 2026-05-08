public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();

        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);

        g.addVertex(v1);
        g.addVertex(v2);
        g.addVertex(v3);
        g.addVertex(v4);
        g.addVertex(v5);

        g.addEdge(v1, v2);
        g.addEdge(v1, v3);
        g.addEdge(v2, v4);
        g.addEdge(v3, v5);

        System.out.println("Graph:");
        g.printGraph();

        System.out.println("\nBFS:");
        g.bfs(v1);

        System.out.println("\nDFS:");
        g.dfs(v1);

        Experiment exp = new Experiment();

        System.out.println("\nBFS Time: " + exp.measureBFS(g, v1));
        System.out.println("DFS Time: " + exp.measureDFS(g, v1));

        /*System.out.println(v1);
        System.out.println(v2);*/

        /*Edge e = new Edge(v1, v2);
        System.out.println(e.source);
        System.out.println(e.destination);*/
    }
}