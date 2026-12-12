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
    public TreeNode searchBST(TreeNode root, int val) {

        // if we dont find the target returnnull
   TreeNode current = root;

    while(current!=null){

        if(current.val == val){
            return current;
        }

        else if(current.val > val){// example agr mera 6curr.val and val hai 2 
            current = current.left;
        }

        else{
            current = current.right;
        }
    }

    return null;


        
    }
}