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
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        return fun(root1, root2);
    }

    TreeNode fun(TreeNode node1, TreeNode node2) {
        // ✅ Base cases
        if (node1 == null) return node2;  // If first is null, return the second
        if (node2 == null) return node1;  // If second is null, return the first

        // ✅ Merge current node values
        node1.val = node1.val + node2.val;

        // ✅ Recur for left and right subtrees
        node1.left = fun(node1.left, node2.left);
        node1.right = fun(node1.right, node2.right);

        // ✅ Return merged node
        return node1;
    }
}