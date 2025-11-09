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
    public TreeNode increasingBST(TreeNode root) {
        TreeNode node=new TreeNode(1);
        TreeNode head=node;
        node=fun(root,node);
        return head.right;
    }
    TreeNode fun(TreeNode root,TreeNode node)
    {
        if(root==null)
        return node;
        node=fun(root.left,node);
        node.right = new TreeNode(root.val);
        node=node.right;
        node=fun(root.right,node);
        return node;

    }
}