import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(UnweightedGraph<V> graph, V source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(UnweightedGraph<V> graph, V current) {
        Queue<V> queue = new LinkedList<>();

        marked.add(current);
        queue.add(current);

        while (!queue.isEmpty()) {
            V v = queue.poll();

            for (V vertex : graph.adjacencyList(v)) {
                if (!marked.contains(vertex)) {
                    marked.add(vertex);
                    edgeTo.put(vertex, v);
                    queue.add(vertex);
                }
            }
        }
    }
}