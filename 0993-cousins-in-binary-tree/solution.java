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
    public boolean isCousins(TreeNode root, int x, int y) {
        int xl = fun(root, x, 0);
        int yl = fun(root, y, 0);
        return xl == yl && fun1(root, x, y);
    }

    int fun(TreeNode node, int x, int depth) {
        if (node == null) return -1;      // ❗ FIX 1: return -1 when not found
        if (node.val == x) return depth;  // return actual depth

        // ❗ FIX 2: do NOT sum — return whichever side finds the node
        int left = fun(node.left, x, depth + 1);
        if (left != -1) return left;

        return fun(node.right, x, depth + 1);
    }

    boolean fun1(TreeNode node, int x, int y) {
        if (node == null) return true;

        if (node.left != null && node.right != null) {
            if ((node.left.val == x && node.right.val == y) ||
                (node.left.val == y && node.right.val == x))
                return false; // siblings → NOT cousins
        }

        return fun1(node.left, x, y) && fun1(node.right, x, y);
    }
}
