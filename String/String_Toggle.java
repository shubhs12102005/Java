package String;
import java.util.Scanner;
public class String_Toggle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "ShuBhaM";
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
                str = str.substring(0, i) + dh + str.substring(i);   //Putting into String
            }
            else{         // This is for converting Small into Capital && Same it will apply here also
                ascii -= 32;
                char dh = (char)ascii;
                str = str.substring(0, i) + dh + str.substring(i); 
            }
        }
        System.out.println(str);
        sc.close();
    }

    
}
