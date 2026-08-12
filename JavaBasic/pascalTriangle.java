
import java.util.Scanner;

class pascalTriangle{


    static void printarray(int[][] pascal){
        int n = pascal.length;
         System.out.println("Pascal triangle: ");
         for(int i=0;i<pascal.length;i++){
            for(int k=n;k>=0;k--){
                System.out.print(" ");
            }
            n--;

            for(int j=0;j<pascal[i].length;j++){
                System.out.print(pascal[i][j]+ " ");
            }
            System.out.println();
         }

    }

    static int[][] pascal(){
        Scanner shubham = new Scanner(System.in);
         int n = shubham.nextInt();
         shubham.close();
        int pascal[][] = new int[n][];
       for(int i=0;i<n;i++){
        pascal[i] = new int[i+1];
        pascal[i][0] = pascal[i][i] = 1;
          for(int j=1;j<i;j++){
            pascal[i][j] = pascal[i-1][j] + pascal[i-1][j-1];
          }

       } 
          return pascal;
    }
    public static void main(String args[]) {
      System.out.print("Enter a size: ");

      int pascal[][] = pascal();
      printarray(pascal);
    }
}