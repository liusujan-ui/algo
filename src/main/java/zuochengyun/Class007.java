package zuochengyun;


//在单链表和双链表中删除[倒数]第K个节点
public class Class007 {
    public static void deleteSingle(Node node,int k) {
//        先数有多少个节点
        int cnt=0;
        Node temp=node;
        Node temp2=node;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
//        节点数出来之后，看看第几个
//        System.out.println(cnt);
        int num=cnt-k;
        while(num>0&&temp2!=null){
            temp2=temp2.next;
            num--;
        }
        if (temp2 != null) {
            System.out.println(temp2.value);
        }
    }

    public static int deleteDouble(Node2 node,int k) {
        Node2 temp=node;
        while(temp.next!=null){
            temp=temp.next;
        }
        int num=k-1;
        while(num>0&&temp!=null){
            temp=temp.pre;
            num--;
        }
        return temp.value;

    }

    public static void main(String[] args) {
//        Node head=new Node(1);
//        head.next=new Node(2);
//        head.next.next=new Node(3);
//        head.next.next.next=new Node(4);
//        head.next.next.next.next=new Node(5);
//        deleteSingle(head,2);

        Node2 node=new Node2(1);
        Node2 node2=new Node2(2);
        node.next=node2;
        node2.pre=node;
        Node2 node3=new Node2(3);
        node2.next=node3;
        node3.pre=node2;
        Node2 node4=new Node2(4);
        node3.next=node4;
        node4.pre=node3;
        Node2 node5=new Node2(5);
        node4.next=node5;
        node5.pre=node4;
        assert deleteDouble(node,3)==4;
    }
}

class Node2{
    int value;
    Node2 pre;
    Node2 next;
    public Node2(int value) {
        this.value = value;
    }


}

