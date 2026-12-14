class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            int levelSize = q.size();
            List<Integer> levelWiseList = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode toBeRemoved = q.remove();
                levelWiseList.add(toBeRemoved.val);
                if (toBeRemoved.left != null)
                    q.add(toBeRemoved.left);
                if (toBeRemoved.right != null)
                    q.add(toBeRemoved.right);
            }
            resultList.add(levelWiseList);
        }
        return resultList;
    }
}