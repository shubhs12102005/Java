package Sorting;
import java.util.Scanner;

class StringCompare{

    // Through Selection Sort
    static void stringcom(String[] str){
        for(int i=0;i<str.length-1;i++){
           int minidx = i;
           for(int j=i+1;j<str.length;j++){
            if(str[j].compareTo(str[minidx]) < 0){
             minidx = j;
            }
           }
           String temp = str[i];
           str[i] = str[minidx];
           str[minidx] = temp;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of String: ");
        int n = sc.nextInt();
        String str[] = new String[n];
        for(int i=0;i<n;i++){
            str[i] = sc.next();
        }
        // String str[] = {"kiwi","apple","pappaya","mango"};
        stringcom(str);
        System.out.println("Sorted String: ");
        for(String s: str){
         System.out.print(s+ " ");
        }
        sc.close();
     }
}