public class Experiment {

    public long measureBFS(Graph g, Vertex start) {

        long startTime = System.nanoTime();

        g.bfsMeasure(start);

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public long measureDFS(Graph g, Vertex start) {

        long startTime = System.nanoTime();

        g.dfsMeasure(start);

        long endTime = System.nanoTime();

        return endTime - startTime;
    }
}