import java.util.*;

public class BFS {

    // Graph class using adjacency list
    static class Graph {
        private int vertices;
        private List<List<Integer>> adj;

        public Graph(int v) {
            this.vertices = v;
            adj = new ArrayList<>();
            for (int i = 0; i < v; i++) {
                adj.add(new ArrayList<>());
            }
        }

        // Add an edge 
        public void addEdge(int src, int dest) {
            adj.get(src).add(dest);
            adj.get(dest).add(src);
        }

        // BFS starting from a given node
        public void bfs(int startNode) {
            boolean[] visited = new boolean[vertices];
            Queue<Integer> queue = new LinkedList<>();

            // Start with the first node
            visited[startNode] = true;
            queue.offer(startNode);

            System.out.print("BFS Traversal: ");

            while (!queue.isEmpty()) {
                int current = queue.poll();
                System.out.print(current + " ");

                // Visit all unvisited neighbors
                for (int neighbor : adj.get(current)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);

        graph.bfs(0);
    }
}

