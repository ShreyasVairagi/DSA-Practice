package problems;

import binarytree.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class RightSideView {
    public static void printRightSideView(TreeNode root){
        if (root == null){
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()){
            int levelSize = queue.size();
            TreeNode searchThis = null;

            for (int i = 0; i < levelSize; i++){
                searchThis = queue.remove();
                if (searchThis.left != null) {
                    queue.add(searchThis.left);
                }
                if (searchThis.right != null) {
                    queue.add(searchThis.right);
                }
                if (i == levelSize - 1) {
                    System.out.println(searchThis.data);
                }
            }
        }
    }

    public static void main(String[] args) {
        //        1
        //       / \
        //      2   3
        //       \   \
        //        5   4
        // Expected right side view: 1, 3, 4
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        printRightSideView(root);
    }
}
