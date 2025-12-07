package zuochengyun;
//反转单向和双向链表
public class Class009 {
    public static Node reverseSingleChain(Node head) {
        if (head == null || head.next == null) {
            return null;
        }
        if (head.next.next == null) {
            Node temp = head.next;
            head.next = null;
            temp.next = head;
            head = temp;
            return head;
        }
//       1(pre)->2(post)->3->4
        Node temp=null;
        Node post=head.next;// 这个是尾部
        Node pre=head; pre.next=null;
        while(post!=null){// 2->1
            temp=post;
            post=post.next;
            temp.next=pre;
            pre=temp;
        }return pre;
    }

    public static Node2 reverseDoubleChain(Node2 head) {
        Node2 post=head.next;
        Node2 pre=head;pre.next=null;
        Node2 temp=null;
        while(post!=null){
            temp=post;
            post=post.next;
            temp.next=pre;temp.pre=null;
            pre.pre=temp;
            pre=temp;
        }
        return pre;
    }


    public static void main(String[] args) {
//        Node head = new Node(1);
//        head.next = new Node(2);
//        head.next.next = new Node(3);
//        head.next.next.next = new Node(4);
//        head.next.next.next.next = new Node(5);
//        System.out.println(reverseSingleChain(head));

        Node2 head = new Node2(1);
        Node2 head2 = new Node2(2);
        head.next=head2;
        head2.pre = head;
        Node2 head3 = new Node2(3);
        head2.next=head3;
        head3.pre = head2;
        Node2 head4 = new Node2(4);
        head3.next=head4;
        head4.pre = head3;
        Node2 head5 = new Node2(5);
        head4.next=head5;
        head5.pre = head4;
        Node2 head1=reverseDoubleChain(head);

        while (head1!= null) {
            System.out.println(head1.pre);
            System.out.println(head1.value);
            System.out.println(head1.next);
            System.out.println("===============");
            head1=head1.next;
        }

    }
}
