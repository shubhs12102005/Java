import java.util.*;
public class AnticularPoint {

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

        graphs[4].add(new Edge(4, 3));
    }

    // Depth-first search (DFS) function to find articulation points
    static void dfs(ArrayList<Edge> graphs[], boolean[] ap, int dt[], int low[], boolean[] vis, int curr, int par, int time) {
        vis[curr] = true;             // Mark current node as visited
        dt[curr] = low[curr] = ++time; // Initialize discovery and low time for current node
        int children = 0;             // Track the number of child nodes for the current node

        // Traverse all adjacent nodes of current node
        for (int i = 0; i < graphs[curr].size(); i++) {
            Edge e = graphs[curr].get(i);
            int neigh = e.dest;

            if (par == neigh) continue; // Skip the parent node to avoid counting back edge
            else if (vis[neigh]) {
                // Update low-link value if an ancestor is found (back edge)
                low[curr] = Math.min(low[curr], dt[neigh]);
            } else {
                // If the destination node is not visited, recursively call DFS
                dfs(graphs, ap, dt, low, vis, neigh, curr, time);

                // Update low-link value of the current node based on child
                low[curr] = Math.min(low[curr], low[neigh]);

                // Check if the current node is an articulation point (not root)
                if (dt[curr] < low[neigh] && par != -1) {
                    ap[curr] = true; // Mark the current node as an articulation point
                }
                children++;
            }
        }
        
        // Special case for root: if it has more than one child, mark it as articulation point
        if (par == -1 && children > 1) {
            ap[curr] = true;
        }
    }

    // Function to find and print all articulation points in the graph
    public static void AnticularP(ArrayList<Edge> graphs[], int V) {
        int dt[] = new int[V];       // Array to store discovery times of visited vertices
        int low[] = new int[V];      // Array to store the lowest discovery time reachable
        boolean[] vis = new boolean[V]; // Array to mark visited vertices
        boolean[] ap = new boolean[V];  // Array to mark articulation points
        int time = 0;                // Initial time for discovery time tracking

        // Loop through each vertex to handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) { // If vertex is unvisited, call DFS to explore the component
                dfs(graphs, ap, dt, low, vis, i, -1, time);
            }
        }

        // Print all articulation points
        for (int i = 0; i < ap.length; i++) {
            if (ap[i]) {
                System.out.println("Articulation Point: " + i);
            }
        }
    }

    public static void main(String[] args) {
        int V = 5; 
        ArrayList<Edge> graphs[] = new ArrayList[V]; 
        CreateGraph(graphs); 
        AnticularP(graphs, V);
    }
}
