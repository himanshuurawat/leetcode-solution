import java.util.ArrayDeque;
import java.util.Deque;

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
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int count = 0;

        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> maxes = new ArrayDeque<>();

        nodes.push(root);
        maxes.push(Integer.MIN_VALUE);

        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int pathMax = maxes.pop();

            if (node.val >= pathMax) {
                count++;
                pathMax = node.val;
            }

            if (node.left != null) {
                nodes.push(node.left);
                maxes.push(pathMax);
            }

            if (node.right != null) {
                nodes.push(node.right);
                maxes.push(pathMax);
            }
        }

        return count;
    }
}
