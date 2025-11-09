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
    int i=-1;
    public int findSecondMinimumValue(TreeNode root) {
        int k=fun(root,root.val);
        if(k==root.val)
        return -1;
        return k;
    }
    int fun(TreeNode node,int v)
    {
        if(node.left==null)
        return -1;
        

        int left = node.left.val;
        int right = node.right.val;

        if (left == v)
            left = fun(node.left, v);
        if (right == v)
            right = fun(node.right, v);

        
        if (left != -1 && right != -1)
            return Math.min(left, right);
        else if (left != -1)
            return left;
        else
            return right;
    }
}