package BackTraking;

public class Rat_In_a_DeadMaze_4Direction {

    // Method 1: With extra array
    static void printWays(int sr, int sc, int er, int ec,String s,int[][] maze, boolean[][] isVisited){
        if(sr < 0 || sc < 0) return;
        if(sr > er || sc > ec) return;
        if(isVisited[sr][sc] == true) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        } 
        if(maze[sr][sc] == 0) return;
        isVisited[sr][sc] = true;
        printWays(sr, sc + 1, er, ec,s+"R",maze,isVisited);
        printWays(sr + 1, sc, er, ec,s+"D",maze,isVisited);
        printWays(sr, sc - 1, er, ec,s+"L",maze,isVisited);
        printWays(sr - 1, sc, er, ec,s+"U",maze,isVisited);

        //BackTracking
        isVisited[sr][sc] = false;

    }

    // Method 2: Without extra array
    static void printWays2(int sr, int sc, int er, int ec,String s,int[][] maze){
        if(sr < 0 || sc < 0) return;
        if(sr > er || sc > ec) return;
        if(maze[sr][sc] == -1) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        } 
        if(maze[sr][sc] == 0) return;
        maze[sr][sc] = -1;
        printWays2(sr, sc + 1, er, ec,s+"R",maze);
        printWays2(sr + 1, sc, er, ec,s+"D",maze);
        printWays2(sr, sc - 1, er, ec,s+"L",maze);
        printWays2(sr - 1, sc, er, ec,s+"U",maze);

        //BackTracking
       maze[sr][sc] = 1;

    }


    public static void main(String[] args) {
        int row = 3;
        int column = 4;
        int[][] maze = {{1, 0, 1, 1},
                        {1, 1, 1, 1},
                        {1, 1, 0, 1}};
        boolean[][] isVisited = new boolean[row][column];
        printWays(0,0,row-1,column-1,"",maze,isVisited);
        printWays2(0,0,row-1,column-1,"",maze);
    }
    
}


