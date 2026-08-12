package Generics;

public class GenericClass2 <T> {
    T b;
    public void set(T b) {
        this.b = b ;
    }

    public T get() {
        return b;
    }

    public static void main(String[] args) {
        GenericClass2<String> obj1 = new GenericClass2<>();
        GenericClass2<Integer> obj2 = new GenericClass2<>();

        obj1.set("Shubham");
        obj2.set(19);
        System.out.println();
        System.out.println(obj1.get());
        System.out.println(obj2.get());
    }
    
}
