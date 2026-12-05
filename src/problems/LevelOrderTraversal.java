package problems;

import binarytree.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class LevelOrderTraversal {
    public static void levelOrder(TreeNode root){
        if (root == null){
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()){
            TreeNode searchThis = queue.remove();
            System.out.println(searchThis.data);

            if (searchThis.left != null) {
                queue.add(searchThis.left);
            }
            if (searchThis.right != null) {
                queue.add(searchThis.right);
            }
        }
    }
}
