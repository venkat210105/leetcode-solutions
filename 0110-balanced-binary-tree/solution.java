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
    public boolean isBalanced(TreeNode root) {
        int k=help(root);
        if(k==-1)
        return false;
        return true;
    }
    int help(TreeNode node)
    {
        if(node==null)
        return 0;
        int l=help(node.left);
        if(l==-1)
        return -1;
        int r=help(node.right);
        if(r==-1)
        return -1;
        if(Math.abs(l-r)>1) return -1;
        return 1+Math.max(l,r); 
    }
}