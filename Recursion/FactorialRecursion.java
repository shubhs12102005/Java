package Recursion;
import java.util.Scanner;

public class FactorialRecursion {
    static int Factorial(int n){
  // Base case || for tackling the infinite loop || Stack overflow
        if(n == 0){
            return 1;
        }
        // Recursive work & self work == Recurrance relation
       int ans =  n * Factorial(n-1);
       return ans;
    }

    static int Factorial2(int n){
        // Base case || for tackling the infinite loop || Stack overflow
              if(n == 1 || n == 0){
                  return 1;
              }
              // Recursive work & self work == Recurrance relation
             return n * Factorial2(n-1);
          }
      
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a factorial number: ");
        int n = sc.nextInt();

       int ans = Factorial2(n);
       System.out.print(ans);
       sc.close();
    }
}


