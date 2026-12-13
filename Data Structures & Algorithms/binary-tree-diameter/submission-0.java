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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null){
            return 0;
        }

        int leftDia = diameterOfBinaryTree(root.left);
        int rightDia = diameterOfBinaryTree(root.right);

        int pathViaRoot = height(root.left) + height(root.right) + 2;

        int diameter = Math.max(Math.max(leftDia, rightDia),pathViaRoot);
        return diameter;
    }

    public int height(TreeNode root) {
        if(root == null){
            return -1;
        }
        int height = Math.max(height(root.left), height(root.right));
        return (height + 1);
    }
}
