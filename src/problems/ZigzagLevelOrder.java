package problems;

import binarytree.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ZigzagLevelOrder {
    public static void printZigzag(TreeNode root){
        if (root == null) {
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        Boolean flip = false;

        while (!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> list = new ArrayList<>();
            TreeNode searchThis = null;

            for (int i = 0; i < levelSize; i++){
                searchThis = queue.remove();
                list.add(searchThis.data);
                if (searchThis.left != null) {
                    queue.add(searchThis.left);
                }
                if (searchThis.right != null) {
                    queue.add(searchThis.right);
                }
            }

            if (!flip) {
                for (int i = 0; i < list.size(); i++) {
                    System.out.print(list.get(i) + " ");
                }
            } else {
                for (int i = list.size() - 1; i >= 0; i--) {
                    System.out.print(list.get(i) + " ");
                }
            }
            System.out.println();

            flip = !flip;
        }
    }
}
