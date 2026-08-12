package SingleLinkedList;
class TwoSum{

      public static class ListNode{
        int data;
        ListNode next;

        ListNode(int data){
            this.data = data;
        }
    }

    void reverse(int[] arr){
        int i=0,j = arr.length-1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head1 = l1;
        ListNode head2 = l2;
        ListNode temp1 = head1;
        ListNode temp2 = head2;
       int[] arr = new int[100];
       int[] brr = new int[100]; 
       int i=0;
       while(temp1 != null){
        arr[i] = temp1.data;
        i++;
        temp1 = temp1.next;
       }
       int j=0;
       while(temp2 != null){
        arr[j] = temp2.data;
        j++;
        temp2 = temp2.next;
       }
    
    reverse(arr);
    reverse(brr);
    
    int[] sum = new int[100];
    for(int k=arr.length-1;k>=0;k--){
        for(int r=brr.length-1;r>=0;r--){
            sum[k] = arr[k] + brr[r];
        }
    }
       
       ListNode l3 = new ListNode(sum[0]);
       ListNode temp3 = l3;
       for(int k=1;k<sum.length-1;k++){
         ListNode l4 = new ListNode(sum[i]);
         temp3.next = l4;
       }
    
       return l3;
       
    }
    public static void main(String[] args) {
        
    }
}