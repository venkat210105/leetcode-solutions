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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> a = new ArrayList<>();
        return fun(root,a);
    }
    List<Integer> fun(TreeNode node,List<Integer> a)
    {
        if(node==null)
        return a;
        fun(node.left,a);
        a.add(node.val);
        fun(node.right,a);
        return a;
    }
}