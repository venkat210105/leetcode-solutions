class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> output = new ArrayList<>();
        dfs(root, output);
        return output;
    }

    private void dfs(TreeNode node, List<Integer> output) {
        if (node == null) return;

        output.add(node.val);
        dfs(node.left, output);
        dfs(node.right, output);
    }
}