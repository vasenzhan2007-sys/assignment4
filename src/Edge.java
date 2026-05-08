public class Edge {

    private Vertex source;
    private Vertex destination;

    // Constructor
    public Edge(Vertex source, Vertex destination) {
        this.source = source;
        this.destination = destination;
    }

    // Getters
    public Vertex getSource() {
        return source;
    }

    public Vertex getDestination() {
        return destination;
    }

    // toString
    @Override
    public String toString() {
        return source + " -> " + destination;
    }
}