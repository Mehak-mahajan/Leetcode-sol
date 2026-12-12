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
    public TreeNode insertIntoBST(TreeNode root, int val) {

        // If tree is empty
        if (root == null) {
            return new TreeNode(val);
        }

        TreeNode current = root;
        TreeNode parent = null;

        while (current != null) {

            parent = current;

            if (val < current.val) {
                current = current.left;
            }
            else {
                current = current.right;
            }
        }

        // Attach the new node
        if (val < parent.val) {
            parent.left = new TreeNode(val);
        }
        else {
            parent.right = new TreeNode(val);
        }

        return root;
    }
}
// so here we maintain the variable called the parent because when we have to attach the new node the current becomes null 

// it lost the info wheee the node will attach eithers its left or right

// so aprent node kept control of where the node be inserted 