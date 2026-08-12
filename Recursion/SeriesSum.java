// 1-2+3-4+5...n
package Recursion;
import java.util.Scanner;
public class SeriesSum {
    
    static int Series(int n){
       if(n==0) return 0;
       if(n % 2 == 0)
        return Series(n-1) - n;
       
       else
        return Series(n-1) + n;
       
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println(Series(n));
        sc.close();
    }
}
