package String;

public class FirstLetterInStr {
    
    static String FindFirstLetters(String str){
        String ans = "";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) != ' '){
                if(i==0 || str.charAt(i-1) == ' '){
                    ans += str.charAt(i);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String str = " Koi  Shubham  Mil Gaya ";
        String ans = FindFirstLetters(str);
        System.out.println(ans);
    }
}
