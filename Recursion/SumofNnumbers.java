package Recursion;
public class SumofNnumbers {

    static void sumbyrecurtion(int i,int n,int sum){
       if(i > n){
        System.out.println(sum);
        return;
       }
        sum += i;
        sumbyrecurtion(i+1, n, sum);
    }
    

    public static void main(String[] args) {
        sumbyrecurtion(1,5,0);
    }
}
