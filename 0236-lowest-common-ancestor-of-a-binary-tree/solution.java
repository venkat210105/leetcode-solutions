class Solution {

    class Result {
        TreeNode node;
        boolean foundP;
        boolean foundQ;

        Result(TreeNode node, boolean foundP, boolean foundQ) {
            this.node = node;
            this.foundP = foundP;
            this.foundQ = foundQ;
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Result res = dfs(root, p, q);

        // only return LCA if BOTH nodes found
        if (res.foundP && res.foundQ) return res.node;

        return null;
    }

    Result dfs(TreeNode node, TreeNode p, TreeNode q) {
        if (node == null) return new Result(null, false, false);

        Result left = dfs(node.left, p, q);
        Result right = dfs(node.right, p, q);

        boolean foundP = left.foundP || right.foundP || (node == p);
        boolean foundQ = left.foundQ || right.foundQ || (node == q);

        // if current node is LCA
        if (node == p || node == q) {
            return new Result(node, foundP, foundQ);
        }

        if (left.node != null && right.node != null) {
            return new Result(node, foundP, foundQ);
        }

        if (left.node != null) {
            return new Result(left.node, foundP, foundQ);
        }

        if (right.node != null) {
            return new Result(right.node, foundP, foundQ);
        }

        return new Result(null, foundP, foundQ);
    }
}