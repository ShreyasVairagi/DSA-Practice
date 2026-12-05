package problems;

import binarytree.TreeNode;

public class ValidateBST {
    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode root, long min, long max) {

        if (root == null) {
            return true;
        }

        if (root.data <= min || root.data >= max){
            return false;
        }

        return validate(root.left, min, root.data) && validate(root.right, root.data, max);
    }
}
