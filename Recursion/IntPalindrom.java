package Recursion;
import java.util.Scanner;

public class IntPalindrom {
    
      static boolean palindrom2(int arr[],int l,int r){
        if(l >= r){
            return true;
        }
    
    //     if(str.charAt(l) != str.charAt(r)){
    //         return false;
    //     }
    //     return palindrom2(str, l+1,r-1);
           return (arr[l] == arr[r]) && palindrom2(arr, l+1, r-1);
       }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            System.out.printf("Enter %d elements: ",n);
            int arr[] = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
             System.out.println(palindrom2(arr,0,arr.length-1));
             sc.close();
    
        }
    }
    
