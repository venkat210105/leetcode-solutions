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
    int max=0;
    public int diameterOfBinaryTree(TreeNode root) {
        traverse(root);
        return max;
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
        max=Math.max(max,l+r);
        return 1+Math.max(l,r);
    }
}