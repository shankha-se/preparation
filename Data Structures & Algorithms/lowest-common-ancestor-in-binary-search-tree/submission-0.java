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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ArrayList<TreeNode> pList = nodeToRootPath(root, p);
        ArrayList<TreeNode> qList = nodeToRootPath(root, q);
        if(pList.isEmpty() || qList.isEmpty()) {
            return null;
        }
        int i = pList.size() - 1;
        int j = qList.size() - 1;
        while(i >= 0 && j >= 0 && pList.get(i) == qList.get(j)){
            i--;
            j--;
        }
        i++;
        return pList.get(i);
    }

    public ArrayList<TreeNode> nodeToRootPath(TreeNode root, TreeNode x){
        ArrayList<TreeNode> path = new ArrayList<TreeNode>();
        if (root == null)
            return path;
        else if (root == x) {
            path.add(root);
            return path;
        }
    
        path = nodeToRootPath(root.left, x);
        if(!path.isEmpty()){
            path.add(root);
            return path;
        }
        path = nodeToRootPath(root.right, x);
        if(!path.isEmpty()){
            path.add(root);
            return path;
        }
        return path;
    }
}
