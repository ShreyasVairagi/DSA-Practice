package problems;

import binarytree.TreeNode;

public class FindMaximumBST {
    public static int findMax(TreeNode root){
        if (root == null){
            return 0;
        }

        if (root.right == null) {
            return root.data;
        }

        return findMax(root.right);

    }
}
