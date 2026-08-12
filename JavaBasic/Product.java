public class Product{

 
    static int product(int[] arr){
        int pro = 1;
        for(int i=0;i<arr.length;i++){
            pro *= arr[i];
        }
        return pro;
    } 
    
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 1 , 2 ,3};     // product is 180 = (2*3*5*1*2*3);
        System.out.println(product(arr));
    }
}
