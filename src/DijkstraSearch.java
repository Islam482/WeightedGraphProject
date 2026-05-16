import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    private Map<Vertex<V>, Double> distances;

    public DijkstraSearch(Vertex<V> source) {
        super(source);
        distances = new HashMap<>();
        dijkstra(source);
    }

    private void dijkstra(Vertex<V> start) {
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(distances::get)
        );

        distances.put(start, 0.0);
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            if (marked.contains(current)) {
                continue;
            }

            marked.add(current);

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDistance = distances.get(current) + weight;

                if (!distances.containsKey(neighbor)
                        || newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);
                    edgeTo.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }
    }

    public double distanceTo(Vertex<V> vertex) {
        return distances.getOrDefault(vertex, Double.POSITIVE_INFINITY);
    }
}