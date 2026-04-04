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
        Queue<Tuple> q = new LinkedList<>();
        int max =0;
        if(root==null)
        return 0;
        q.offer(new Tuple(root,0));

        
        while(!q.isEmpty())
        {
            int size=q.size();
            int f=0;
            int l=0;
            for(int i=0;i<size;i++)
            {
                Tuple t = q.poll();
                if(i==0)
                f=t.idx;
                if(i==size-1)
                l=t.idx;
                
                
                TreeNode node=t.node;
                if(node.left!=null)
                q.offer(new Tuple(node.left,2*t.idx+1));
                if(node.right!=null)
                q.offer(new Tuple(node.right,2*t.idx+2));

            }
            max=Math.max(max,l-f+1);

        }
        return max;

    }
}