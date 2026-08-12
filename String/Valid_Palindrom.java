package String;
class Valid_Palindrom{

    static boolean Palindrom(String s){
       if(s.isEmpty()){
        return true;
       }   
     String str = s.toLowerCase();
       int head = 0,tail = str.length()-1;
       char i,j;
       while (head <= tail) {
        i = str.charAt(head);
        j = str.charAt(tail);
        if(str.charAt(i) == str.charAt(j) && head <= tail){
            i++;
            j--;
        }
        else if(str.charAt(i) == ',' || str.charAt(i) == ' ' || str.charAt(i) == ':' && head <= tail) {
            i++;
        }
        else if(str.charAt(j) == ',' || str.charAt(j) == ' ' || str.charAt(j) == ':' && head <= tail) {
            j--;
        }
        if(str.charAt(i) != str.charAt(j) && head <= tail){
           return false;
        }
       }
       return true;

    }
    public static void main(String[] args) {
    String s = "A man, a plan, a canal: Panama";
    System.out.println(Palindrom(s));
    }
}