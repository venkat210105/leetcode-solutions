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
    int sum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        if(root.left==null && root.right==null)
        return root.val;
        height(root);
        return sum;
    }
    int height(TreeNode node)
    {
        if(node==null)
        return 0;
        
        int l=height(node.left);
        int r=height(node.right);
        l = Math.max(0, l);
        r = Math.max(0, r);
        sum = Math.max(sum, l + r + node.val);
        return node.val+Math.max(l,r);
    }
}