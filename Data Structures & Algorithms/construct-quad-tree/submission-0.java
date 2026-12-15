/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(int[][] grid) {
        return dfs(grid, grid.length, 0, 0);
    }

    private Node dfs(int[][] grid, int n, int r, int c) {
    if (n == 1) {
        boolean value;
        if (grid[r][c] == 1) {
            value = true;
        } else { // grid[r][c] == 0
            value = false;
        }
        return new Node(value, true);
    } else {
        int mid = n / 2;

        Node topLeft = dfs(grid, mid, r, c);
        Node topRight = dfs(grid, mid, r, c + mid);
        Node bottomLeft = dfs(grid, mid, r + mid, c);
        Node bottomRight = dfs(grid, mid, r + mid, c + mid);

        boolean allChildrenAreLeaves =
                topLeft.isLeaf &&
                topRight.isLeaf &&
                bottomLeft.isLeaf &&
                bottomRight.isLeaf;

        boolean allValuesMatch =
                topLeft.val == topRight.val &&
                topLeft.val == bottomLeft.val &&
                topLeft.val == bottomRight.val;

        if (allChildrenAreLeaves && allValuesMatch) {
            return new Node(topLeft.val, true);
        } else {
            return new Node(
                    false,
                    false,
                    topLeft,
                    topRight,
                    bottomLeft,
                    bottomRight
            );
        }
    }
}
}