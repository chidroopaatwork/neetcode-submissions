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
        return 1 + goodNodeCount(root.left, root.val) + goodNodeCount(root.right, root.val);
    }

    public int goodNodeCount (TreeNode node, int maxVal) {
        if (node == null) {
            return 0;
        }

        if (node.val >= maxVal) {
            maxVal = node.val;
            return 1 + goodNodeCount (node.left, maxVal) + goodNodeCount( node.right, maxVal);
        }

        return goodNodeCount (node.left, maxVal) + goodNodeCount(node.right, maxVal);
    }
}
