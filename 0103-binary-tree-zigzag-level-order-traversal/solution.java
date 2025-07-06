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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> qq = new ArrayList<>();
        
        Queue<TreeNode> q = new LinkedList<>();
        if (root==null) return qq;
        q.add(root);
        boolean f=true;
        while(!q.isEmpty())
        {
            List<Integer> q1 = new ArrayList<>();
            
            int size=q.size();
            for(int i=0;i<size;i++)
            {
                 TreeNode e = q.poll();
                if(f)
                {
                   
                q1.add(e.val);
               
                
                }
                else
                {
                q1.add(0,e.val);
                
                }
                if(e.left!=null)q.add(e.left);
                if(e.right!=null)q.add(e.right);
                
            }
            
            qq.add(q1);
            f=!f;
        }
        return qq;
    }
}