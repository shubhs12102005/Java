package Recursion;
import java.util.Scanner;
public class Keypad {

    static void keypad(String dig,String[] kp,String res){ //Input is 253
      if(dig.length() == 0){
        System.out.print(res+ " ");
        return;
      }
      int currNum = dig.charAt(0) - '0'; // 2
      String currChoices = kp[currNum];       // a,b,c
      for(int i=0;i<currChoices.length();i++){
          keypad(dig.substring(1), kp, res + currChoices.charAt(i));
      }
}
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String dig = sc.nextLine();
        String[] kp = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        // indexs       0  1   2     3      4     5    6      7     8      9
        keypad(dig,kp,"");
        sc.close();
    }
}
