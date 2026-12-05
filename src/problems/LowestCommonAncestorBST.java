package problems;

import binarytree.TreeNode;

public class LowestCommonAncestorBST {
    public static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q
    ){
        if (root == null) {
            return null;
        }

        if (p.data < root.data && q.data < root.data) {
            return lowestCommonAncestor(root.left, p, q);
        }
        if (p.data > root.data && q.data > root.data) {
            return lowestCommonAncestor(root.right, p, q);
        }

        return root;
    }
}
