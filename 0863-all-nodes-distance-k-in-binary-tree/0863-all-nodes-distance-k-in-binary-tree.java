/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();

        // Step 1: Store each node's parent
        buildParentMap(root, parentMap);

        // Step 2: Start BFS from the target
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);  // visaited set makeww bcz as hum radially move krrhe hai downwards and upwards so hume parent node ko store krne ke liye map bnaya kyuki hum nhi chte repeated values 

        int distance = 0;

        // Step 3: Process BFS level by level
        while (!queue.isEmpty() && distance < k) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                // Visit left child
                if (current.left != null &&
                    !visited.contains(current.left)) {
                    queue.offer(current.left);
                    visited.add(current.left);
                }

                // Visit right child
                if (current.right != null &&
                    !visited.contains(current.right)) {
                    queue.offer(current.right);
                    visited.add(current.right);
                }

                // Visit parent
                TreeNode parent = parentMap.get(current);

                if (parent != null && !visited.contains(parent)) {
                    queue.offer(parent);
                    visited.add(parent);
                }
            }

            distance++;
        }

        // Step 4: Queue now contains nodes at distance k
        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            result.add(queue.poll().val);
        }

        return result;
    }

    // Builds the parent map using BFS from the root
    private void buildParentMap(
        TreeNode root,
        Map<TreeNode, TreeNode> parentMap
    ) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.left != null) {
                parentMap.put(current.left, current);
                queue.offer(current.left);
            }

            if (current.right != null) {
                parentMap.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }
}
// this ques state that we have to find from the target exactly at k distance how many npdes in all exist 


// now in this ques we can go radially downwards and upwards 

// 5. Difference: Distance K vs Burning Tree
// Distance K	Burning Tree
// Find nodes at exactly K distance	Burn the entire tree
// Target is given as a node	Target is given as an integer in GFG
// Stop after K levels	Stop when queue becomes empty
// distance++ after each level	time++ only if a new node burns
// Parent map + visited + BFS	Parent map + visited + BFS



// what is in buring node q it is same as this ques 2 things to rember that int target so we have to make it node 

// because in queuewe pass the node target na not val and second thing here we maintend the if burned boolean bcaz we have to increase the tym only when it burned otherwise not

// in k distance we increase the distance bcauze at every level is processed 