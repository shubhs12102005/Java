 import java.util.*;
public class TopologicalSorting {
     static class Edge{
        int src;
        int dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }

    static void CreateGraph(ArrayList<Edge> graphs[]){
        for(int i=0;i<graphs.length;i++){
            graphs[i] = new ArrayList<Edge>();
        }

        graphs[2].add(new Edge(2, 3));

        graphs[3].add(new Edge(3, 1));

        graphs[4].add(new Edge(4, 0));
        graphs[4].add(new Edge(4, 1));

        graphs[5].add(new Edge(5, 0));
        graphs[5].add(new Edge(5, 2));

        /*  It look like this:

            5 ---> 2 --> 3
           /             |
         0               |
          \              |
           4 ----------> 1
         */

    }

    public static void toposort(ArrayList<Edge> graphs[], int curr, boolean vis[], Stack<Integer> stack){
        vis[curr] = true;

        for(int i=0;i<graphs[curr].size();i++){
            Edge e = graphs[curr].get(i);
            if(!vis[e.dest]){
                toposort(graphs, e.dest, vis, stack);
            }
        }
        stack.push(curr);
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);
        boolean vis[] = new boolean[V];
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<V;i++){
            if(vis[i] == false){
            toposort(graphs, i, vis, stack);
            }
        }

        while(!stack.isEmpty()){
            System.out.print(stack.pop()+ " ");
        }
    }
}
