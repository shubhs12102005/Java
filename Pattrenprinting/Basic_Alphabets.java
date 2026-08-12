package Pattrenprinting;
import java.util.Scanner;
public class Basic_Alphabets {


    static void PrintingNum(int n){

    /*
         A
         A B
         A B C
         A B C D
                   */
       
        for(int i=1;i<=n;i++){
            int m = 64;
            for(int j=1;j<=i;j++){
              int d = m + j;
              char ch = (char)d;
              System.out.print(ch+ " ");
            }
           
            System.out.println();
        }
    }

    static void PrintingRevNum(int n){

     /*
         A B C D
         A B C 
         A B
         A  
                */

        int a = n;
        for(int i=1;i<=n;i++){
            int m = 64;
            for(int j=1;j<=a;j++){
                int d = m + j;
                char ch = (char)d;
                System.out.print(ch +" ");
            }
            a--;
            System.out.println();
        }
    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows: ");
        int n = sc.nextInt();

        PrintingNum(n);
        System.out.println();
        PrintingRevNum(n);
        sc.close();
     }

}
