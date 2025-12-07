package zuochengyun;
//单链表的选择排序
public class Class016 {
//    给定一个无序单链表的头节点head，实现单链表的选择排序。





//    将每次排序中最小的节点放在排序的最后的位置
    public static Node singleSelectSortNode(Node head,int k) {// k:的意思是前长度为k的内容
        Node temp=head;
        Node min=head;
        Node pre=head;
        Node preRes=head;
        boolean flag=false;
        while (temp.next!=null) {
            if(k==1){//因为从temp.next 开始的，所以K==1结束
               break;
            }
            temp=temp.next;
            if (temp.value<min.value){
                min=temp;
                preRes=pre;
                flag=true; //如果是没有改变说明，min是开头的那个，说明开头的内容需要变换一下
            }
            pre=temp;
            k--;
        }
        if (!flag){
            Node cur=new Node(min.value);
            cur.next=temp.next;
            temp.next=cur;
//            将head中最小的节点，给删除掉
            head=head.next;
            return head;
        }
        if (temp.next == null&&preRes.next != null) {
            //      将最小的节点，放在最后面的位置
            temp.next=new Node(min.value);
            //      将head中最小的节点，给删除掉
            preRes.next=preRes.next.next;
        }else if (temp.next != null&&preRes.next != null) {
//            将最小的节点，插入当前节点的最后位置
            Node cur=new Node(min.value);
            cur.next=temp.next;
            temp.next=cur;
//            将head中最小的节点，给删除掉
            preRes.next=preRes.next.next;
        }
        return head;
    }

    public static Node selectSortNode(Node head) {
        Node temp=head;
        int length=0; // 将Node节点的长度，给算出来
        while (temp!=null) {
                length++;
                temp=temp.next;
        }
        Node cur=head;
        for (int i=length;i>1;) {
            cur=singleSelectSortNode(cur,i);
            i--;
        }
        return cur;
    }

    public static void main(String[] args) {
        Node node = new Node(5);
        node.next = new Node(6);
        node.next.next = new Node(5);
        node.next.next.next = new Node(8);
        node.next.next.next.next = new Node(1);
        node.next.next.next.next.next = new Node(4);
        node.next.next.next.next.next.next = new Node(9);
        node.next.next.next.next.next.next.next = new Node(2);
        node.next.next.next.next.next.next.next.next = new Node(3);
//        System.out.println(singleSelectSortNode(node,6));
        System.out.println(selectSortNode(node));
    }
}
