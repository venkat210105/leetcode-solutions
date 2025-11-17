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
    long k;
    public boolean isValidBST(TreeNode root) {
        this.k=Long.MIN_VALUE;
        return fun(root);
        
    }
    boolean fun(TreeNode node)
    {
        if(node==null)
        return true;
        boolean l=fun(node.left);
        if(node.val<=k)
        return false;
        k=node.val;
        boolean r=fun(node.right);
        return l&&r;
    }
}