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
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null) return result;
        q.offer(root);
        t(root,result,q);
        return result;
    }
    void t(TreeNode node,List<List<Integer>> result,Queue<TreeNode> q)
    {
        
        if(node==null)
        return;
        while (!q.isEmpty()) {
        int size = q.size();
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            node = q.poll();
            
            level.add(node.val);
            if(node.left!=null)
            q.offer(node.left);
            if(node.right!=null)
            q.offer(node.right);
        }
        result.add(level);
        }
        
    }
}