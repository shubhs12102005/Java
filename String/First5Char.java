package String;
import java.util.*;
public class First5Char {
    
    static void FirstFive(char ch){
        for(int i=0;i<5;i++){
          ch++;
          if(ch > 'z'){
            ch = 'A';
            System.out.print(ch+ " ");
        } else if(ch > 'Z' && ch < 'a'){
            ch = 'a';
            System.out.print(ch+ " ");
          } else {
            System.out.print(ch+ " ");
          }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Char: ");
        char ch = sc.next().charAt(0);
        FirstFive(ch);
        sc.close();
    }
}
