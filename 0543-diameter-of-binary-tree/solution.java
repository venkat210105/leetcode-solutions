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
    int maxsum=0;
    public int diameterOfBinaryTree(TreeNode root) {
        return fun(root);
    }

    int fun(TreeNode node)
    {
        len(node);
        return maxsum;
        
        
    }

    int len(TreeNode node)
    {
        if(node==null)
        return 0;
        int l=len(node.left);
        int r=len(node.right);
        maxsum = Math.max(maxsum, l + r);
        return 1+Math.max(l,r);
    }
}