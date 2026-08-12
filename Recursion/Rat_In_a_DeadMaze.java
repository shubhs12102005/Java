package Recursion;

public class Rat_In_a_DeadMaze {
    
    static void printWays(int sr, int sc, int er, int ec,String s, int[][] maze){
        if(sr > er || sc > ec) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        } 
        if(maze[sr][sc] == 0) return;
        printWays(sr, sc + 1, er, ec,s+"R",maze);
        printWays(sr + 1, sc, er, ec,s+"D",maze);

    }


    public static void main(String[] args) {
        int row = 3;
        int column = 3;
        int[][] maze = {{1, 0, 1},
                        {1, 1, 1},
                        {0, 1, 1}};
        printWays(0,0,row-1,column-1,"",maze);
    }
}
