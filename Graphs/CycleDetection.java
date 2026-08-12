import java.util.*;

public class CycleDetection {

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

        graphs[0].add(new Edge(0, 2));

        graphs[1].add(new Edge(1, 0));

        graphs[2].add(new Edge(2, 3));

        graphs[3].add(new Edge(3, 0));

        /*
         * It look like this:
         * 
         * ------- 0
         * / | \ -----> This creates cycle
         * 1 | 3
         * | /
         * 2
         * 
         */

    }

    // Method 1: it is done with the help of Stack
    public static boolean CycleDetec(ArrayList<Edge> graphs[], int curr, boolean vis[], boolean[] recStack) {
        vis[curr] = true;
        recStack[curr] = true;

        for (int i = 0; i < graphs[curr].size(); i++) {
            Edge e = graphs[curr].get(i);
            if (recStack[e.dest]) { // It means cycle is there then return true
                return true;
            } else if (!vis[e.dest]) { // It means e.dest is false then call it
                if (CycleDetec(graphs, e.dest, vis, recStack)) {
                    return true;
                }

            }
        }
        recStack[curr] = false; // After every for loop curr will removed from stack
        return false;
    }

    // Method 2: It is with the help of Parent variable
    static boolean CycleDetec2(ArrayList<Edge> graphs[], int curr, boolean[] vis, int par) {
        vis[curr] = true;

        for (int i = 0; i < graphs[curr].size(); i++) {
            Edge e = graphs[curr].get(i);

            // This condition means e.dest is visted but that is not child of this parent
            if (vis[e.dest] == true && par != e.dest)
                return true;

            if (!vis[e.dest]) {
                if (CycleDetec2(graphs, e.dest, vis, curr)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int V = 7;
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);

        boolean vis[] = new boolean[V];
        boolean recStack[] = new boolean[V];
        for (int i = 0; i < V; i++) {
            // boolean isCycle = CycleDetec(graphs, 0, vis, recStack);
            boolean isCycle = CycleDetec2(graphs, i, vis, -1);
            if (isCycle) {
                System.out.print(isCycle);
                break;
            } else {
                System.err.println(isCycle);
                break;
            }
        }

    }
}
