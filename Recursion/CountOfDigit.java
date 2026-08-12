package Recursion;
import java.util.Scanner;;

public class CountOfDigit {
    static int count(int n){
        if(n >= 0 && n <= 9){
            return 1;
        }
    //    int ans = count(n/10);
    //     return ans + 1;
      return count(n/10) + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print(count(n));
        sc.close();
    }

    
}