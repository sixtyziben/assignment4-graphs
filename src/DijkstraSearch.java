import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    private Map<V, Double> distTo;

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);

        distTo = new HashMap<>();

        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, V source) {

        PriorityQueue<V> pq =
                new PriorityQueue<>(Comparator.comparingDouble(distTo::get));

        for (V v : graph.adjacencyList(source)) {
            distTo.put(v, Double.MAX_VALUE);
        }

        distTo.put(source, 0.0);
        pq.add(source);

        while (!pq.isEmpty()) {

            V current = pq.poll();

            marked.add(current);

            for (V neighbor : graph.adjacencyList(current)) {

                double newDist =
                        distTo.get(current) + graph.getWeight(current, neighbor);

                if (!distTo.containsKey(neighbor)
                        || newDist < distTo.get(neighbor)) {

                    distTo.put(neighbor, newDist);

                    edgeTo.put(neighbor, current);

                    pq.add(neighbor);
                }
            }
        }
    }

    public double distanceTo(V vertex) {
        return distTo.getOrDefault(vertex, Double.MAX_VALUE);
    }
}