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
    int a=0;
    public int findTilt(TreeNode root) {
        
        fun(root);
        return a;
    }
    int fun(TreeNode node)
    {
        if (node==null)
        return 0;
    
        int l=fun(node.left);
        int r=fun(node.right);
        a=a+(Math.abs(l-r));

        return node.val+l+r;
    }
}