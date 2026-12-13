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
    public TreeNode deleteNode(TreeNode root, int key) {

        TreeNode current = root;
        TreeNode parent = null;

        // Step 1: Search for the node
        while (current != null && current.val != key) {

            parent = current;

            if (key < current.val) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        // If node is not found
        if (current == null) {
            return root;
        }

        // Case 1 and Case 2:
        // Node has zero or one child
        if (current.left == null || current.right == null) {

            TreeNode child;

            if (current.left != null) {
                child = current.left;
            } else {
                child = current.right;
            }

            // If deleting the root
            if (parent == null) {
                return child;
            }

            // Connect parent to child
            if (parent.left == current) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }

        // Case 3: Node has two children
        else {

            TreeNode successorParent = current;
            TreeNode successor = current.right;

            // Find inorder successor
            while (successor.left != null) {

                successorParent = successor;
                successor = successor.left;
            }

            // Replace current value with successor value
            current.val = successor.val;

            // Delete original successor node
            if (successorParent.left == successor) {
                successorParent.left = successor.right;
            } else {
                successorParent.right = successor.right;
            }
        }

        return root;
    }
}
