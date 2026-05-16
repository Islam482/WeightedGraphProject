import java.util.*;

public abstract class Search<V> {

    protected Map<Vertex<V>, Vertex<V>> edgeTo;
    protected Set<Vertex<V>> marked;
    protected Vertex<V> source;

    public Search(Vertex<V> source) {
        this.source = source;
        this.edgeTo = new HashMap<>();
        this.marked = new HashSet<>();
    }

    public boolean hasPathTo(Vertex<V> vertex) {
        return marked.contains(vertex);
    }

    public List<Vertex<V>> pathTo(Vertex<V> vertex) {
        if (!hasPathTo(vertex)) {
            return null;
        }

        LinkedList<Vertex<V>> path = new LinkedList<>();

        for (Vertex<V> x = vertex; x != source; x = edgeTo.get(x)) {
            path.addFirst(x);
        }

        path.addFirst(source);
        return path;
    }
}