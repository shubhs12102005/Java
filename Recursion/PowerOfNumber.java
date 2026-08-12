package Recursion;
import java.util.Scanner;;
public class PowerOfNumber {
     static int pow(int p,int q){
        if(q == 0){
            return 1;
        }
        // return pow(p,q-1) * p;
        int ans = pow(p,q/2);
        if(q % 2 == 0)
            return ans * ans;
        else
             return p * ans * ans;
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a base: "); 
        int p = sc.nextInt();
        System.out.print("Enter a power: ");
        int q = sc.nextInt();
        System.out.print(pow(p,q));
        sc.close();
    
    }
    
}
