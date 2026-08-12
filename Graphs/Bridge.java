import java.util.*;

public class Bridge {

    // Class to represent an edge in the graph
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Function to create a graph using adjacency lists
    // Takes an array of ArrayLists where each list represents edges connected to a vertex
    static void CreateGraph(ArrayList<Edge> graphs[]) {
        // Initialize each vertex's list of edges
        for (int i = 0; i < graphs.length; i++) {
            graphs[i] = new ArrayList<Edge>();
        }

        // Adding edges to each vertex to build the graph structure
        graphs[0].add(new Edge(0, 1));
        graphs[0].add(new Edge(0, 2));
        graphs[0].add(new Edge(0, 3));

        graphs[1].add(new Edge(1, 0));
        graphs[1].add(new Edge(1, 2));

        graphs[2].add(new Edge(2, 0));
        graphs[2].add(new Edge(2, 1));

        graphs[3].add(new Edge(3, 0));
        graphs[3].add(new Edge(3, 4));
        graphs[3].add(new Edge(3, 5));

        graphs[4].add(new Edge(4, 3));
        graphs[4].add(new Edge(4, 5));

        graphs[5].add(new Edge(5, 3));
        graphs[5].add(new Edge(5, 4));
    }

    // Depth-first search (DFS) function to find bridges
    static void dfs(ArrayList<Edge> graphs[], int dt[], int low[], boolean[] vis, int curr, int par, int time) {
        vis[curr] = true;             // Mark current node as visited
        dt[curr] = low[curr] = ++time; // Initialize discovery and low time

        // Traverse all adjacent nodes of current node
        for (int i = 0; i < graphs[curr].size(); i++) {
            Edge e = graphs[curr].get(i);

            if (par == e.dest) continue; // If parent node, skip to avoid backward edge

            if (!vis[e.dest]) { // If the destination node is not visited
                dfs(graphs, dt, low, vis, e.dest, curr, time);
                
                // Update low-link value of the current node
                low[curr] = Math.min(low[curr], low[e.dest]);

                // Check if the current edge is a bridge
                if (dt[curr] < low[e.dest]) {
                    System.out.println("Bridge is: " + curr + "--->" + e.dest);
                }
            } else { // If destination node has been visited
                // Update low-link value to ensure backtracking works correctly
                low[curr] = Math.min(low[curr], dt[e.dest]);
            }
        }
    }

    // Function to find all bridges in the graph
    public static void getBridge(ArrayList<Edge> graphs[], int V) {
        int dt[] = new int[V];       // Array to store discovery times of visited vertices
        int low[] = new int[V];      // Array to store the lowest discovery time reachable
        boolean[] vis = new boolean[V]; // Array to mark visited vertices
        int time = 0;                // Initial time for discovery time tracking

        // Loop through each vertex to handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) { // If vertex is unvisited, call dfs to explore the component
                dfs(graphs, dt, low, vis, i, -1, time);
            }
        }
    }

    public static void main(String[] args) {
        int V = 6; // Total number of vertices in the graph
        ArrayList<Edge> graphs[] = new ArrayList[V]; // Array of ArrayLists to store graph
        CreateGraph(graphs); // Initialize the graph with edges
        getBridge(graphs, V); // Find and print all bridges in the graph
    }
}
