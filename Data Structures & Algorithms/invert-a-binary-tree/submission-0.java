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
    public TreeNode invertTree(TreeNode root) {
        invert(root);
        return root;
    }

    public void invert(TreeNode node){
        if(node==null){
            return;
        }
        TreeNode temp=node;
        if(temp.left!=null || temp.right!=null){
            TreeNode store= temp.left;
            temp.left=temp.right;
            temp.right=store;
        }
        invert(temp.left);
        invert(temp.right);
    }
}
