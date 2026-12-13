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
    static class BalancePair{
        int height;
        boolean isBalanced;
    }
    public BalancePair helper(TreeNode root) {
        if(root == null){
            BalancePair bp = new BalancePair();
            bp.height = -1;
            bp.isBalanced = true;
            return bp;
        }

        BalancePair leftBP = helper(root.left);
        BalancePair rightBP = helper(root.right);

        BalancePair rootBalancePair = new BalancePair();
        rootBalancePair.height = Math.max(leftBP.height, rightBP.height) + 1;
        rootBalancePair.isBalanced = leftBP.isBalanced && rightBP.isBalanced &&
            Math.abs(leftBP.height - rightBP.height) <= 1;
        return rootBalancePair;

    }
    public boolean isBalanced(TreeNode root) {
        return helper(root).isBalanced;
    }
}
