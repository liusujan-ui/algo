package zuochengyun;

import java.util.LinkedList;
import java.util.Queue;

// 遍历二叉树的前中后序
public class Class024 {

//    广度优先遍历
//    层序遍历
    public static void layerOrder(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.add(root);
        int size;
        while(!queue.isEmpty()) {
            size=queue.size();
            while(size!=0) {
                TreeNode node = queue.poll();
                System.out.print(node.val+"->");
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
                size--;
            }
        }
    }
//    深度优先遍历
//    中左右
    public static void preOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.val+"->");
        preOrder(root.left);
        preOrder(root.right);
    }
//    左中右
    public static void inOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.val+"->");
        inOrder(root.right);
    }
//    左右中
    public static void postOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val+"->");
    }

//    最大深度
    public static int maxDepth(TreeNode root) {
        if (root == null) {return 0;}
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root.left.left.left=new TreeNode(8);

        int i = maxDepth(root);
        System.out.println(i);


    }
}
