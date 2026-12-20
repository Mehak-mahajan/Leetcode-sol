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
    Set<Integer> set = new HashSet<>();

    public boolean findTarget(TreeNode root, int k) {

        if (root == null) {
            return false;
        }

        int complement = k - root.val;

        if (set.contains(complement)) {
            return true;
        }

        set.add(root.val);

        return findTarget(root.left, k) ||
               findTarget(root.right, k);
    }
}
// linear approach jese
// use hashset 
// find the complement 
//if hashset doesnot conrain complement add rott.val
// then traverse left
// if in the left no pair such fpound the n travesre the right 

// if in the right also not found both left or right is false so ans is false 

// we use || because the the evaluation happens in ine go also if in the left subtree we find the elemnt 