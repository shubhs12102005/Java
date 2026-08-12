// N To 1 natural numbers

package Recursion;
import java.util.Scanner;

public class Nto1_SimpleRecursion {
    
   static void Nnumbers(int n){
        if(n == 1){
            System.out.print(n);
            return;
        }
        System.out.print(n);
        Nnumbers(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        Nnumbers(n);
        sc.close();
        }
}


