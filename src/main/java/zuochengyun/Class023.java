package zuochengyun;

import sun.reflect.generics.tree.ReturnType;

/**
 * 平衡二叉树的性质为：要么是一棵空树，要么任何一个节点的左右子树高度差的绝对值不
 * 超过1。给定一棵二叉树的头节点head，判断这棵二叉树是否为平衡二叉树。
 */

/**
 * 感觉判断平衡二叉树比较困难
 */

//判断二叉树是否为平衡二叉树
public class Class023 {
    public boolean isBalanced;
    public int height;
    public Class023(boolean isBalanced, int height) {
        this.isBalanced = isBalanced;
        this.height = height;
    }


    public Class023 process(TreeNode head) {
        if (head == null) {
            return new Class023(true, 0);
        }
        Class023 leftData = process(head.left);

        Class023 rightData = process(head.right);
        int height = Math.max(leftData.height, rightData.height) + 1;
        boolean isBalanced = leftData.isBalanced && rightData.isBalanced
                && Math.abs(leftData.height - rightData.height) < 2;
        return new Class023(isBalanced, height);
    }

    public boolean isBalanced(TreeNode head) {
        return process(head).isBalanced;
    }


    public static void main(String[] args) {

    }
}
