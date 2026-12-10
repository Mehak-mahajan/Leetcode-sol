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
//     public List<Integer> inorderTraversal(TreeNode root) {

//         List<Integer> result = new ArrayList<>();

//         solve(root, result);

//         return result;

//     }


//         /// recursion 

//         void solve(TreeNode root , List<Integer> result){


//             if(root == null){
//                 return;
//             }

//             // inorder traversal 

//             solve(root.left , result);
//             result.add(root.val);
//             solve(root.right , result);
            



//         }


        
    
// }



/// moris traversal 

// case i if left not exist visit current then right 
// if left exist then move to is rightmost node make sure it is not null and not equal to cuurent because that means thread is already creayed so we run while loop in order to reach rightmost node 


// iff then exitig from loop rightmost node null then create a thread to current and move to left 


// rightmost node null not that means already thread create then store current visit right



class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {

            // Case 1: No left child
            if (current.left == null) {
                result.add(current.val);
                current = current.right;
            }

            // Case 2: Left child exists
            else {
                TreeNode predecessor = current.left;

                // Find the rightmost node in left subtree
                while (predecessor.right != null &&
                       predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                // Case 2A: Create temporary thread
                if (predecessor.right == null) {
                    predecessor.right = current;
                    current = current.left;
                }

                // Case 2B: Thread already exists
                else {
                    predecessor.right = null;
                    result.add(current.val);
                    current = current.right;
                }
            }
        }

        return result;
    }
}
