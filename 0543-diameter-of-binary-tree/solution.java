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
    int dia=0;
    public int diameterOfBinaryTree(TreeNode root) {
        fun(root);
        return dia;
    }
    int fun(TreeNode node)
    {
        if(node==null)
        return 0;
        int l=fun(node.left);
        int r=fun(node.right);
        dia=Math.max(dia,l+r);
        return 1+Math.max(l,r);
    }
}