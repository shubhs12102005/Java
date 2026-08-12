package Generics;

public class GenericMethod2 {
    public static <T extends Comparable<T>> T findMax(T x, T y) {
        return x.compareTo(y) > 0 ? x : y;
    }

    public static void main(String[] args) {
        Integer intMax = findMax(5, 10);
        System.out.println("Max of 5 and 10 is: " + intMax);

        String strMax = findMax("apple", "banana");
        System.out.println("Max of apple and banana is: " + strMax);

        Double doubleMax = findMax(5.5, 10.2);
        System.out.println("Max of 5.5 and 10.2 is: " + doubleMax);
    }
}
