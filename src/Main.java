public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph = new WeightedGraph<>(true);

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");
        Vertex<String> e = new Vertex<>("E");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);
        graph.addVertex(e);

        graph.addEdge(a, b, 4);
        graph.addEdge(a, c, 2);
        graph.addEdge(b, d, 5);
        graph.addEdge(c, d, 1);
        graph.addEdge(d, e, 3);

        System.out.println("=== BFS ===");

        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(a);

        System.out.println("Path from A to E:");
        System.out.println(bfs.pathTo(e));


        System.out.println("\n=== Dijkstra ===");

        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(a);

        System.out.println("Shortest path from A to E:");
        System.out.println(dijkstra.pathTo(e));

        System.out.println("Distance from A to E:");
        System.out.println(dijkstra.distanceTo(e));
    }
}
