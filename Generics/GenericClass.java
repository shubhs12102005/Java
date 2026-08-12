package Generics;

public class GenericClass <T1, T2> {
    public void display(T1 var1, T2 var2) {
        System.out.println("Value of var1: " + var1);
        System.out.println("Value of var2: " + var2);
    }

    public static void main(String[] args) {
        GenericClass<String, Integer> obj = new GenericClass<>();
        obj.display("Shubham", 19);
    }
}
