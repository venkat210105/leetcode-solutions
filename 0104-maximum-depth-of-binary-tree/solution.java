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
        return traverse(root);
    }
    int traverse(TreeNode node)
    {
        if(node==null)
        return 0;
        int l=0;
        int r=0;
        if(node.left!=null)
        l=traverse(node.left);
        if(node.right!=null)
        r=traverse(node.right);
        return 1+Math.max(l,r);
        
    }
}