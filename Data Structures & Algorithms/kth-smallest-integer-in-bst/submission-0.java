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
    int visited = 0;

    public int kthSmallest(TreeNode root, int k) {
        return find(root, k).val;
    }

    private TreeNode find(TreeNode node, int k) {
        if (node == null) return null;

        TreeNode found = find(node.left, k);
        if (found != null) return found;

        visited++;
        if (visited == k) return node;

        return find(node.right, k);
    }
}
