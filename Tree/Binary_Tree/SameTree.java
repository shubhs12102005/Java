package Tree.Binary_Tree;
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;   // It means we are now on leaf node

//     This all are false cases 
        if(p == null || q == null || p.val  != q.val) return false;  

//     At the end we recursively goes to both left & right side
        return (isSameTree(p.left, q.left) && isSameTree(p.right, q.right));
    }
}