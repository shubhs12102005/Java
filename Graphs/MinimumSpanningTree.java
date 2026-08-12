import java.util.*;

public class MinimumSpanningTree {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }

        @Override
        public String toString() {
            return "Edge{" + "src=" + src + ", dest=" + dest + ", wt=" + wt + '}';
        }
    }

    static void CreateGraph(ArrayList<Edge> graphs[]) {
        for (int i = 0; i < graphs.length; i++) {
            graphs[i] = new ArrayList<Edge>();
        }

        graphs[0].add(new Edge(0, 1, 10));
        graphs[0].add(new Edge(0, 2, 15));
        graphs[0].add(new Edge(0, 3, 30));

        graphs[1].add(new Edge(1, 0, 10));
        graphs[1].add(new Edge(1, 3, 40));

        graphs[2].add(new Edge(2, 0, 15));
        graphs[2].add(new Edge(2, 3, 50));

        graphs[0].add(new Edge(3, 0, 30));
        graphs[3].add(new Edge(3, 1, 40));
        graphs[3].add(new Edge(3, 2, 50));
    }

    public static class Pair implements Comparable<Pair> {
        int node;
        int cost;

        public Pair(int n, int c) {
            this.node = n;
            this.cost = c;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.cost - p2.cost;
        }
    }

    public static void PrimAlgo(ArrayList<Edge> graphs[], int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(); // It gives by default high priority(Sorting) to small value
        boolean[] vis = new boolean[V];
        ArrayList<Integer> arr = new ArrayList<>();
    
        int MstCount = 0;
        int count = 0;

        pq.add(new Pair(0, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();
            if (!vis[curr.node]) {
                vis[curr.node] = true;
                MstCount += curr.cost;
                arr.add(curr.node);

                for (int i = 0; i < graphs[curr.node].size(); i++) {
                    Edge e = graphs[curr.node].get(i);

                    if (!vis[e.dest]) {
                        pq.add(new Pair(e.dest, e.wt));
                    }
                }
                
            } else {
                count++;
            }
        }

        System.out.println("Total cost of MST: " + MstCount);
        System.out.println("Total count of MST: " + count);
        System.out.println(arr);
    }

    public static void main(String[] args) {
        int V = 4; // Fixed vertex count based on graph edges
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);
        PrimAlgo(graphs, V);
    }
}
