package BackTraking;
public class Maze_4Direction {
    static void printWays(int sr, int sc, int er, int ec,String s, boolean[][] isVisited){
        if(sr < 0 || sc < 0) return;
        if(sr > er || sc > ec) return;
        if(isVisited[sr][sc] == true) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        } 
        isVisited[sr][sc] = true;
        printWays(sr, sc + 1, er, ec,s+"R",isVisited);
        printWays(sr + 1, sc, er, ec,s+"D",isVisited);
        printWays(sr, sc - 1, er, ec,s+"L",isVisited);
        printWays(sr - 1, sc, er, ec,s+"U",isVisited);

        //Backtracking
        isVisited[sr][sc] = false;

    }

    public static void main(String[] args) {
        int row = 3;
        int column = 3;
        boolean[][] isVisited = new boolean[row][column];
        printWays(0,0,row-1,column-1,"",isVisited);
    }
    
}
