
package String;
public class CountStrings {

    public static void main(String[] args) {
        String str = "aaabbbbccdd";    //aaabbbbccdd -> ans : a3b4c2d2
        String ans = "" + str.charAt(0);
        int count = 1;
        for(int i=1;i<str.length();i++){
            char curr = str.charAt(i);
            char prev = str.charAt(i-1);
            if(curr == prev){
                count++;
            } 
            else{
                ans += count;
                count = 1;
                ans += curr;
            }
        }
        ans += count;
        System.out.println(ans);
    }
    
}
