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

        // yh condition check hoti jb hume node na mile kyuki hum loop se exit hote to agr vo node eist nhi krti iska mtlb current null return root
        if (current == null) {
            return root;
        }

        // now the node has been found out we have to check rhe 3 cases 

        // Case 1 and Case 2:
        // Node has zero or one child
        if (current.left == null || current.right == null) {

            TreeNode child;

            if (current.left != null) {
                child = current.left;
            } else {
                child = current.right;
            }

            // now we have to check if we have del the node check isd it root node how i k that is the root node if parent is null that means is the root node 
            if (parent == null) {
                return child;
            }

            // this condition is check when parent node not null 

            // current is the node i want to del but how do i know that from which ppointer i ahve to connect thsi 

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

            // jab hmre pass 2 children hote jo humne node del krna hota to hum current ko successor ke sth replace krdete 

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
