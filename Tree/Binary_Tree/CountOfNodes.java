package Tree.Binary_Tree;
public class CountOfNodes{

    public static class Node{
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
            Node newnode = new Node(nodes[idx]);
            newnode.left = buildTree(nodes);
            newnode.right = buildTree(nodes);

            return newnode;
        }
    }

    static int CountNode(Node root){
        if(root == null) return 0;

        int leftCount = CountNode(root.left);
        int rightCount = CountNode(root.right);
        return leftCount + rightCount + 1;

    }

    public static void main(String[] args) {
        int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("PreOrder:");
       System.out.println(CountNode(root));
    }
}