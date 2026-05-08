public class Vertex {

    private int id;

    // Constructor
    public Vertex(int id) {
        this.id = id;
    }

    // Getter
    public int getId() {
        return id;
    }

    // toString
    @Override
    public String toString() {
        return String.valueOf(id);
    }
}