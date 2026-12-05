package problems;

import binarytree.TreeNode;

public class SearchBST {
    public static boolean search(TreeNode root, int target){
        if (root == null) {
            return false;
        }

        if (root.data == target) {
            return true;
        }

        if (target < root.data) {
            return search(root.left, target);
        } else {
            return search(root.right, target);
        }
    }
}
