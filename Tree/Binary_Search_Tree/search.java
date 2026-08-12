package Tree.Binary_Search_Tree;
public class search {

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

        if(root.data > val){
         root.left = insert(root.left, val);
        } 

        else {
           root.right = insert(root.right, val);
        }
        return root;
    }

    static boolean Search(Node root, int val){
        if(root == null) return false;
        if(root.data > val){ //Left Subtree
            return Search(root.left, val);
        }
        else if(root.data == val){
            return true;
        }
        else
            return Search(root.right, val);
        
    }
    
    public static void main(String[] args) {
        int[] nodes = {4,1,2,5,3};
        Node root = null;

        for(int i=0;i<nodes.length;i++){
            root = insert(root, nodes[i]);
        }
       System.out.println( Search(root, 2));
    }
}

