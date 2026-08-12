
package Tree.Binary_Search_Tree;
import java.util.*;

public class RootToLeafPath {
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

    static void RootToLeaf(Node root, ArrayList<Integer> path){
        if(root == null) return;
        path.add(root.data);
        if(root.left == null && root.right == null){
            for(int i=0;i<path.size();i++){
                System.out.print(path.get(i)+ "->");
            }
        }
        else {
            RootToLeaf(root.left, path);
            RootToLeaf(root.right, path);
        }
        path.remove(path.size()-1);

    }
    public static void main(String[] args) {
        int[] nodes = {8, 5, 10, 3, 6, 11, 1, 4, 14};
        Node root = null;
        for(int i=0;i<nodes.length;i++){
            root = insert(root, nodes[i]);
        }
        RootToLeaf(root, new ArrayList<>());
    }
    
}
