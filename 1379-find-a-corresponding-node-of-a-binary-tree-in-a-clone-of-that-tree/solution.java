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
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        return fun(original,cloned,target);
    }
    TreeNode fun(TreeNode original,TreeNode cloned,TreeNode target)
    {
        if(original==null){
            return null;
        }
        if(original==target)
        return cloned;
        TreeNode left = fun(original.left,cloned.left, target);
        if (left != null) return left;
        return fun(original.right,cloned.right, target);
    }
}