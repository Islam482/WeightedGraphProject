import java.util.*;

public class WeightedGraph<V> {

    private boolean undirected;
    private Set<Vertex<V>> vertices;

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
        this.vertices = new HashSet<>();
    }

    public void addVertex(Vertex<V> vertex) {
        vertices.add(vertex);
    }

    public void addEdge(Vertex<V> source, Vertex<V> destination, double weight) {
        source.addAdjacentVertex(destination, weight);

        if (undirected) {
            destination.addAdjacentVertex(source, weight);
        }
    }

    public Set<Vertex<V>> getVertices() {
        return vertices;
    }
}