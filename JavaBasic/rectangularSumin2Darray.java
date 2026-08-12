import java.util.Scanner;
public class rectangularSumin2Darray{

    static int rectangular(int arr[][],int l1,int r1,int l2,int r2){
        int sum = 0;
        for(int i=l1;i<=l2;i++){
            for(int j=r1;j<=r2;j++){
                sum += arr[i][j];
            }
        }
        return sum;
    }

    static void findprefixsum(int arr[][]){
        int r = arr.length;
        int c = arr[0].length;
        // calculating prefix sum row wise
        for(int i=0;i<r;i++){
            for(int j=1;j<c;j++){
                arr[i][j] += arr[i][j-1];
            }
        }
        //calculating prefix sum by column wise
        for(int j=0;j<c;j++){
            for(int i=1;i<r;i++){
                arr[i][j] += arr[i-1][j];
            }
        }
    }

    static int rectangular2(int arr[][],int l1,int r1,int l2,int r2){
        int sum = 0;
        findprefixsum(arr);
        for(int i=l1;i<=l2;i++){
            if(r1 >= 1){
           sum += arr[i][r2] - arr[i][r1-1];
            }
            else{
               sum += arr[i][r2];
            }
        }
        return sum;

    }

    static int rectangular3(int arr[][],int l1,int r1,int l2,int r2){
        int sum = 0,left = 0,up = 0,leftup = 0;
        findprefixsum(arr);
        if(l1 >= 1){
            up = arr[l1-1][r2];
        }
        if(r1 >= 1) {
           left = arr[l2][r1-1];
        }
        if(l1 >= 1 && r1 >= 1) {
            leftup = arr[l1-1][r1-1];
        }
       sum = arr[l2][r2] - left - up + leftup;
       return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows and coloumns: ");
       int r = sc.nextInt();
       int c = sc.nextInt();
       int arr[][] = new int[r][c];
       System.out.println("Enter "+r*c+" elements in the array: ");
       for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            arr[i][j] = sc.nextInt();
        }
       }
      System.out.print("Enter l1,r1,l2,r2");
      int l1 = sc.nextInt();
      int r1 = sc.nextInt();
      int l2 = sc.nextInt();
      int r2 = sc.nextInt();
      System.out.println("Rectangular sum: "+rectangular(arr,l1,r1,l2,r2));
      System.out.println("Rectangular sum: "+rectangular3(arr,l1,r1,l2,r2));
      sc.close();;
    }
}
