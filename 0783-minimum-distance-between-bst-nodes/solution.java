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
    Integer prev=null;
    int k=Integer.MAX_VALUE;
    public int minDiffInBST(TreeNode root) {
        return fun(root);
    }
    int fun(TreeNode node)
    {
        if(node==null)
        return k;
        fun(node.left);
        if (prev != null)                   // compare current - previous
        k = Math.min(k, node.val - prev);
        prev = node.val;
        fun(node.right);
        return k;
    }
}