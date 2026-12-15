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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<String> arr = new ArrayList<String>();
        dfsSerialize(root, arr);
        return String.join(",", arr);
    }

    private void dfsSerialize(TreeNode root, List<String> arr) {
        if(root == null){
            arr.add("N");
            return;
        }
        arr.add(String.valueOf(root.val));
        dfsSerialize(root.left, arr);
        dfsSerialize(root.right, arr);
    }

    // Decodes your encoded data to tree.
    private int index;

    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        index = 0;
        return dfsDeserialize(arr);
    }

    private TreeNode dfsDeserialize(String[] arr) {
        String value = arr[index];
        index++;

        if (value.equals("N")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(value));
        node.left = dfsDeserialize(arr);
        node.right = dfsDeserialize(arr);

        return node;
    }
}
