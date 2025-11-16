/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return fun(root,p,q);
    }
    TreeNode fun(TreeNode node,TreeNode p,TreeNode q)
    {
        if(node==null)
        return null;
        if(node==p || node==q)
        return node;
        TreeNode l=fun(node.left,p,q);
        TreeNode r=fun(node.right,p,q);
        if(l!=null && r!=null)
        return node;
        if(l!=null)
        return l;
        return r;
        
    }
}