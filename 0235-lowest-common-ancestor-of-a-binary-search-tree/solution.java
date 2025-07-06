/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode cur=root;
        int left=Math.min(p.val,q.val);
        int right=Math.max(p.val,q.val);
        while(cur!=null)
        {
            if(cur.val>left && cur.val>right)
            cur=cur.left;
            else if(cur.val<left && cur.val<right)
            cur=cur.right;
            else
            break;
        }
        return cur;
    }
}