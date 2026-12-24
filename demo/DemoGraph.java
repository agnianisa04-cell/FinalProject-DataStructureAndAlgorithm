package demo;

import graph.BFSGraph;

public class DemoGraph {
    public static void main(String[] args) {
        BFSGraph graph = new BFSGraph();

        System.out.println("=== Testing UndirectedGraph ===");
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);

        System.out.println("Adjacency List:");
        graph.printGraph();

        System.out.println("Hasil BFS dari vertex 0: " + graph.bfs(0));
    }
}