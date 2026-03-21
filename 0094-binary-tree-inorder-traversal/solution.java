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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node =root;
        while (node != null || !stack.isEmpty()) {
            
            // go left
            while(node!=null)
            {stack.push(node);
            node=node.left;}
            // pop
            node=stack.pop();
            // process
            result.add(node.val);
            // go right
            node=node.right;
        }
        return result;
    }
}