package Recursion;
import java.util.Scanner;
public class Armstrong {

    static int arm(int n){
         if(n >=1 && n<= 9){
             return n;
         }
     return (n%10)*(n%10)*(n%10)+arm(n/10);
    }

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = sc.nextInt();
    int ans = arm(n);
    if(ans == n)
       System.out.print("Number is Armstrong.");
    else
      System.out.print("Number is not Armstrong.");
      sc.close();;
}
}

