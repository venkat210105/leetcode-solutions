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
    public int maxDepth(TreeNode root) {
        Queue <TreeNode> q = new LinkedList<>();
        if(root==null)
        return 0;
        q.add(root);
        
        int nolevels=0;
        while(!q.isEmpty())
        {
            int nodec=q.size();
            if(nodec==0)
            return nolevels;
            while(nodec>0)
            {
                TreeNode e=q.poll();
                if(e!=null)
                {
                    if(e.left!=null)
                q.add(e.left);
                if(e.right!=null)
                q.add(e.right);
                }
                nodec--;
            }
            nolevels++;
        }
        return nolevels;
    }
}