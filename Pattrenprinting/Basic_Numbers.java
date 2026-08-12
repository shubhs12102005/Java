package Pattrenprinting;
import java.util.Scanner;
public class Basic_Numbers {

    static void PrintingNum(int n){

         /*
         1
         1 2
         1 2 3
         1 2 3 4
                   */
       
        for(int i=1;i<=n;i++){
            int m = 1;
            for(int j=1;j<=i;j++){
                System.out.print(m+" ");
                m++;
            }
           
            System.out.println();
        }
    }

    static void PrintingRevNum(int n){

     /*
        1 2 3 4
        1 2 3
        1 2
        1
                */
        int a = n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=a;j++){
                System.out.print(j +" ");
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
