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

//     int result = -1;
//     int count = 0;
//     public int kthSmallest(TreeNode root, int k) {
        
// // Your task is to find the kth smallest element in the BST and return its value.


// // we have to arrange in asc order then find kth elemnt 

//        inorder(root , k);
//        return result;
    
//     }

//     private void inorder(TreeNode node , int k){

        

//         if(node == null){
//             return;
//         }

//         inorder(node.left , k);

//         count++;

//         if(count == k){
//             result = node.val;
//             return;

//         }

//         // pr agr ans find bhi hogya to yh bs usi parent node se exit hota bki to hoti rhti

//         if(result != -1){
//             return;
//         }

//         inorder(node.right , k);
//     }
// }


// iterative approach 

class Solution {
    public int kthSmallest(TreeNode root, int k) {

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {

            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            k--;

            if (k == 0) {
                return current.val;
            }

            current = current.right;
        }

        return -1;
    }
}