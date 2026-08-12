package Tree.Binary_Search_Tree;
public class DeleteNode {
     static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
     }

     static Node insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        else if(root.data > val){ //Left subtree
            root.left = insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;
     }

     static Node delete(Node root, int val){
        if(root.data > val){
            root.left = delete(root.left, val);
        }

        else if(root.data < val){
            root.right = delete(root.right, val);
        }

        else{
            //case 1:
            if(root.left == null && root.right == null){
                return null;
            }
            
            //Case 2:
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }

            //case 3:
                Node IS = inorderSuccessor(root.right);
                root.data = IS.data;
                root.right = delete(root.right, IS.data);
            
        }
        return root;

     }

     static Node inorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
     }

     public static void main(String[] args) {
        int[] nodes = {8,10,5,3,6,11,14,1,4};
        Node root = null;

        for(int i=0;i<nodes.length;i++){
            root = insert(root, nodes[i]);
        }
       System.out.println(delete(root, 6));
     }
    
}
