package String;
import java.util.*;
public class StringBuilder_Toggle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());  // input
        System.out.println(str);
        for(int i=0;i<str.length();i++){   // Traverse all char in String
            boolean flag = true;    // True means assuming Capital char is there
            char ch = str.charAt(i);   // Taking all char line by line
            int ascii = (int)ch;       // Converting char into their ascii value
            if(ch == ' ') continue;    // if space will come then @ will print for that cornor case is handled 
            if(ascii >= 97) flag = false;   // if it become false means Small char is there
            if(flag == true){              //if it remain true that mean it is Capital char 
                ascii += 32;           //Converting Capital char into Small char
                char dh = (char)ascii;   // Converting from int to char
                str.setCharAt(i, dh);    //Putting into String
            }
            else{         // This is for converting Small into Capital && Same it will apply here also
                ascii -= 32;
                char dh = (char)ascii;
                str.setCharAt(i, dh);
           }
        }
        System.out.println(str);
        sc.close();
    }
}
