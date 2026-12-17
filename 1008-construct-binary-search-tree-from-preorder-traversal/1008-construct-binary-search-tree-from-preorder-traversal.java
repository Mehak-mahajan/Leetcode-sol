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
    int index = 0;

    public TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public TreeNode build(int[] preorder, long min, long max) {

        // Base case: all elements are processed
        if (index == preorder.length) {
            return null;
        }

        int value = preorder[index];

        // Check whether the value belongs in this range
        if (value <= min || value >= max) {
            return null;
        }

        // Create the current node
        TreeNode node = new TreeNode(value);
        index++;

        // Construct left subtree
        node.left = build(preorder, min, node.val);

        // Construct right subtree
        node.right = build(preorder, node.val, max);

        return node;
    }
}
