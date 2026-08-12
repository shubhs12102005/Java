// GCD (Greatest common factor)  
package Recursion;
import java.util.Scanner;
public class GCD {
    
//  as simple as brute think  
    static int factor(int x,int y){
        while(x%y != 0){
            int rem = x%y;
            x = y;
            y = rem;
        }
        return y;
    }
//  With recursion
    static int factor2(int x,int y){
        if(y == 0) return x;
        return factor2(y, x%y);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter divedend and divisor: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println(factor(x,y));
        System.out.println(factor2(x, y));
        sc.close();
        }
}
