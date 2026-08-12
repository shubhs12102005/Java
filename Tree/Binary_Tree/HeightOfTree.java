package Tree.Binary_Tree;
public class HeightOfTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;
        static Node buildTree(int[] nodes){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left = buildTree(nodes);
            newnode.right = buildTree(nodes);
            return newnode;
        }
    } 

    static int Height(Node root){
        if(root == null){
            return 0;
        }
        int leftnodes = Height(root.left);
        int righnodes = Height(root.right);

        int newHeight = Math.max(leftnodes, righnodes);

        return newHeight + 1;
    }

     public static void main(String[] args){
        int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Height:");
        System.out.println(Height(root));
      
    }
    
}
