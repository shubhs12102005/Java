package String;
public class ReverseSentense {
    public static void main(String args[]){
        String str = "I am Shubham";
        String ans = "";
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch != ' '){   // space is not there then all char append into StringBuilder 
                sb.append(ch);
            }
            else{     //then reverse StringBuilder after that put into ans string and give space then do empty StringBuilder
                sb.reverse();
                ans += sb;
                ans += " ";
                sb = new StringBuilder("");
            }
        }
        sb.reverse();   // for last String it is did because after end String Space not came thats the reason we handled cornor case 
        ans += sb;
        System.out.println(ans); // printing ans string
    }
    
}
