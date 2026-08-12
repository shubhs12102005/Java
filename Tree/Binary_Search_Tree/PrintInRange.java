package Tree.Binary_Search_Tree;

public class PrintInRange {

    public static class Node{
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
        else if(root.data > val){
            root.left = insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;
    }

    static void Inorder(Node root){
        if(root == null) return;
        Inorder(root.left);
        System.out.print(root.data+ " ");
        Inorder(root.right);
    }

    static void printinrange(Node root, int x, int y){
        if(root == null) return;
        if(root.data >= x && root.data <= y){
            printinrange(root.left, x, y);
            System.out.print(root.data+ " ");
            printinrange(root.right, x, y);
        }
        
        else if(root.data < x){
            printinrange(root.right, x, y);
        }
        
        else{
            printinrange(root.left, x, y);
        }
    }
     
    public static void main(String[] args) {
        int[] nodes = {8, 5, 10, 3, 6, 11, 1, 4, 14};
        Node root = null;
        for(int i=0;i<nodes.length;i++){
            root = insert(root, nodes[i]);
        }
        Inorder(root);
        System.out.println();
        printinrange(root, 6, 10);
    }
}
