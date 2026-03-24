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
    int x;
    int y;
    TreeNode node;
    Tuple(TreeNode _node,int _x,int _y)
    {
        x=_x;
        y=_y;
        node=_node;
    }
 }
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue <Tuple> q = new LinkedList<>();
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map = new TreeMap<>();
        q.offer(new Tuple(root,0,0));
        while(!q.isEmpty())
        {
            Tuple t = q.poll();
            TreeNode node = t.node;
            int x= t.x;
            int y=t.y;
            
            if(!map.containsKey(x))
            map.put(x,new TreeMap<>());
            if(!map.get(x).containsKey(y))
            map.get(x).put(y,new PriorityQueue<>());
            map.get(x).get(y).offer(node.val);

            if(node.left!=null)
            q.offer(new Tuple(node.left,x-1,y+1));
            if(node.right!=null)
            q.offer(new Tuple(node.right,x+1,y+1));


        }

        for(TreeMap<Integer,PriorityQueue<Integer>> a:map.values())
        {
            result.add(new ArrayList<>());
            for(PriorityQueue<Integer> nodes:a.values())
            {
                while(!nodes.isEmpty())
                result.get(result.size()-1).add(nodes.poll());
            }
        }

        return result;

    }
}