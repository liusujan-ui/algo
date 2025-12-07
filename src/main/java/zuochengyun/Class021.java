package zuochengyun;


//判断t1树是否包含t2树全部的拓扑结构?
public class Class021 {

    public static boolean contains(TreeNode t1, TreeNode t2) {
        if (t2 == null) {
            return true;
        }
        if (t1 == null) {
            return false;
        }
        return check(t1, t2) || contains(t1.left, t2) || contains(t1.right, t2);
    }
    public static boolean check(TreeNode h, TreeNode t2) {
        if (t2 == null) {
            return true;
        }
        if (h == null || h.val != t2.val) {
            return false;
        }
        return check(h.left, t2.left) && check(h.right, t2.right);
    }


//    先将里面的做成string，然后再判断是不是string里面包含了
    public static String serialByPre(TreeNode treeNode) {
        if(treeNode == null) {return "#!";}
        String value = treeNode.val + "!";
        value += serialByPre(treeNode.left);
        value += serialByPre(treeNode.right);
        return value;
    }
    public static boolean isContain(TreeNode node1, TreeNode node2) {
        String s = serialByPre(node1);
        String t = serialByPre(node2);
        return s.contains(t) || t.contains(s);
    }
    public static void main(String[] args) {
        TreeNode node1 = new TreeNode(1);
        node1.left = new TreeNode(2);
        node1.right = new TreeNode(3);
        node1.left.left = new TreeNode(4);
        node1.left.right = new TreeNode(5);
        node1.right.left = new TreeNode(6);
        node1.right.right = new TreeNode(7);
        node1.left.left.left = new TreeNode(8);
        node1.left.left.right = new TreeNode(9);
        node1.left.right.left = new TreeNode(10);

        TreeNode node2 = new TreeNode(2);
        node2.left = new TreeNode(4);
        node2.right = new TreeNode(5);
        node2.left.left = new TreeNode(8);

        System.out.println(contains(node1, node2));

        System.out.println(serialByPre(node1));
        System.out.println(serialByPre(node2));
//        System.out.println("dsdafd".contains("dafl"));

    }
}
