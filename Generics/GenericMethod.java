package Generics;

public class GenericMethod {
    public static <T> void printarray(T[] arr) {
        System.out.println("Array elements are: ");
        for(T ele: arr) {
            System.out.print(ele+ " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] intArray = {1, 2, 3, 4, 5};
        Character[] charArray = {'H', 'E', 'L', 'L', 'O'};

        printarray(intArray);
        printarray(charArray);
    }
}
