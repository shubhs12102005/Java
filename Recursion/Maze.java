package Recursion;

public class Maze {

    static int TotalWaysOfMaze(int sr, int sc, int er, int ec){
        if(sr > er || sc > ec) return 0;
        if(sr == er && sc == ec) return 1;

        int DownWays = TotalWaysOfMaze(sr + 1, sc, er, ec);
        int RightWays = TotalWaysOfMaze(sr, sc + 1, er, ec);
        return DownWays + RightWays;
    }

    static void printWays(int sr, int sc, int er, int ec,String s){
        if(sr > er || sc > ec) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        } 

        printWays(sr + 1, sc, er, ec,s+"D");
        printWays(sr, sc + 1, er, ec,s+"R");
    }

    public static void main(String[] args) {
        int row = 3;
        int column = 3;
        int Totalcount = TotalWaysOfMaze(1,1,row,column);
        System.out.println(Totalcount);
        printWays(1,1,row,column,"");
    }
    
}
