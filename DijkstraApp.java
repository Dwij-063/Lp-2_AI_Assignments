import java.util.*;

// Dijkstra Algorithm
class DijkstraApp {

    public static void main(String[] args) {

        // Adjacency matrix representation of graph
        int[][] g = {
            {0, 1, 4, 0},
            {1, 0, 2, 6},
            {4, 2, 0, 3},
            {0, 6, 3, 0}
        };

        int n = 4;

        // Distance array
        int[] dist = new int[n];

        // Visited array
        boolean[] vis = new boolean[n];

        // Initialize distances
        Arrays.fill(dist, 999);

        // Source vertex = 0
        dist[0] = 0;

        // Dijkstra Algorithm
        for (int i = 0; i < n; i++) 
        {

            int u = -1;
            int min = 999;

            // Find minimum distance unvisited vertex
            for (int j = 0; j < n; j++) 
            {

                if (!vis[j] && dist[j] < min) 
                {
                    min = dist[j];
                    u = j;
                }
            }

            // Mark as visited
            vis[u] = true;

            // Update distances of adjacent vertices
            for (int v = 0; v < n; v++) {

                if (g[u][v] != 0 && dist[u] + g[u][v] < dist[v]) 
                {

                    dist[v] = dist[u] + g[u][v];
                }
            }
        }

        // Print shortest distances
        System.out.println("Shortest Distances:");

        for (int i = 0; i < n; i++) 
        {
            System.out.println("0 -> " + i + " = " + dist[i]);
        }
    }
}