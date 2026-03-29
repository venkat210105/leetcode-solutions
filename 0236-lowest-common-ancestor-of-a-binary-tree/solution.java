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
    TreeNode fun(TreeNode node, TreeNode p, TreeNode q)
    {
        if(node==null)
        return null;
        if(node==p||node==q)
        return node;
        
        TreeNode left=fun(node.left,p,q);
        
        TreeNode right=fun(node.right,p,q);
        if(left!=null && right!=null)
        return node;
        if(right!=null)
        return fun(right,p,q);
        return fun(left,p,q);
        
        
    }

}