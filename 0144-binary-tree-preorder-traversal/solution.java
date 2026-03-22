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
    public List<Integer> preorderTraversal(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        List<Integer> result = new ArrayList<>();
        stack.push(root);
        if(root==null)
        return result;
        while(!stack.isEmpty())
        {
            int size=stack.size();
            for(int i=0;i<size;i++)
            {
                TreeNode node=stack.pop();
                if(node.right!=null)
                stack.push(node.right);
                if(node.left!=null)
                stack.push(node.left);
                result.add(node.val);
            }
            
        }
        return result;
    }
}