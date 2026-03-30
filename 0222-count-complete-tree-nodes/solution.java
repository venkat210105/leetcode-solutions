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
    public int countNodes(TreeNode root) {
        int r=cr(root,0);
        int l=cl(root,0);
        if(root==null)
        return 0;
        if(l==r)
        return (1 << l) - 1;
        return 1 + countNodes(root.left) + countNodes(root.right);

    }
    int cr(TreeNode node,int c)
    {
        if(node==null)
        return c;
        
        
        return cr(node.right,c+1);

    }
    int cl(TreeNode node,int c)
    {
        if(node==null)
        return c;
        
        return cl(node.left,c+1);

    }
}