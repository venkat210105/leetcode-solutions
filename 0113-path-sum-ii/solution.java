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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> a = new ArrayList<>();
        List<Integer> l = new ArrayList<>();  
        return fun(root,targetSum,l,a);
    }
    List<List<Integer>> fun(TreeNode node,int t,List<Integer> l,List<List<Integer>> a)
    {
        
        if(node==null)
        return a;
        
        l.add(node.val);
        if(node.left==null && node.right==null)
        {
            if(l.stream().mapToInt(Integer::intValue).sum()==t)
            {
                a.add(new ArrayList<>(l));
            }
        }

        fun(node.left, t, l, a);
        fun(node.right, t, l, a);
        l.remove(l.size() - 1);
        return a;
        

    }
}