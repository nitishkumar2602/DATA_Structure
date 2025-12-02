// //  import java.util.Scanner;

// // public class SimpleRabinKarp {

// //     static int d = 256;  // Number of characters in input alphabet

// //     public static void search(String text, String pattern, int q) {
// //         int m = pattern.length();
// //         int n = text.length();
// //         int p = 0;  // pattern hash
// //         int t = 0;  // text hash
// //         int h = 1;

// //         // Calculate h = (d^(m-1)) % q
// //         for (int i = 0; i < m - 1; i++)
// //             h = (h * d) % q;

// //         // Calculate initial hash values for pattern and first window of text
// //         for (int i = 0; i < m; i++) {
// //             p = (d * p + pattern.charAt(i)) % q;
// //             t = (d * t + text.charAt(i)) % q;
// //         }

// //         // Slide over text
// //         for (int i = 0; i <= n - m; i++) {
// //             if (p == t) {
// //                 // Check characters one by one
// //                 boolean match = true;
// //                 for (int j = 0; j < m; j++) {
// //                     if (text.charAt(i + j) != pattern.charAt(j)) {
// //                         match = false;
// //                         break;
// //                     }
// //                 }
// //                 if (match)
// //                     System.out.println("Pattern found at index: " + i);
// //             }

// //             // Calculate hash for next window
// //             if (i < n - m) {
// //                 t = (d * (t - text.charAt(i) * h) + text.charAt(i + m)) % q;
// //                 if (t < 0)
// //                     t += q;
// //             }
// //         }
// //     }

// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         System.out.print("Enter text: ");
// //         String text = sc.nextLine();
// //         System.out.print("Enter pattern: ");
// //         String pattern = sc.nextLine();

// //         int prime = 101;  // prime number for hashing
// //         search(text, pattern, prime);
// //         sc.close();
// //     }
// // }
// public class PrimAlgorithm {

//     // Find vertex with minimum key value from set of vertices not yet included in MST
//     static int minKey(int[] key, boolean[] mstSet, int V) {
//         int min = Integer.MAX_VALUE, minIndex = -1;

//         for (int v = 0; v < V; v++) {
//             if (!mstSet[v] && key[v] < min) {
//                 min = key[v];
//                 minIndex = v;
//             }
//         }

//         return minIndex;
//     }

//     // Function to print the constructed MST stored in parent[]
//     static void printMST(int[] parent, int[][] graph, int V) {
//         System.out.println("Edge \tWeight");
//         for (int i = 1; i < V; i++)
//             System.out.println(parent[i] + " - " + i + "\t" + graph[i][parent[i]]);
//     }

//     // Function to construct MST using Prim's algorithm
//     static void primMST(int[][] graph, int V) {
//         int[] parent = new int[V]; // Array to store MST
//         int[] key = new int[V];    // Key values to pick minimum weight edge
//         boolean[] mstSet = new boolean[V]; // To represent set of vertices included in MST

//         // Initialize keys as infinite
//         for (int i = 0; i < V; i++) {
//             key[i] = Integer.MAX_VALUE;
//             mstSet[i] = false;
//         }

//         // Start from first vertex
//         key[0] = 0;     
//         parent[0] = -1; // First node is root of MST

//         for (int count = 0; count < V - 1; count++) {
//             int u = minKey(key, mstSet, V); // Pick vertex with min key value
//             mstSet[u] = true;               // Include vertex in MST

//             // Update key and parent for adjacent vertices of picked vertex
//             for (int v = 0; v < V; v++) {
//                 if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
//                     parent[v] = u;
//                     key[v] = graph[u][v];
//                 }
//             }
//         }

//         printMST(parent, graph, V);
//     }

//     public static void main(String[] args) {
//         int V = 5;
//         int[][] graph = {
//             {0, 2, 0, 6, 0},
//             {2, 0, 3, 8, 5},
//             {0, 3, 0, 0, 7},
//             {6, 8, 0, 0, 9},
//             {0, 5, 7, 9, 0}
//         };

//         primMST(graph, V);
//     }
// }
import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class KruskalAlgorithm {
    static int V = 4; // Number of vertices

    // Find set of an element i (uses path compression technique)
    static int find(int[] parent, int i) {
        if (parent[i] != i)
            parent[i] = find(parent, parent[i]);
        return parent[i];
    }

    // Union of two sets x and y (uses union by rank)
    static void union(int[] parent, int[] rank, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);

        if (rank[xroot] < rank[yroot])
            parent[xroot] = yroot;
        else if (rank[xroot] > rank[yroot])
            parent[yroot] = xroot;
        else {
            parent[yroot] = xroot;
            rank[xroot]++;
        }
    }

    public static void main(String[] args) {
        Edge[] edges = new Edge[5];
        edges[0] = new Edge(0, 1, 10);
        edges[1] = new Edge(0, 2, 6);
        edges[2] = new Edge(0, 3, 5);
        edges[3] = new Edge(1, 3, 15);
        edges[4] = new Edge(2, 3, 4);

        Arrays.sort(edges); // Sort edges by weight

        int[] parent = new int[V];
        int[] rank = new int[V];

        // Initially, each vertex is in its own set
        for (int i = 0; i < V; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        System.out.println("Edge \tWeight");

        int e = 0; // Number of edges included in MST
        int i = 0; // Index for sorted edges

        while (e < V - 1 && i < edges.length) {
            Edge nextEdge = edges[i++];

            int x = find(parent, nextEdge.src);
            int y = find(parent, nextEdge.dest);

            // If including this edge does not cause cycle, include it in MST
            if (x != y) {
                System.out.println(nextEdge.src + " - " + nextEdge.dest + "\t" + nextEdge.weight);
                union(parent, rank, x, y);
                e++;
            }
        }
    }
}
