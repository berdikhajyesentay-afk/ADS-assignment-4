import java.util.*;

public class Task3 {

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

        // Add edge
        public void add_edge(char u, char v, int weight) {
            adjList.get(u).add(new Edge(v, weight));
            adjList.get(v).add(new Edge(u, weight));
        }

        // Priority Queue Node
        static class PQNode implements Comparable<PQNode> {

            char vertex;
            int distance;

            public PQNode(char vertex, int distance) {
                this.vertex = vertex;
                this.distance = distance;
            }

            @Override
            public int compareTo(PQNode other) {
                return Integer.compare(this.distance, other.distance);
            }
        }

        // Dijkstra Algorithm
        public void dijkstra(char start) {

            System.out.println("\n--- Task 3: Dijkstra's Shortest Path (Source: " + start + ") ---");

            PriorityQueue<PQNode> pq = new PriorityQueue<>();

            Map<Character, Integer> distances = new HashMap<>();

            Map<Character, Character> previous = new HashMap<>();

            // Initialize distances
            for (char vertex : adjList.keySet()) {
                distances.put(vertex, Integer.MAX_VALUE);
            }

            distances.put(start, 0);

            pq.add(new PQNode(start, 0));

            while (!pq.isEmpty()) {

                PQNode current = pq.poll();

                char u = current.vertex;

                // Skip outdated entries
                if (current.distance > distances.get(u)) {
                    continue;
                }

                for (Edge edge : adjList.get(u)) {

                    char v = edge.destination;

                    int newDist = distances.get(u) + edge.weight;

                    // Relaxation step
                    if (newDist < distances.get(v)) {

                        distances.put(v, newDist);

                        previous.put(v, u);

                        pq.add(new PQNode(v, newDist));
                    }
                }
            }

            // Print shortest paths
            for (char vertex : adjList.keySet()) {

                if (distances.get(vertex) == Integer.MAX_VALUE) {

                    System.out.println("Node " + vertex + ": Unreachable");

                    continue;
                }

                // Reconstruct path
                List<Character> path = new ArrayList<>();

                char curr = vertex;

                while (previous.containsKey(curr)) {

                    path.add(curr);

                    curr = previous.get(curr);
                }

                path.add(start);

                Collections.reverse(path);

                System.out.println(
                        "Path to " + vertex
                                + " | Distance: "
                                + distances.get(vertex)
                                + " | Sequence: "
                                + path
                );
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

        g.dijkstra('E');
    }
}