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

    public boolean isValidBST(TreeNode root) {
        return isBST(root).isBST;
    }

    public static class BSTPair{
        boolean isBST;
        long max;
        long min;
        public BSTPair(){}
        public BSTPair(boolean isBST, long max, long min){
            this.isBST = isBST;
            this.max = max;
            this.min = min;
        }
    }

    public BSTPair isBST(TreeNode root) {
        if(root == null){
            BSTPair bstP = new BSTPair(true, Long.MIN_VALUE, Long.MAX_VALUE);
            return bstP;
        }

        BSTPair leftBSTPair = isBST(root.left);
        BSTPair rightBSTPair = isBST(root.right);

        BSTPair rootBSTPair = new BSTPair();
        rootBSTPair.isBST = leftBSTPair.isBST && rightBSTPair.isBST && 
            root.val > leftBSTPair.max && root.val < rightBSTPair.min;
        rootBSTPair.max = Math.max(Math.max(leftBSTPair.max, rightBSTPair.max), (long)root.val);
        rootBSTPair.min = Math.min(Math.min(leftBSTPair.min, rightBSTPair.min), (long)root.val);
        return rootBSTPair;
    }
}
