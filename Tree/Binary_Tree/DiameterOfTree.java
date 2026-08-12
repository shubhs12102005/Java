package Tree.Binary_Tree;

public class DiameterOfTree {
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

    public static class BinaryTree{
        static int idx = -1;
        static Node buildTree(int[] nodes){
            idx++;
            if(nodes[idx] == -1) return null;
            Node newnode = new Node(idx);
            newnode.left = buildTree(nodes);
            newnode.right = buildTree(nodes);
            return newnode;
        }
    }

    static int Height(Node root){
        if(root == null) return 0;

        int leftHeight = Height(root.left);
        int rightHeight = Height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;

    }

    static int Diameter(Node root){
        if(root == null) return 0;
        int dia1 = Diameter(root.left);
        int dia2 = Diameter(root.right);
        int dia3 = Height(root.left) + Height(root.right) + 1;
        return Math.max(dia3, Math.max(dia1, dia2));
    }

    public static void main(String[] args){
        int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Diameter:");
        System.out.println(Diameter(root));
      
    }
    
}
