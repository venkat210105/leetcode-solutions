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
    public int maxDepth(TreeNode root) {
        
        return fun(root);
    }
    int fun(TreeNode node)
    {
        
        if(node==null)
        return 0;
        int l=fun(node.left)+1;
        int r=fun(node.right)+1;
        return Math.max(l,r);
    }
}