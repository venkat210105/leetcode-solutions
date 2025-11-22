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
    List<List<Integer>> l = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> c = new ArrayList<>();
        fun(root,targetSum,c);
        return l;
    }
    void fun(TreeNode node,int t,List<Integer> c)
    {
        
        if(node==null)
        return;
        c.add(node.val);
        int sum = c.stream().mapToInt(Integer::intValue).sum();
        if(node.left==null && node.right==null && sum==t)
        {
            if(sum==t)
            l.add(new ArrayList<>(c));

        }
        fun(node.left,t,c);
        fun(node.right,t,c);
        c.remove(c.size() - 1);
        
    }
}