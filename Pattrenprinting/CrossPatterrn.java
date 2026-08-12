package Pattrenprinting;
import java.util.Scanner;
public class CrossPatterrn {
/*
    *   *
     * *
      *
     * *
    *   *     
    
             */

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows: ");
        int n = sc.nextInt();
        int a = n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i == j || j == a){
                System.out.print("*");
                }
                else
                System.out.print(" ");
            }
            a--;
            System.out.println();
        }
        sc.close();
    }
    
}
