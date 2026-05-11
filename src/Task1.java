import java.util.*;

public class Task1 {

    // Helper class to store edge destinations and weights
    static class Edge {
        char destination;
        int weight;

        public Edge(char destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    static class Graph {

        // Adjacency List
        Map<Character, List<Edge>> adjList = new HashMap<>();

        // Add vertex
        public void add_vertex(char v) {
            adjList.putIfAbsent(v, new ArrayList<>());
        }

        // Add undirected weighted edge
        public void add_edge(char u, char v, int weight) {
            adjList.get(u).add(new Edge(v, weight));
            adjList.get(v).add(new Edge(u, weight));
        }

        // Print adjacency list
        public void printGraph() {

            System.out.println("--- Task 1: Graph Representation (Adjacency List) ---");

            for (char vertex : adjList.keySet()) {

                System.out.print(vertex + " -> ");

                List<Edge> edges = adjList.get(vertex);

                for (int i = 0; i < edges.size(); i++) {

                    System.out.print("(" + edges.get(i).destination + ", w:" + edges.get(i).weight + ")");

                    if (i < edges.size() - 1) {
                        System.out.print(", ");
                    }
                }

                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        Graph g = new Graph();

        char[] vertices = {'A', 'B', 'C', 'D', 'E'};

        for (char v : vertices) {
            g.add_vertex(v);
        }

        g.add_edge('B', 'A', 11);
        g.add_edge('C', 'B', 11);
        g.add_edge('D', 'A', 2);
        g.add_edge('E', 'A', 3);
        g.add_edge('C', 'E', 7);

        g.printGraph();
    }
}