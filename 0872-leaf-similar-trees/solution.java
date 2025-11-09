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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> a1 = new ArrayList<>();
        ArrayList<Integer> a2 = new ArrayList<>();
        a1=fun(root1,a1);
        a2=fun(root2,a2);
        return a1.equals(a2);
    }
    ArrayList<Integer> fun(TreeNode node,ArrayList<Integer> a)
    {
        if(node==null)
        {
            return a;
        }
        fun(node.left,a);
        if(node.left==null && node.right==null)
        a.add(node.val);
        fun(node.right,a);
        return a;
    }
}