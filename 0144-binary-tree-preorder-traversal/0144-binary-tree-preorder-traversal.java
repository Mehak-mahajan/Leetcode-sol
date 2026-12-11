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
// class Solution {
//     public List<Integer> preorderTraversal(TreeNode root) {

//          List<Integer> result = new ArrayList<>();

//         solve(root, result);

//         return result;

//     }


//         /// recursion 

//         void solve(TreeNode root , List<Integer> result){


//             if(root == null){
//                 return;
//             }

//             // preorder traversal 

//             result.add(root.val);

//             solve(root.left , result);
            
//             solve(root.right , result);
            



//         }


        
    
// }

        
   // moris traversal 

   
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {

            // Case 1: Left child does not exist
            if (current.left == null) {
                result.add(current.val);
                current = current.right;
            }

            // Case 2: Left child exists
            else {
                TreeNode predecessor = current.left;

                // Find the rightmost node
                while (predecessor.right != null &&
                       predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                // First visit: Thread does not exist
                if (predecessor.right == null) {

                    result.add(current.val); // Print root first

                    // inordr mein hum agr thread nhi exist krta to hum create krte the val nhi store krte the 

                    // pr yhn humne phle value add krni bcz root left right 

                    predecessor.right = current; // Create thread

                    current = current.left; // Move left
                }

                // Second visit: Thread already exists
                else {

// inorder mein kya tha agr thread already created hai that means ap rroot print krvaoge then move right 
                    //preorder mein kya root left right 
                    predecessor.right = null; // Remove thread

                    current = current.right; // Move right
                }
            }
        }

        return result;
    }
}
     
    

