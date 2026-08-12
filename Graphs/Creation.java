import java.util.*;
public class Creation{
     static class Edge{
        int src;
        int dest;
        int weight;

        public Edge(int s, int d, int w){
            this.src = s;
            this.dest = d;
            this.weight = w;
        }
    }

    static void CreateGraph(ArrayList<Edge> graphs[]){
        for(int i=0;i<graphs.length;i++){
            graphs[i] = new ArrayList<Edge>();
        }

        graphs[0].add(new Edge(0, 2, 5));

        graphs[1].add(new Edge(1, 2, 7));
        graphs[1].add(new Edge(1, 3, 10));

        graphs[2].add(new Edge(2, 0, 9));
        graphs[2].add(new Edge(2, 1, 0));
        graphs[2].add(new Edge(2, 3, 10));

        graphs[3].add(new Edge(3, 1, -1));
        graphs[3].add(new Edge(3, 2, 8));


    }

    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graphs[] = new ArrayList[V];
        CreateGraph(graphs);

        for(int i=0;i<graphs[2].size();i++){
            Edge e = graphs[2].get(i);
            System.out.println(e.dest+","+ e.weight);
        }
    }
}