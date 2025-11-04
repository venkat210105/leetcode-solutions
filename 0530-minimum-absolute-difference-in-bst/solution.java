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
    public int getMinimumDifference(TreeNode root) {
        ArrayList<Integer> a = new ArrayList<>();
        fun(root,a);
        //Collections.sort(a);
        int m=Integer.MAX_VALUE;
        for(int i=1;i<a.size();i++)
        {
            m=Math.min(m,a.get(i)-a.get(i-1));
        }
        return m;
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