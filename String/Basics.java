package String;
import java.util.*;     // * for take all objects
public class Basics {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "Shubham Jakkula";

        // -> This is only for single string not will print || consider after one string
         // String str = sc.next();

       // -> This is only for single string not will print || consider all string
    //    String str = sc.nextLine();

    System.out.println(str);
    System.out.println(str.length()); // it will print size || length of string

    char ch = str.charAt(0);
    System.out.println(ch);   // it will print (character) of 0th index

    System.out.println(str.indexOf("J"));  // it will give (index) of the character

    String gtr = "whatever";
    System.out.println(str.compareTo(gtr));  // it will print is 0 if both string are same otherwise it will print negative and positive numbers

   System.out.println(str.startsWith("Shu")); // it will give true or false if it starts with that
   System.out.println(str.endsWith("ula"));    // it will give true or false if it ends with that
   System.out.println(str.contains("bham"));    // it will give true or false if it there in string
   
   System.out.println(str.concat(gtr));  // it will concate || joints two string
   String ctr = str + gtr;               // it will also concate both string
   System.out.println(ctr);

   str += "bla";  // it will also add string
   System.out.println(str);
   System.out.println(str+'r');
   System.out.println(str+10);
   System.out.println(str+(10+20));  // it adds number then print

   System.out.println(str.substring(0));  // it will print all from index number
   System.out.println(str.substring(0, 7)); // it will print from 0 to 7-1 = 6 th index

    sc.close();
    }
}
