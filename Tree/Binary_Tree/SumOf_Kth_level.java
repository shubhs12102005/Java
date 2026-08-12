package Tree.Binary_Tree;

import java.util.*;

public class SumOf_Kth_level {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        static Node buildTree(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left = buildTree(nodes);
            newnode.right = buildTree(nodes);
            return newnode;
        }
    }

    static void SumOfKth(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node newnode = q.remove();
            if (newnode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(newnode.data + " ");
                int sum1 = 0, sum2 = 0;
                if (newnode.left != null) {
                    sum1 = newnode.left.data;
                    q.add(newnode.left);
                }
                if (newnode.right != null) {
                    sum2 = newnode.right.data;
                    q.add(newnode.right);
                }
                System.out.print(sum1 + sum2);
            }
        }
    }

    public static void main(String[] args) {
        int[] nodes = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Sum Of Levels:");
        SumOfKth(root);

    }
}
