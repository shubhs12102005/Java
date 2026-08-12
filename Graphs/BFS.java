import java.util.*;

public class BFS {
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    static void CreateGraph(ArrayList<Edge> graphs[]) {
        for (int i = 0; i < graphs.length; i++) {
            graphs[i] = new ArrayList<Edge>();
        }

        graphs[0].add(new Edge(0, 1));
        graphs[0].add(new Edge(0, 2));

        graphs[1].add(new Edge(1, 0));
        graphs[1].add(new Edge(1, 3));

        graphs[2].add(new Edge(2, 0));
        graphs[2].add(new Edge(2, 4));

        graphs[3].add(new Edge(3, 1));
        graphs[3].add(new Edge(3, 4));
        graphs[3].add(new Edge(3, 5));

        graphs[4].add(new Edge(4, 2));
        graphs[4].add(new Edge(4, 3));
        graphs[4].add(new Edge(4, 5));

        graphs[5].add(new Edge(5, 3));
        graphs[5].add(new Edge(5, 4));
        graphs[5].add(new Edge(5, 6));

        graphs[6].add(new Edge(6, 5));

        /*
         * It look like this:
         * 
         * 1 --- 3
         * / | \
         * 0 | 5 --- 6
         * \ | /
         * 2 --- 4
         * 
         */

    }

    public static void BFS(ArrayList<Edge> graphs[], int V, boolean vis[], int start) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!vis[curr]) {
                System.out.println(curr + " ");
                vis[curr] = true;

                for (int i = 0; i < graphs[curr].size(); i++) {
                    Edge e = graphs[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 7;
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);
        boolean vis[] = new boolean[V];
        for (int i = 0; i < V; i++) {
            BFS(graphs, V, vis, i);
        }
    }

}