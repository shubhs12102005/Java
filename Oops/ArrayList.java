package Oops;

import java.util.Arrays;

public class ArrayList {

    public static class Arraylist{
        int arr[] = new int[2];
        int idx = 0;
        int size = 0;

         void add(int ele){  // This method adds a element in arraylist
            if(size == arr.length){
                int brr[] = Arrays.copyOf(arr, arr.length*2);  //array size will increase if it equals to size
                    arr = brr;
                }
         arr[idx] = ele;
         idx++;
         size++;
        }
        int size(){  // It gives size of the Arraylist
            return size;
        }
         void set(int idx,int val){ // It set the element 
             arr[idx] = val;
         }

        void display(){  // It displays the all elements 
            for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
            }
        }
    }

    public static void main(String[] args) {
        Arraylist arr = new Arraylist();  // Objects of the class
        arr.add(5);  
        arr.add(6);
        arr.add(7);
        arr.add(8);
        System.out.println("Size: "+arr.size()); 
        arr.set(1,9);
        arr.display();
       
    }
    
}
