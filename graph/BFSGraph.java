package graph;

import java.util.*;

/**
 * Implementasi Graph menggunakan Adjacency List beserta traversal BFS.
 */
public class BFSGraph {
    private final Map<Integer, List<Integer>> adjList;

    public BFSGraph() {
        this.adjList = new HashMap<>();
    }

    /** Menambahkan vertex (simpul) baru ke dalam graph. */
    public void addVertex(int vertex) {
        adjList.putIfAbsent(vertex, new ArrayList<>());
    }

    /** Menambahkan edge (sisi) tak berarah antara dua vertex. */
    public void addEdge(int src, int dest) {
        adjList.putIfAbsent(src, new ArrayList<>());
        adjList.putIfAbsent(dest, new ArrayList<>());
        adjList.get(src).add(dest);
        adjList.get(dest).add(src);
    }

    /**
     * Melakukan traversal Breadth-First Search (BFS) dari simpul awal.
     * Time Complexity: O(V + E).
     */
    public List<Integer> bfs(int startVertex) {
        List<Integer> visitedOrder = new ArrayList<>();
        if (!adjList.containsKey(startVertex)) return visitedOrder;

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            visitedOrder.add(current);

            for (int neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return visitedOrder;
    }

    public void printGraph() {
        for (var entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}