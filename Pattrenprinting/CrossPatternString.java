package Pattrenprinting;

public class CrossPatternString {
    
    public static void main(String[] args) {
        String str = "Shubham";
        int n = str.length();
        int a = n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i == j || j == a){
                System.out.print(str.charAt(i-1));
                }
                else
                System.out.print(" ");
            }
            a--;
            System.out.println();
        }
    }

}
