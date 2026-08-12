package Pattrenprinting;

import java.util.Scanner;

public class Toggle_0and1s {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows: ");
        int n = sc.nextInt();
        boolean flag = true;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(flag == true){
                    System.out.print(1+ " ");
                    flag = false;
                }
                else{
                    System.out.print(0+ " ");
                    flag = true;
                }
              
            }
            System.out.println();
        }
        sc.close();
    }
    
}
