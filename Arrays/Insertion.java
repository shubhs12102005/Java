package Arrays;

class Insertion {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5, 6 };
        int pos = 2; //idx
        int ele = 3; //new ele to add

        // New array to add element
        int[] newArr = new int[arr.length + 1];

        // Putting before pos element
        for (int i = 0; i < pos; i++) {
            newArr[i] = arr[i];
        }

        // Pos element 
        newArr[pos] = ele;

        // After pos element
        for (int i = pos; i < arr.length; i++) {
            newArr[i+1] = arr[i];
        }

        System.out.println("After Inertion:");
        // Tranversing
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]+ " ");
        }
    }
}