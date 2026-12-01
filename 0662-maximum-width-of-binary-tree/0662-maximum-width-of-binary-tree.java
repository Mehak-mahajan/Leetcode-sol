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
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        // we follow th bfs order traversal 
        // queue mein value add ki that means we are processing the node 
        // in bfs order traversal hum node ko process krte size calculate kiya 
        // loop run ki till size 
        // width calculate krnbi uske lioye meire ko positions pta hona chiye 


        //left chid 2*current index and right add 1



        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0));

        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            long first = queue.peek().index;
            long last = first;

            // jb meri teration false hui to to vo iteration se bhr ajtra hai aur jo queue ke top hota 

            for (int i = 0; i < size; i++) {
                Pair current = queue.poll();

                last = current.index;

                if (current.node.left != null) {
                    queue.offer(new Pair(
                        current.node.left,
                        2 * current.index
                    ));
                }

                if (current.node.right != null) {
                    queue.offer(new Pair(
                        current.node.right,
                        2 * current.index + 1
                    ));
                }
            }

            long width = last - first + 1;
            maxWidth = Math.max(maxWidth, (int) width);
        }

        return maxWidth;
    }
// humne node bhi chiye kuyi iske bina i cant find out me=y child and index for positins 
    class Pair {
        TreeNode node;
        long index;

        Pair(TreeNode node, long index) {
            this.node = node;
            this.index = index;
        }
    }
}

//max width of binary tree leftmost and rightmost ke bich total no of kitni nodes included null we have to find that

// bfs rder folow krna hai aur first aur last node niklni