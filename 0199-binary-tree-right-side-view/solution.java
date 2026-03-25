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
    List<Integer> res = new ArrayList<>();
    
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        
        traverse(root,0);
        return res;
    }
    void traverse(TreeNode node,int level)
    {
        if(node == null)
        return;
        if(level==res.size())
            res.add(node.val);
        if(node.right!=null)
        {
            
            traverse(node.right,level+1);

        }
        if(node.left!=null) traverse(node.left,level+1);
    }
}