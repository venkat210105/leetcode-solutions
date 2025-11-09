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
    public int minDiffInBST(TreeNode root) {
        ArrayList<Integer> a = new ArrayList<>();
        a=fun(root,a);
        int k=Integer.MAX_VALUE;
        for(int i=1;i<a.size();i++)
        {
            k=Math.min(a.get(i)-a.get(i-1),k);
        }
        return k;
    }
    ArrayList<Integer> fun(TreeNode node,ArrayList<Integer> a)
    {
        if(node==null)
        return a;
        fun(node.left,a);
        a.add(node.val);
        fun(node.right,a);
        return a;
    }
}