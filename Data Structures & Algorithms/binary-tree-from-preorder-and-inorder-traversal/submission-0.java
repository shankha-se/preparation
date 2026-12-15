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
    private int preorderIndex = 0;
    private Map<Integer, Integer> inorderPositions = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // Remember where each value appears in inorder.
        for (int i = 0; i < inorder.length; i++) {
            inorderPositions.put(inorder[i], i);
        }

        // The whole inorder array describes the first subtree.
        return buildSubtree(preorder, 0, inorder.length - 1);
    }

    private TreeNode buildSubtree(int[] preorder, int left, int right) {
        if (left > right) {
            // This part has no values, so there is no node here.
            return null;
        } else {
            // Preorder lists the root before its children.
            int rootValue = preorder[preorderIndex];
            preorderIndex++;

            TreeNode root = new TreeNode(rootValue);

            // Find the root's position in inorder in O(1) time.
            int rootPosition = inorderPositions.get(rootValue);

            // Inorder values before the root belong to the left subtree.
            root.left = buildSubtree(
                    preorder,
                    left,
                    rootPosition - 1
            );

            // Inorder values after the root belong to the right subtree.
            root.right = buildSubtree(
                    preorder,
                    rootPosition + 1,
                    right
            );

            return root;
        }
    }
}
