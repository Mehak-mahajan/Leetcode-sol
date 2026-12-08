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

    int postIndex;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        // Store inorder values and their indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        // Start from the last index of postorder
        postIndex = postorder.length - 1;

        return construct(postorder, 0, inorder.length - 1);
    }

    private TreeNode construct(int[] postorder, int left, int right) {

        // Base condition
        if (left > right) {
            return null;
        }

        // Find root from postorder
        int rootValue = postorder[postIndex--];
        TreeNode root = new TreeNode(rootValue);

        // Find root position in inorder
        int mid = map.get(rootValue);

        // Construct right subtree first
        root.right = construct(postorder, mid + 1, right);

        // Construct left subtree
        root.left = construct(postorder, left, mid - 1);

        return root;
    }
}


// now this ques is same of preorder + inorder traversal 
// but postorder left right root 

// abh postorder gives us root right from last 
// thats why we started from last 

// backward prder root right left  remember this point 