package String;
public class Stringbuilder {
    public static void main(String[] args) {
       StringBuilder str = new StringBuilder("Hello");
       System.out.println(str);

       str.setCharAt(0, 'm');  // it will convert into mello
       System.out.println(str);

       str.append(10);     //it will append || add 10 after the string
       System.out.println(str);

       System.out.println(str.insert(2, 'y'));  // it will insert y at 2nd index
       System.out.println(str.deleteCharAt(2));   // it will delete the char at 2nd index
       System.out.println(str.delete(5, 7)); // it will remove || delete between elements


       System.out.println(str.reverse()); // it will revrse the all string


    }
}
