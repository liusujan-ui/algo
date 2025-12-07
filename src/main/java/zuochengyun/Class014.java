package zuochengyun;

import java.util.HashMap;

//删除无序单链表中值重复出现的节点
public class Class014 {

    public static Node delReplicNode(Node head1) {
        int sum=head1.value;
        int sum1=0;
        if (head1.next == null) {return head1;}
        Node temp=head1.next;
        while (temp != null) {
            sum1=sum;
            sum^=temp.value;
            if(sum==0&&temp.next!=null){
                sum=sum1;
                temp.next=temp.next.next;
            }
            temp=temp.next;
        }
        return head1;
    }

    public static void main(String[] args) {
        Node node = new Node(1);
        node.next = new Node(2);
        node.next.next = new Node(3);
        node.next.next.next = new Node(3);
        node.next.next.next.next = new Node(4);
        node.next.next.next.next.next = new Node(4);
        node.next.next.next.next.next.next = new Node(2);
        node.next.next.next.next.next.next.next = new Node(1);
        node.next.next.next.next.next.next.next.next = new Node(1);

        System.out.println(delReplicNode(node));


    }
}
