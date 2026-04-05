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
    int max=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        fun(root);
        return max;
    }

    int fun(TreeNode node)
    {
        if(node==null)
        return 0;
        
        int l = Math.max(0, fun(node.left));
        int r = Math.max(0, fun(node.right));
        int sum=l+node.val+r;
        max=Math.max(max,sum);
        return node.val+Math.max(l,r);
    }

}