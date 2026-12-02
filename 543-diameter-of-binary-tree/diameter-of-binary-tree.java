class Solution {
    private int maxDiameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return maxDiameter;
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        // Update the global maximum diameter at the current node
        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);

        // Return height of the subtree rooted at this node
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
