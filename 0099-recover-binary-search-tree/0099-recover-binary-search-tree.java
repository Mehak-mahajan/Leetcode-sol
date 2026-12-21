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

    List<TreeNode> list = new ArrayList<>();

    public void recoverTree(TreeNode root) {

        // Step 1: Store inorder traversal
        inorder(root);

        TreeNode first = null;
        TreeNode second = null;

        // Step 2: Find violations
        for (int i = 0; i < list.size() - 1; i++) {

            if (list.get(i).val > list.get(i + 1).val) {

                if (first == null) {
                    first = list.get(i);
                }

                second = list.get(i + 1);
            }
        }

        // Step 3: Swap values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    // Inorder traversal
    public void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        list.add(root);

        inorder(root.right);
    }
}


// first i perform the inorder traversal then i storwe it inti the arraylist as arraylist store the nodes referce bcz we have to built the actual tree structure 

// traverse the array pr bcz as we know bst follows the inorder traversl in asc order 
// agr yh usko violate krrhato mene values store krke rkhi hai //fisrt violation ko swap kiya latest most violation ke sth 