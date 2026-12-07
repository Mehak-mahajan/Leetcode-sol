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
    public void flatten(TreeNode root) {

        TreeNode current = root;

        while (current != null) {

            if (current.left != null) {


                TreeNode temp = current.right;

                current.right = current.left;
                current.left = null;

                // abh jo temp variable mein hai value usko khi attach bhi to krna 

                // temp hai mene usko last mein he attach krna hota 

                TreeNode prev = current.right;

                while (prev.right != null) {
                    prev = prev.right;
                }

                // the moment it is null i have attacjed it to the stored variable called temp 

                prev.right = temp;
            }

            current = current.right; // abh humne konsi node ko priocess krna 
        }
    }
}

// so what is it 

//ll followsthe preworder traversal right hai point krga next ko 
// left point null 

// so the first 3 steps follow ki humne preserve krke rkhliya right subtree in the temp variable 
