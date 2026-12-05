package problems;

import binarytree.TreeNode;

public class InsertIntoBST {
    public static TreeNode insert(TreeNode root, int value){
        if (root == null){
            TreeNode treeNode = new TreeNode(value);
            return treeNode;
        }

        if (value < root.data){
            root.left = insert(root.left, value);
        }else {
            root.right = insert(root.right, value);
        }

        return root;
    }
}
