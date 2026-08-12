package Binary_Search;

import java.util.Scanner;

public class Find_sqrt {

    static int sqrt(int x){
        int low = 0,high = x;
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low)/2;
            int val = mid * mid;
            if(val == x){
                return mid;
            }
            else if(val < x){
                ans = mid;
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans;
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X element: ");
        int x = sc.nextInt();
        System.out.println(sqrt(x));
        sc.close();

        }

}
