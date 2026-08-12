package Tree.Binary_Tree;
import java.util.*;
public class LevelOrderTraversal {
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

    static void Levelorder(Node root){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node newnode = q.remove();
            if(newnode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                } else {
                    q.add(null);
                }
            }
            else {
                System.out.print(newnode.data+ " ");
                if(newnode.left != null){
                    q.add(newnode.left);
                } 
                if(newnode.right != null){
                    q.add(newnode.right);
                }
            }
            
        }
    }

     public static void main(String[] args){
        int[] nodes = {3, 9, -1, -1, 20, 15, -1, -1, 7, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Level Order Traversal:");
        Levelorder(root);
      
    }
}
