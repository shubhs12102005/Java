package Oops;
public class Car {
      public static void main(String[] args) {
        Carclass bmw = new Carclass();
        bmw.name = "X50";
        bmw.price = 400000;
        // But we can't access Cno because it is private modifier
        // For that we need Getter and Setter Function || Method
        // I create a Method in a Carclass.java :
        bmw.setCno(76);   // With Setter we can set || change the value of Cno
        System.out.println(bmw.getCno()); // With this we only access that method we can't change a value  
    }
    
}
