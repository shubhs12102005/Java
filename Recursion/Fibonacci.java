package Recursion;
import java.util.Scanner;

public class Fibonacci {
    
    static int Fibo(int n){
        if(n==0 || n==1){
            return n;
        }
        // int prev = Fibo(n-1);
        // int Prevprev = Fibo(n-2);
        // return prev + Prevprev;
        return Fibo(n-1) + Fibo(n-2);
    }

    static void Fibo2(int a,int b,int n){
        if(n == 0){
            return;
        }
        int c = a + b;
        System.out.print(c+ " ");
        Fibo2(b, c, n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int a = 0,b = 1;
        System.out.print(a+ " " +b+ " ");
        Fibo2(a, b, n-2);
        // for(int i=0;i<=n;i++){  
        // System.out.print(Fibo(i)+ " ");
        // }
        sc.close();

    }
}


