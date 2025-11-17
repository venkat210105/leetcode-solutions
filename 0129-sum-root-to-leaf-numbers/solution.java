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
    ArrayList<Integer> a = new ArrayList<>();
    StringBuilder s = new StringBuilder();
    public int sumNumbers(TreeNode root) {
        fun(root);
        int s=0;
        for(int i=0;i<a.size();i++)
        s+=a.get(i);
        return s;
    }
    void fun(TreeNode node)
    {
        if(node==null)
        {
            return;
        }
        
        s.append(node.val);
        fun(node.left);
        if(node.left==null && node.right==null)
        {
            a.add(Integer.parseInt(s.toString()));
            
        }
        
        fun(node.right);
        s.deleteCharAt(s.length() - 1);
        
        
        

    }
}