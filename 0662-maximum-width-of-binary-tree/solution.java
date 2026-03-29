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
class Tuple
{
    TreeNode node;
    int idx;
    Tuple(TreeNode node,int idx)
    {
        this.node=node;
        this.idx=idx;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue <Tuple> q = new LinkedList<>();
        q.offer(new Tuple(root,0));
        int mw=0;
        
        while(!q.isEmpty())
        {
            int size=q.size();
            int fi=0;
            int li=0;
            for(int i=0;i<size;i++)
            {
                Tuple t = q.poll();
                TreeNode node=t.node;
                int idx=t.idx;
                if(node.left!=null)
                q.offer(new Tuple(node.left,2*idx+1));
                if(node.right!=null)
                q.offer(new Tuple(node.right,2*idx+2));
                if(i==0)
                fi=idx;
                if(i==size-1)
                li=idx;
                if(fi!=0 && li!=0)
                mw=Math.max(mw,li-fi);
            }
        }
        return mw+1;
    }
}