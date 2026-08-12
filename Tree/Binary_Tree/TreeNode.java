package Tree.Binary_Tree;
 //Definition for a binary tree node.
 public class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
      TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
 

// Leetcode - 112 (Path Sum)
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;

// When we reached to our leaf node at that time leaf node val == targetSum val happens then it returns true 

       if(root.left == null && root.right == null){
         if(targetSum == root.val){
            return true;
         }
       }

/* Recursive call method that will go both the sides but we are minusing the value of targetSum
      22 - 5 = 17
      17 - 4 = 13
      13 - 11 = 2
      2 = 2   returns true          */
       return (hasPathSum(root.left, targetSum-root.val) || hasPathSum(root.right, targetSum-root.val));
        
    }
}