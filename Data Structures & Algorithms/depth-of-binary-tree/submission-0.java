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
    public int maxDepth(TreeNode root) {
        int maxDepth = 0;
        if(root == null){
            return maxDepth;
        }
        int maxChildDepth = Math.max(maxDepth(root.left), maxDepth(root.right));
        maxDepth = maxChildDepth + 1;

        return maxDepth;
    }
}