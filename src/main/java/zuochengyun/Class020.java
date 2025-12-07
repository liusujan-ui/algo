package zuochengyun;

import java.util.LinkedList;
import java.util.Queue;

public class Class020 {


//    反序列化二叉树
    public static TreeNode reconByPreString(String preStr) {
        String[] values = preStr.split("!");
        Queue<String> queue = new LinkedList<String>();
        for (int i = 0; i != values.length; i++) {
            queue.offer(values[i]);
        }
        return reconPreOrder(queue);
    }

    public static TreeNode reconPreOrder(Queue<String> queue) {
        String value = queue.poll();
        if (value.equals("#")) {
            return null;
        }
        TreeNode head = new TreeNode(Integer.valueOf(value));
        head.left = reconPreOrder(queue);
        head.right = reconPreOrder(queue);
        return head;
    }

    //    序列化二叉树
    public static String serialByPre(TreeNode treeNode) {
        if (treeNode == null) {return "#!";}
        String value = treeNode.val + "!";
        value += serialByPre(treeNode.left);
        value += serialByPre(treeNode.right);
        return value;
    }


    public static void main(String[] args) {
        TreeNode treeNode = new TreeNode(12);
        treeNode.left = new TreeNode(3);
        treeNode.left.right = new TreeNode(5);

        String s = serialByPre(treeNode);
        TreeNode treeNode1 = reconByPreString(s);
        System.out.println(treeNode1);

    }


}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) {
        this.val = x;
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "val=" + val +
                ", left=" + left +
                ", right=" + right +
                '}';
    }
}
