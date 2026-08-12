package Pattrenprinting;
import java.util.*;
public class Basic_ReverseStar_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows: ");
        int n = sc.nextInt();
        int a = n;

        for(int i=0;i<n;i++){
            for(int j=0;j<a;j++){
                System.out.print("* ");
            }
            a--;
            System.out.println();
        }
        sc.close();
    }
}
