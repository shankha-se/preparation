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
    static class DiaPair {
        int height;
        int diameter;
        public DiaPair() {}
        public DiaPair(int height, int diameter){
            this.height = height;
            this.diameter = diameter;
        }
    }

    private DiaPair helper(TreeNode root) {
        if(root == null){
            DiaPair dp = new DiaPair();
            dp.height = -1;
            dp.diameter = 0;
            return dp;
        }

        DiaPair leftDiapair = helper(root.left);
        DiaPair rightDiapair = helper(root.right);

        DiaPair rootDiaPair = new DiaPair();
        rootDiaPair.height = Math.max(leftDiapair.height, rightDiapair.height) + 1;
        rootDiaPair.diameter = Math.max(
            Math.max(leftDiapair.diameter, rightDiapair.diameter),
            leftDiapair.height + rightDiapair.height + 2
        );
        return rootDiaPair;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        return helper(root).diameter;
    }
}
