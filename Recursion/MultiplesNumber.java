package Recursion;
import java.util.Scanner;;
public class MultiplesNumber {

    static void Multiples(int n,int k){
        if(k == 1){
            System.out.print(n+" ");
            return;
        }
         Multiples(n, k-1);
        System.out.print(n * k+" ");

        
    }
     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter K upto you want: ");
        int k = sc.nextInt();
       Multiples(n,k);
       sc.close();
    }
}
