import java.util.*;

public class ShortestPathAlgo {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Creating Graph
    static void CreateGraph(ArrayList<Edge> graphs[]) {
        for (int i = 0; i < graphs.length; i++) {
            graphs[i] = new ArrayList<Edge>();
        }

        graphs[0].add(new Edge(0, 1, 2));
        graphs[0].add(new Edge(0, 2, 4));

        graphs[1].add(new Edge(1, 2, 1));
        graphs[1].add(new Edge(1, 3, 7));

        graphs[2].add(new Edge(2, 4, 3));

        graphs[3].add(new Edge(3, 5, 1));

        graphs[4].add(new Edge(4, 3, 2));
        graphs[4].add(new Edge(4, 5, 5));

    }

    /*
     * Ballmen Ford Algorithm: It requires multiple for loops,
     * it runs at both cases (weight negative or positive)
     */
    public static void Ballmen(ArrayList<Edge> graphs[], int src, int V) {
        int[] dest = new int[V];

        for (int i = 0; i < dest.length; i++) {
            if (i != src) { // It means 0 will not executed but other ones executes
                dest[i] = Integer.MAX_VALUE;
            }
        }

        for (int k = 0; k < V - 1; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < graphs[i].size(); j++) {
                    Edge e = graphs[i].get(j);
                    int u = e.src;
                    int v = e.dest;

                    // Relaxation condition
                    if (dest[u] != Integer.MAX_VALUE && dest[u] + e.wt < dest[v]) {
                        dest[v] = dest[u] + e.wt;
                    }
                }
            }
        }

        for (int i = 0; i < dest.length; i++) {
            System.out.print(dest[i] + " ");
        }
    }

    /*
     * Dijkestra's Algorithm: In this we create exrea Pair class and Priotity Queue,
     * With BFS method.
     * it is suitable when weight are in positive number, but it not works properly
     * (when weight comes in negative number)
     */

    public static class Pair implements Comparable<Pair> { // Comparable interface to compare Pair each other
        int node;
        int dest;

        public Pair(int n, int d) {
            this.node = n;
            this.dest = d;
        }

        @Override
        public int compareTo(Pair p2) { // In comparable iterface, compareTo method is there that overriding
            return this.dest - p2.dest;
        }
    }

    public static void Dijkestra(ArrayList<Edge> graphs[], int src, int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int[] dest = new int[V];
        boolean[] vis = new boolean[V];

        for (int i = 0; i < dest.length; i++) {
            if (i != src) { // It means 0 will not executed but other ones executes
                dest[i] = Integer.MAX_VALUE;
            }
        }

        pq.add(new Pair(0, 0));
        while (!pq.isEmpty()) {
            Pair curr = pq.remove();
            if (!vis[curr.node]) {
                vis[curr.node] = true;

                for (int i = 0; i < graphs[curr.node].size(); i++) {
                    Edge e = graphs[curr.node].get(i);
                    int u = e.src;
                    int v = e.dest;

                    if (dest[u] + e.wt < dest[v]) { // Relaxation condition
                        dest[v] = dest[u] + e.wt;
                        pq.add(new Pair(v, dest[v]));
                    }
                }
            }
        }

        for (int i = 0; i < dest.length; i++) {
            System.out.print(dest[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);
        Dijkestra(graphs, 0, V);
        Ballmen(graphs, 0, V);

    }
}
