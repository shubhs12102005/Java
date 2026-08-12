package String;

public class ExtraElement {

    static char FindElement(String str, String ttr){
        String ans = "";
        for(int i=0;i<ttr.length();i++){
            if(str == "" || i == str.length()-1){
                  ans = ttr.substring(str.length());
            }
        }
        char[] ch = new char[ans.length()];
        ch[0] = ans.charAt(0);
        return ch[0];
    }
    public static void main(String[] args) {
        String str = "abcd";
        String ttr = "abcde";
        System.out.println(FindElement(str, ttr));

    }
}
