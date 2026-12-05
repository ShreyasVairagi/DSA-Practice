package problems;

import binarytree.TreeNode;

import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.Queue;

public class LevelMaxValues {
    public static void printLevelMax(TreeNode root){
        if (root == null){
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()){
            int levelSize = queue.size();
            int max = Integer.MIN_VALUE;
            TreeNode searchThis = null;

            for (int i = 0; i < levelSize; i++){
                searchThis = queue.remove();
                max = Math.max(max, searchThis.data);

                if (searchThis.left != null) {
                    queue.add(searchThis.left);
                }
                if (searchThis.right != null) {
                    queue.add(searchThis.right);
                }
            }
            System.out.println(max);
        }
    }

    public static void main(String[] args) {
        // Sample tree:
        //        3
        //       / \
        //      9  20
        //        /  \
        //       15   7
        // Expected level maxes: 3, 20, 15
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println("--- Sample Tree ---");
        printLevelMax(root);

        // Edge case: negative values and single node
        TreeNode negativeRoot = new TreeNode(-10);
        negativeRoot.left = new TreeNode(-20);
        negativeRoot.right = new TreeNode(-5);

        System.out.println("--- Negative Values Tree ---");
        printLevelMax(negativeRoot);

        // Edge case: empty tree
        System.out.println("--- Empty Tree ---");
        printLevelMax(null);
    }
}
