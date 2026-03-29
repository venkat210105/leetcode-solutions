class Solution {
    class Tuple {
        TreeNode node;
        int idx;
        Tuple(TreeNode node, int idx) {
            this.node = node;
            this.idx = idx;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        Queue<Tuple> q = new LinkedList<>();
        q.offer(new Tuple(root, 0));
        int mw = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            int min = q.peek().idx;  // normalize base
            int first = 0, last = 0;

            for (int i = 0; i < size; i++) {
                Tuple t = q.poll();
                int curIdx = t.idx - min; // normalization
                TreeNode node = t.node;

                if (i == 0) first = curIdx;
                if (i == size - 1) last = curIdx;

                if (node.left != null)
                    q.offer(new Tuple(node.left, 2 * curIdx + 1));
                if (node.right != null)
                    q.offer(new Tuple(node.right, 2 * curIdx + 2));
            }

            mw = Math.max(mw, last - first + 1);
        }
        return mw;
    }
}