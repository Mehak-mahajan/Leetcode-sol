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

    public int countNodes(TreeNode root) {

        // Base case: empty tree
        if (root == null) {
            return 0;
        }

        // Calculate leftmost and rightmost heights
        int leftHeight = leftHeight(root);
        int rightHeight = rightHeight(root);

        // If both heights are equal, tree is perfect
        if (leftHeight == rightHeight) {
            return (1 << leftHeight) - 1;
        }

        // Otherwise, count root + left subtree + right subtree
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // Calculate leftmost height
    private int leftHeight(TreeNode node) {
        int height = 0;

        while (node != null) {
            height++;
            node = node.left;
        }

        return height;
    }

    // Calculate rightmost height
    private int rightHeight(TreeNode node) {
        int height = 0;

        while (node != null) {
            height++;
            node = node.right;
        }

        return height;
    }
}
