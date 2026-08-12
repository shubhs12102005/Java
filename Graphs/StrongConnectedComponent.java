import java.util.*;

public class StrongConnectedComponent {
    // Edge class represents an edge in the graph
    static class Edge {
        int src;   // source vertex
        int dest;  // destination vertex

        // Constructor for the Edge class
        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Method to create a graph using adjacency list representation
    static void CreateGraph(ArrayList<Edge> graphs[]) {
        // Initialize each index of the graph array with an empty ArrayList
        for (int i = 0; i < graphs.length; i++) {
            graphs[i] = new ArrayList<Edge>();
        }

        // Add edges to the graph
        graphs[0].add(new Edge(0, 2));
        graphs[0].add(new Edge(0, 3));
        graphs[1].add(new Edge(1, 0));
        graphs[2].add(new Edge(2, 1));
        graphs[3].add(new Edge(3, 4));
    }

    // Method for topological sorting using Depth First Search (DFS)
    static void topo(ArrayList<Edge> graphs[], Stack<Integer> s, boolean[] vis, int curr) {
        vis[curr] = true;  // Mark the current node as visited

        // Visit all the adjacent vertices of the current node
        for (int i = 0; i < graphs[curr].size(); i++) {
            Edge e = graphs[curr].get(i);
            if (!vis[e.dest]) {
                topo(graphs, s, vis, e.dest);  // Recursive call for DFS
            }
        }
        s.push(curr);  // Push the current node to the stack after visiting all adjacent nodes
    }

    // DFS method for traversing the transposed graph
    static void dfs(ArrayList<Edge> transpose[], boolean[] vis, int curr) {
        vis[curr] = true;  // Mark the current node as visited
        System.out.print(curr + " ");  // Print the node as part of the strongly connected component

        // Visit all adjacent vertices of the current node in the transposed graph
        for (int i = 0; i < transpose[curr].size(); i++) {
            Edge e = transpose[curr].get(i);
            if (!vis[e.dest]) {
                dfs(transpose, vis, e.dest);  // Recursive DFS on unvisited nodes
            }
        }
    }

    // Kosaraju's algorithm to find all strongly connected components in the graph
    static void Kosaraju(ArrayList<Edge> graphs[], int V) {
        // Step 1: Perform a DFS on Topological sorting to get nodes in stack in their finishing order
        Stack<Integer> s = new Stack<>();
        boolean[] vis = new boolean[V];  

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                topo(graphs, s, vis, i);  // Fill the stack with nodes in topological order
            }
        }

        // Step 2: Transpose the graph (reverse all edges)
        ArrayList<Edge> transpose[] = new ArrayList[V];
        for (int i = 0; i < graphs.length; i++) {
            transpose[i] = new ArrayList<Edge>();
            vis[i] = false;  // Reset visited array for the next DFS
        }

        // Reverse all edges in the graph to create the transposed graph
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < graphs[i].size(); j++) {
                Edge e = graphs[i].get(j);
                transpose[e.dest].add(new Edge(e.dest, e.src));
            }
        }

        // Step 3: Perform DFS on the transposed graph in the order of nodes in the stack
        while (!s.isEmpty()) {
            int curr = s.pop();
            if (!vis[curr]) {
                dfs(transpose, vis, curr);  // DFS call on transposed graph for SCC
                System.out.println();  // New line after each strongly connected component
            }
        }
    }

    public static void main(String[] args) {
        int V = 5;  // Fixed number of vertices based on graph edges
        ArrayList<Edge> graphs[] = new ArrayList[V];  // Adjacency list representation of the graph
        CreateGraph(graphs);  // Initialize the graph with edges
        Kosaraju(graphs, V);  // Find and print all strongly connected components
    }
}
