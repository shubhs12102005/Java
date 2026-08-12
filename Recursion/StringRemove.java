package Recursion;
import java.util.Scanner;
public class StringRemove {
    
    static String RemoveA(String str,int idx){
      // halting case
    if(idx == str.length()){
      return "";
    }
  //   Recursive work
     String ch = RemoveA(str,idx+1);
//    self work   
     char current = str.charAt(idx);
     if(current != 'a'){
      return current + ch;
     }
     else{
      return ch;
     }
    }

    static String RemoveA2(String str){
      // halting case
    if(str.length() == 0){
      return "";
    }
  //   Recursive work
     String ch = RemoveA2(str.substring(1));
//    self work   
     char current = str.charAt(0);
     if(current != 'a'){
      return current + ch;
     }
     else{
      return ch;
     }
    }
    
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter String: " );
      String str = sc.nextLine();
      sc.close();
      System.out.println(RemoveA(str,0)); 
      System.out.println(RemoveA2(str)); 

    }
}
