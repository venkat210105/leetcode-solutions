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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> qq = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if (root == null) return qq;

        q.add(root);
        while(!q.isEmpty())
        {
             List<Integer> q1 = new ArrayList<>();
             int size = q.size();
                while(size>0)
            {
                
                TreeNode e=q.poll();
                q1.add(e.val);
                if(e.left!=null)
                {
                    q.add(e.left);
                }
                if(e.right!=null)
                {
                    q.add(e.right);
                }
                
                size--;
                
            }
            qq.add(q1);
        }
        
        return qq;
    }
}