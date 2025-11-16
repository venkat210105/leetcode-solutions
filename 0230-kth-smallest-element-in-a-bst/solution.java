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
    int k;
    public int kthSmallest(TreeNode root, int k) {
        this.k=k;
        return fun(root);
    }
    int fun(TreeNode node)
    {
        if(node==null)
        return -1;
        int v=fun(node.left);
        if(v!=-1)
        return v;
        k--;
        if(k==0)
        return node.val;
        return fun(node.right);
    }
}