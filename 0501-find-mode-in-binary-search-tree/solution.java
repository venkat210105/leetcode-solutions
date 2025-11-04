import java.util.*;

class Solution {
    public int[] findMode(TreeNode root) {
        if (root == null) return new int[0];

        ArrayList<Integer> a = new ArrayList<>();
        fun(root, a);

       
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxCount = 0;

        for (int n : a) {
            int count = map.getOrDefault(n, 0) + 1;
            map.put(n, count);
            maxCount = Math.max(maxCount, count);
        }

        
        ArrayList<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxCount) {
                modes.add(entry.getKey());
            }
        }

        // Step 3: convert list to int[]
        return modes.stream().mapToInt(Integer::intValue).toArray();
    }

    int[] fun(TreeNode node, ArrayList<Integer> a) {
        if (node == null)
            return new int[0];

        a.add(node.val);
        fun(node.left, a);
        fun(node.right, a);

        
        return a.stream().mapToInt(Integer::intValue).toArray();
    }
}
