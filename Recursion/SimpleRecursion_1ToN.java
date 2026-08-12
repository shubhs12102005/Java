// 1 To N natural numbers

package Recursion;
import java.util.Scanner;
public class SimpleRecursion_1ToN {
    static void Nnumbers(int n){
        if(n == 1){
            System.out.print(n);
            return;
        }
        Nnumbers(n-1);
        System.out.print(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        Nnumbers(n);
        sc.close();
        }
}
