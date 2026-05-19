import java.util.*;

public class WeightedGraph<V> {

    private final boolean undirected;
    private final Map<V, Vertex<V>> vertices = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);

        Vertex<V> sourceVertex = vertices.get(source);
        Vertex<V> destVertex = vertices.get(dest);

        sourceVertex.addAdjacentVertex(destVertex, weight);

        if (undirected) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public boolean hasVertex(V data) {
        return vertices.containsKey(data);
    }

    public List<V> adjacencyList(V data) {
        Vertex<V> vertex = vertices.get(data);

        List<V> list = new LinkedList<>();

        for (Vertex<V> v : vertex.getAdjacentVertices().keySet()) {
            list.add(v.getData());
        }

        return list;
    }

    public double getWeight(V source, V dest) {
        Vertex<V> sourceVertex = vertices.get(source);
        Vertex<V> destVertex = vertices.get(dest);

        return sourceVertex.getAdjacentVertices().get(destVertex);
    }
}