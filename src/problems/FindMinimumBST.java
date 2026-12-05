package problems;

import binarytree.TreeNode;

public class FindMinimumBST {
    public static int findMin(TreeNode root){
        if (root == null){
            return 0;
        }

        if (root.left == null) {
            return root.data;
        }

        return findMin(root.left);
    }
}
