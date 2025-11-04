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
        int c=0;
        return fun(root,c);
    }
    int fun(TreeNode node,int c)
    {
        if(node==null)
        {
            return 0;
        }
        c++;
        return 1+fun(node.left,c)+fun(node.right,c);
    }
}