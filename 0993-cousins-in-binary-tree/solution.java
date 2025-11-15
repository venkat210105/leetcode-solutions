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
    int xl=0;
    int yl=0;
    public boolean isCousins(TreeNode root, int x, int y) {
        int xl=fun(root,x,0);
        int yl=fun(root,y,0);
        return xl==yl && fun1(root,x,y);
    }
    int fun(TreeNode node,int x,int y)
    {
        
        if(node==null)
        return 0;
        if(node.val==x)
        return y;
        y+=1;
        return fun(node.left,x,y)+fun(node.right,x,y);
    }
    boolean fun1(TreeNode node,int x,int y)
    {
        if(node==null)
        return true;
        if(node.left!=null && node.right!=null)
        {
            if((node.left.val==x && node.right.val==y)||(node.left.val==y && node.right.val==x))
        return false;
        }
        return fun1(node.left,x,y)&&fun1(node.right,x,y);
    }
}