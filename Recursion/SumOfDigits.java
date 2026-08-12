package Recursion;
import java.util.Scanner;

public class SumOfDigits {
    
    static int SOD(int n){
       if(n >= 0 && n <= 9)
           return n;

        // int SmallProblem = SOD(n/10);
        // return SmallProblem + (n%10);
        return SOD(n/10) + n%10;
    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a digits: ");
        int n = sc.nextInt();
        System.out.print("Sum of Digit: "+SOD(n));
        sc.close();
    }
}


