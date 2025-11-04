class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) return 0;
        return fun(root, false);  // root is not a left child
    }

    int fun(TreeNode node, boolean isLeft) {
        if (node == null) return 0;

        // If it's a left leaf, return its value
        if (node.left == null && node.right == null && isLeft) {
            return node.val;
        }

        // Otherwise, recurse left and right
        return fun(node.left, true) + fun(node.right, false);
    }
}
