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
    ArrayList<StringBuilder> a = new ArrayList<>();
    public int sumRootToLeaf(TreeNode root) {
        StringBuilder s=new StringBuilder();
        fun(root,s);
        int c=0;
        for(int i=0;i<a.size();i++)
        {
            c += Integer.parseInt(a.get(i).toString(),2);

        }
        return c;
    }
    void fun(TreeNode node,StringBuilder s)
    {
        int f=0;
        if(node==null)
        return;
        s=s.append(node.val);
        if(node.left ==null && node.right==null)
        {
            a.add(new StringBuilder(s));
        }
        fun(node.left,s);
        fun(node.right,s);
        s.deleteCharAt(s.length() - 1);

        
    }
}