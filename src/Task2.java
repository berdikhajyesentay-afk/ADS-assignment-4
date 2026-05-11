import java.util.*;

public class Task2 {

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

        // DFS Traversal
        public void dfs(char start) {

            System.out.println("\n--- Task 2: DFS Traversal (Start: " + start + ") ---");

            Set<Character> visited = new LinkedHashSet<>();

            dfsRecursive(start, visited);

            System.out.println("DFS Traversal Order: " + visited);
        }

        private void dfsRecursive(char current, Set<Character> visited) {

            visited.add(current);

            for (Edge edge : adjList.get(current)) {

                if (!visited.contains(edge.destination)) {

                    dfsRecursive(edge.destination, visited);
                }
            }
        }

        // BFS Traversal
        public void bfs(char start) {

            System.out.println("\n--- Task 2: BFS Traversal (Start: " + start + ") ---");

            Set<Character> visited = new LinkedHashSet<>();

            Queue<Character> queue = new LinkedList<>();

            List<Character> traversalOrder = new ArrayList<>();

            queue.add(start);

            visited.add(start);

            while (!queue.isEmpty()) {

                char current = queue.poll();

                traversalOrder.add(current);

                for (Edge edge : adjList.get(current)) {

                    if (!visited.contains(edge.destination)) {

                        visited.add(edge.destination);

                        queue.add(edge.destination);
                    }
                }
            }

            System.out.println("BFS Traversal Order: " + traversalOrder);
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

        g.dfs('A');

        g.bfs('A');
    }
}