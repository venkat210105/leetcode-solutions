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
    TreeNode node1=null;
    TreeNode node2=null;
    TreeNode k =null;
    public void recoverTree(TreeNode root) {
        rec(root);
        if(node1!=null && node2!=null)
        {
            int t=node1.val;
            node1.val=node2.val;
            node2.val=t;
        }
    }
    void rec(TreeNode root){
        if(root==null)
        return;
        rec(root.left);
        if(k!=null && k.val>root.val)
        {
            if(node1==null)
            node1=k;
        }
        if(k!=null && k.val>root.val)
        node2=root;
        k=root;
        rec(root.right);
    }
}