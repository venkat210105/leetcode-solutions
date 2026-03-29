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
    int x;
    int y;
    Tuple(TreeNode node,int x,int y)
    {
        this.node=node;
        this.x=x;
        this.y=y;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue <Tuple> q = new LinkedList<>();
        TreeMap <Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        q.offer(new Tuple(root,0,0));
        while(!q.isEmpty())
        {
            Tuple t = q.poll();
            TreeNode node = t.node;
            int x=t.x;
            int y=t.y;

            if(!map.containsKey(x))
            {
                map.put(x,new TreeMap<>());
            }
            if(!map.get(x).containsKey(y))
            {
                map.get(x).put(y,new PriorityQueue<>());
            }
            map.get(x).get(y).offer(node.val);

            if(node.left!=null) q.offer(new Tuple(node.left,x-1,y+1));
            if(node.right!=null) q.offer(new Tuple(node.right,x+1,y+1));
        }

        List<List<Integer>> res = new ArrayList<>();
        for(TreeMap<Integer, PriorityQueue<Integer>> a : map.values())
        {
            res.add(new ArrayList<>());
            for(PriorityQueue<Integer> b : a.values())
            {
                while(!b.isEmpty())
                res.get(res.size()-1).add(b.poll());
            }
        }
        return res;

    }
}